package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class cp implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public cp(Object obj, byte b) {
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
                dp dpVar = (dp) ((jt2) ((f17) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = dpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    ata ataVar = (ata) arrayList.get(i);
                    if (ataVar != null) {
                        zoa zoaVar = dpVar.a;
                        Long l = (Long) zoaVar.get(ataVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                zoaVar.remove(ataVar);
                            }
                        }
                        long j2 = ataVar.i;
                        if (j2 == 0) {
                            ataVar.i = uptimeMillis;
                            ataVar.g(ataVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            ataVar.i = uptimeMillis;
                            int i2 = (ataVar.n > Float.MAX_VALUE ? 1 : (ataVar.n == Float.MAX_VALUE ? 0 : -1));
                            bta btaVar = ataVar.m;
                            if (i2 != 0) {
                                double d = btaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = btaVar.c(ataVar.b, ataVar.a, j4);
                                bta btaVar2 = ataVar.m;
                                btaVar2.i = ataVar.n;
                                ataVar.n = Float.MAX_VALUE;
                                r1 c2 = btaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                ataVar.b = f;
                                ataVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = btaVar.c(ataVar.b, ataVar.a, j3);
                                f = c3.a;
                                ataVar.b = f;
                                ataVar.a = c3.b;
                            }
                            float max = Math.max(f, ataVar.h);
                            ataVar.b = max;
                            ataVar.b = Math.min(max, ataVar.g);
                            float f2 = ataVar.a;
                            bta btaVar3 = ataVar.m;
                            if (Math.abs(f2) < btaVar3.e && Math.abs(min - ((float) btaVar3.i)) < btaVar3.d) {
                                ataVar.b = (float) ataVar.m.i;
                                ataVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(ataVar.b, ataVar.g);
                            ataVar.b = min2;
                            float max2 = Math.max(min2, ataVar.h);
                            ataVar.b = max2;
                            ataVar.g(max2);
                            if (z2) {
                                ataVar.e(false);
                            }
                        }
                    }
                }
                if (dpVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    dpVar.e = false;
                }
                if (arrayList.size() > 0) {
                    f17 f17Var = dpVar.d;
                    if (f17Var == null) {
                        f17Var = new f17(dpVar.c);
                        dpVar.d = f17Var;
                    }
                    ((Choreographer) f17Var.c).postFrameCallback((cp) f17Var.d);
                    return;
                }
                return;
            default:
                hue hueVar = ((jue) this.b).a;
                if (hueVar != null) {
                    Handler handler = hueVar.getHandler();
                    if (handler != null && hueVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((jue) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
