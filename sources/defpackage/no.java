package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class no implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public no(Object obj, byte b) {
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
                oo ooVar = (oo) ((a55) ((x27) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = ooVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    zxa zxaVar = (zxa) arrayList.get(i);
                    if (zxaVar != null) {
                        aua auaVar = ooVar.a;
                        Long l = (Long) auaVar.get(zxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                auaVar.remove(zxaVar);
                            }
                        }
                        long j2 = zxaVar.i;
                        if (j2 == 0) {
                            zxaVar.i = uptimeMillis;
                            zxaVar.g(zxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            zxaVar.i = uptimeMillis;
                            int i2 = (zxaVar.n > Float.MAX_VALUE ? 1 : (zxaVar.n == Float.MAX_VALUE ? 0 : -1));
                            aya ayaVar = zxaVar.m;
                            if (i2 != 0) {
                                double d = ayaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = ayaVar.c(zxaVar.b, zxaVar.a, j4);
                                aya ayaVar2 = zxaVar.m;
                                ayaVar2.i = zxaVar.n;
                                zxaVar.n = Float.MAX_VALUE;
                                s1 c2 = ayaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                zxaVar.b = f;
                                zxaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = ayaVar.c(zxaVar.b, zxaVar.a, j3);
                                f = c3.a;
                                zxaVar.b = f;
                                zxaVar.a = c3.b;
                            }
                            float max = Math.max(f, zxaVar.h);
                            zxaVar.b = max;
                            zxaVar.b = Math.min(max, zxaVar.g);
                            float f2 = zxaVar.a;
                            aya ayaVar3 = zxaVar.m;
                            if (Math.abs(f2) < ayaVar3.e && Math.abs(min - ((float) ayaVar3.i)) < ayaVar3.d) {
                                zxaVar.b = (float) zxaVar.m.i;
                                zxaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(zxaVar.b, zxaVar.g);
                            zxaVar.b = min2;
                            float max2 = Math.max(min2, zxaVar.h);
                            zxaVar.b = max2;
                            zxaVar.g(max2);
                            if (z2) {
                                zxaVar.e(false);
                            }
                        }
                    }
                }
                if (ooVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    ooVar.e = false;
                }
                if (arrayList.size() > 0) {
                    x27 x27Var = ooVar.d;
                    if (x27Var == null) {
                        x27Var = new x27(ooVar.c);
                        ooVar.d = x27Var;
                    }
                    ((Choreographer) x27Var.c).postFrameCallback((no) x27Var.d);
                    return;
                }
                return;
            default:
                pvb pvbVar = ((rvb) this.b).a;
                if (pvbVar != null) {
                    Handler handler = pvbVar.getHandler();
                    if (handler != null && pvbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((rvb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
