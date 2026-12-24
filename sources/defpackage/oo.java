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
                po poVar = (po) ((d65) ((b57) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    l1b l1bVar = (l1b) arrayList.get(i);
                    if (l1bVar != null) {
                        nxa nxaVar = poVar.a;
                        Long l = (Long) nxaVar.get(l1bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                nxaVar.remove(l1bVar);
                            }
                        }
                        long j2 = l1bVar.i;
                        if (j2 == 0) {
                            l1bVar.i = uptimeMillis;
                            l1bVar.g(l1bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            l1bVar.i = uptimeMillis;
                            int i2 = (l1bVar.n > Float.MAX_VALUE ? 1 : (l1bVar.n == Float.MAX_VALUE ? 0 : -1));
                            m1b m1bVar = l1bVar.m;
                            if (i2 != 0) {
                                double d = m1bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = m1bVar.c(l1bVar.b, l1bVar.a, j4);
                                m1b m1bVar2 = l1bVar.m;
                                m1bVar2.i = l1bVar.n;
                                l1bVar.n = Float.MAX_VALUE;
                                s1 c2 = m1bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                l1bVar.b = f;
                                l1bVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = m1bVar.c(l1bVar.b, l1bVar.a, j3);
                                f = c3.a;
                                l1bVar.b = f;
                                l1bVar.a = c3.b;
                            }
                            float max = Math.max(f, l1bVar.h);
                            l1bVar.b = max;
                            l1bVar.b = Math.min(max, l1bVar.g);
                            float f2 = l1bVar.a;
                            m1b m1bVar3 = l1bVar.m;
                            if (Math.abs(f2) < m1bVar3.e && Math.abs(min - ((float) m1bVar3.i)) < m1bVar3.d) {
                                l1bVar.b = (float) l1bVar.m.i;
                                l1bVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(l1bVar.b, l1bVar.g);
                            l1bVar.b = min2;
                            float max2 = Math.max(min2, l1bVar.h);
                            l1bVar.b = max2;
                            l1bVar.g(max2);
                            if (z2) {
                                l1bVar.e(false);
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
                    b57 b57Var = poVar.d;
                    if (b57Var == null) {
                        b57Var = new b57(poVar.c);
                        poVar.d = b57Var;
                    }
                    ((Choreographer) b57Var.c).postFrameCallback((oo) b57Var.d);
                    return;
                }
                return;
            default:
                uzb uzbVar = ((wzb) this.b).a;
                if (uzbVar != null) {
                    Handler handler = uzbVar.getHandler();
                    if (handler != null && uzbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((wzb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
