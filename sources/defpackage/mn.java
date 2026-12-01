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
                    qua quaVar = (qua) arrayList.get(i);
                    if (quaVar != null) {
                        rqa rqaVar = nnVar.a;
                        Long l = (Long) rqaVar.get(quaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                rqaVar.remove(quaVar);
                            }
                        }
                        long j2 = quaVar.i;
                        if (j2 == 0) {
                            quaVar.i = uptimeMillis;
                            quaVar.g(quaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            quaVar.i = uptimeMillis;
                            int i2 = (quaVar.n > Float.MAX_VALUE ? 1 : (quaVar.n == Float.MAX_VALUE ? 0 : -1));
                            rua ruaVar = quaVar.m;
                            if (i2 != 0) {
                                double d = ruaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = ruaVar.c(quaVar.b, quaVar.a, j4);
                                rua ruaVar2 = quaVar.m;
                                ruaVar2.i = quaVar.n;
                                quaVar.n = Float.MAX_VALUE;
                                s1 c2 = ruaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                quaVar.b = f;
                                quaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = ruaVar.c(quaVar.b, quaVar.a, j3);
                                f = c3.a;
                                quaVar.b = f;
                                quaVar.a = c3.b;
                            }
                            float max = Math.max(f, quaVar.h);
                            quaVar.b = max;
                            quaVar.b = Math.min(max, quaVar.g);
                            float f2 = quaVar.a;
                            rua ruaVar3 = quaVar.m;
                            if (Math.abs(f2) < ruaVar3.e && Math.abs(min - ((float) ruaVar3.i)) < ruaVar3.d) {
                                quaVar.b = (float) quaVar.m.i;
                                quaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(quaVar.b, quaVar.g);
                            quaVar.b = min2;
                            float max2 = Math.max(min2, quaVar.h);
                            quaVar.b = max2;
                            quaVar.g(max2);
                            if (z2) {
                                quaVar.e(false);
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
                fsb fsbVar = ((hsb) this.b).a;
                if (fsbVar != null) {
                    Handler handler = fsbVar.getHandler();
                    if (handler != null && fsbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((hsb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
