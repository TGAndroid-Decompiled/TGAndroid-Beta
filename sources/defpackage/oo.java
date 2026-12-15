package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class oo implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public oo(Object obj, byte b) {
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
                po poVar = (po) ((pv2) ((y37) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    pza pzaVar = (pza) arrayList.get(i);
                    if (pzaVar != null) {
                        ova ovaVar = poVar.a;
                        Long l = (Long) ovaVar.get(pzaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ovaVar.remove(pzaVar);
                            }
                        }
                        long j2 = pzaVar.i;
                        if (j2 == 0) {
                            pzaVar.i = uptimeMillis;
                            pzaVar.g(pzaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            pzaVar.i = uptimeMillis;
                            int i2 = (pzaVar.n > Float.MAX_VALUE ? 1 : (pzaVar.n == Float.MAX_VALUE ? 0 : -1));
                            qza qzaVar = pzaVar.m;
                            if (i2 != 0) {
                                double d = qzaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = qzaVar.c(pzaVar.b, pzaVar.a, j4);
                                qza qzaVar2 = pzaVar.m;
                                qzaVar2.i = pzaVar.n;
                                pzaVar.n = Float.MAX_VALUE;
                                s1 c2 = qzaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                pzaVar.b = f;
                                pzaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = qzaVar.c(pzaVar.b, pzaVar.a, j3);
                                f = c3.a;
                                pzaVar.b = f;
                                pzaVar.a = c3.b;
                            }
                            float max = Math.max(f, pzaVar.h);
                            pzaVar.b = max;
                            pzaVar.b = Math.min(max, pzaVar.g);
                            float f2 = pzaVar.a;
                            qza qzaVar3 = pzaVar.m;
                            if (Math.abs(f2) < qzaVar3.e && Math.abs(min - ((float) qzaVar3.i)) < qzaVar3.d) {
                                pzaVar.b = (float) pzaVar.m.i;
                                pzaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(pzaVar.b, pzaVar.g);
                            pzaVar.b = min2;
                            float max2 = Math.max(min2, pzaVar.h);
                            pzaVar.b = max2;
                            pzaVar.g(max2);
                            if (z2) {
                                pzaVar.e(false);
                            }
                        }
                    }
                }
                if (poVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    poVar.e = false;
                }
                if (arrayList.size() > 0) {
                    y37 y37Var = poVar.d;
                    if (y37Var == null) {
                        y37Var = new y37(poVar.c);
                        poVar.d = y37Var;
                    }
                    ((Choreographer) y37Var.c).postFrameCallback((oo) y37Var.d);
                    return;
                }
                return;
            default:
                nxb nxbVar = ((pxb) this.b).a;
                if (nxbVar != null) {
                    Handler handler = nxbVar.getHandler();
                    if (handler != null && nxbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((pxb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
