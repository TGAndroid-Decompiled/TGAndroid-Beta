package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class pp implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public pp(Object obj, byte b) {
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
                qp qpVar = (qp) ((qb5) ((bb7) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = qpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    g9b g9bVar = (g9b) arrayList.get(i);
                    if (g9bVar != null) {
                        f5b f5bVar = qpVar.a;
                        Long l = (Long) f5bVar.get(g9bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                f5bVar.remove(g9bVar);
                            }
                        }
                        long j2 = g9bVar.i;
                        if (j2 == 0) {
                            g9bVar.i = uptimeMillis;
                            g9bVar.g(g9bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            g9bVar.i = uptimeMillis;
                            int i2 = (g9bVar.n > Float.MAX_VALUE ? 1 : (g9bVar.n == Float.MAX_VALUE ? 0 : -1));
                            h9b h9bVar = g9bVar.m;
                            if (i2 != 0) {
                                double d = h9bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = h9bVar.c(g9bVar.b, g9bVar.a, j4);
                                h9b h9bVar2 = g9bVar.m;
                                h9bVar2.i = g9bVar.n;
                                g9bVar.n = Float.MAX_VALUE;
                                r1 c2 = h9bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                g9bVar.b = f;
                                g9bVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = h9bVar.c(g9bVar.b, g9bVar.a, j3);
                                f = c3.a;
                                g9bVar.b = f;
                                g9bVar.a = c3.b;
                            }
                            float max = Math.max(f, g9bVar.h);
                            g9bVar.b = max;
                            g9bVar.b = Math.min(max, g9bVar.g);
                            float f2 = g9bVar.a;
                            h9b h9bVar3 = g9bVar.m;
                            if (Math.abs(f2) < h9bVar3.e && Math.abs(min - ((float) h9bVar3.i)) < h9bVar3.d) {
                                g9bVar.b = (float) g9bVar.m.i;
                                g9bVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(g9bVar.b, g9bVar.g);
                            g9bVar.b = min2;
                            float max2 = Math.max(min2, g9bVar.h);
                            g9bVar.b = max2;
                            g9bVar.g(max2);
                            if (z2) {
                                g9bVar.e(false);
                            }
                        }
                    }
                }
                if (qpVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    qpVar.e = false;
                }
                if (arrayList.size() > 0) {
                    bb7 bb7Var = qpVar.d;
                    if (bb7Var == null) {
                        bb7Var = new bb7(qpVar.c);
                        qpVar.d = bb7Var;
                    }
                    ((Choreographer) bb7Var.c).postFrameCallback((pp) bb7Var.d);
                    return;
                }
                return;
            default:
                r7c r7cVar = ((t7c) this.b).a;
                if (r7cVar != null) {
                    Handler handler = r7cVar.getHandler();
                    if (handler != null && r7cVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((t7c) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
