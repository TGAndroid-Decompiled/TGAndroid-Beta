package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class mn implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public mn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void doFrame(long j) {
        boolean z;
        float f;
        float min;
        boolean z2;
        switch (this.a) {
            case 0:
                nn nnVar = (nn) ((m25) ((v07) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = nnVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    tua tuaVar = (tua) arrayList.get(i);
                    if (tuaVar != null) {
                        uqa uqaVar = nnVar.a;
                        Long l = (Long) uqaVar.get(tuaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                uqaVar.remove(tuaVar);
                            }
                        }
                        long j2 = tuaVar.i;
                        if (j2 == 0) {
                            tuaVar.i = uptimeMillis;
                            tuaVar.g(tuaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            tuaVar.i = uptimeMillis;
                            int i2 = (tuaVar.n > Float.MAX_VALUE ? 1 : (tuaVar.n == Float.MAX_VALUE ? 0 : -1));
                            uua uuaVar = tuaVar.m;
                            if (i2 != 0) {
                                double d = uuaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = uuaVar.c(tuaVar.b, tuaVar.a, j4);
                                uua uuaVar2 = tuaVar.m;
                                uuaVar2.i = tuaVar.n;
                                tuaVar.n = Float.MAX_VALUE;
                                s1 c2 = uuaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                tuaVar.b = f;
                                tuaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = uuaVar.c(tuaVar.b, tuaVar.a, j3);
                                f = c3.a;
                                tuaVar.b = f;
                                tuaVar.a = c3.b;
                            }
                            float max = Math.max(f, tuaVar.h);
                            tuaVar.b = max;
                            tuaVar.b = Math.min(max, tuaVar.g);
                            float f2 = tuaVar.a;
                            uua uuaVar3 = tuaVar.m;
                            if (Math.abs(f2) < uuaVar3.e && Math.abs(min - ((float) uuaVar3.i)) < uuaVar3.d) {
                                tuaVar.b = (float) tuaVar.m.i;
                                tuaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(tuaVar.b, tuaVar.g);
                            tuaVar.b = min2;
                            float max2 = Math.max(min2, tuaVar.h);
                            tuaVar.b = max2;
                            tuaVar.g(max2);
                            if (z2) {
                                tuaVar.e(false);
                            }
                        }
                    }
                }
                if (nnVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    nnVar.e = false;
                }
                if (arrayList.size() > 0) {
                    v07 v07Var = nnVar.d;
                    if (v07Var == null) {
                        v07Var = new v07(nnVar.c);
                        nnVar.d = v07Var;
                    }
                    ((Choreographer) v07Var.c).postFrameCallback((mn) v07Var.d);
                    return;
                }
                return;
            default:
                isb isbVar = ((ksb) this.b).a;
                if (isbVar != null) {
                    Handler handler = isbVar.getHandler();
                    if (handler != null && isbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((ksb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
