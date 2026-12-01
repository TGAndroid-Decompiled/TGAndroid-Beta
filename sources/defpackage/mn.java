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
                nn nnVar = (nn) ((l25) ((u07) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = nnVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    uua uuaVar = (uua) arrayList.get(i);
                    if (uuaVar != null) {
                        vqa vqaVar = nnVar.a;
                        Long l = (Long) vqaVar.get(uuaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                vqaVar.remove(uuaVar);
                            }
                        }
                        long j2 = uuaVar.i;
                        if (j2 == 0) {
                            uuaVar.i = uptimeMillis;
                            uuaVar.g(uuaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            uuaVar.i = uptimeMillis;
                            int i2 = (uuaVar.n > Float.MAX_VALUE ? 1 : (uuaVar.n == Float.MAX_VALUE ? 0 : -1));
                            vua vuaVar = uuaVar.m;
                            if (i2 != 0) {
                                double d = vuaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = vuaVar.c(uuaVar.b, uuaVar.a, j4);
                                vua vuaVar2 = uuaVar.m;
                                vuaVar2.i = uuaVar.n;
                                uuaVar.n = Float.MAX_VALUE;
                                s1 c2 = vuaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                uuaVar.b = f;
                                uuaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = vuaVar.c(uuaVar.b, uuaVar.a, j3);
                                f = c3.a;
                                uuaVar.b = f;
                                uuaVar.a = c3.b;
                            }
                            float max = Math.max(f, uuaVar.h);
                            uuaVar.b = max;
                            uuaVar.b = Math.min(max, uuaVar.g);
                            float f2 = uuaVar.a;
                            vua vuaVar3 = uuaVar.m;
                            if (Math.abs(f2) < vuaVar3.e && Math.abs(min - ((float) vuaVar3.i)) < vuaVar3.d) {
                                uuaVar.b = (float) uuaVar.m.i;
                                uuaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(uuaVar.b, uuaVar.g);
                            uuaVar.b = min2;
                            float max2 = Math.max(min2, uuaVar.h);
                            uuaVar.b = max2;
                            uuaVar.g(max2);
                            if (z2) {
                                uuaVar.e(false);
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
                    u07 u07Var = nnVar.d;
                    if (u07Var == null) {
                        u07Var = new u07(nnVar.c);
                        nnVar.d = u07Var;
                    }
                    ((Choreographer) u07Var.c).postFrameCallback((mn) u07Var.d);
                    return;
                }
                return;
            default:
                ksb ksbVar = ((msb) this.b).a;
                if (ksbVar != null) {
                    Handler handler = ksbVar.getHandler();
                    if (handler != null && ksbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((msb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
