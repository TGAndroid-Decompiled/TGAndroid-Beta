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
                qp qpVar = (qp) ((ob5) ((ma7) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = qpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    h8b h8bVar = (h8b) arrayList.get(i);
                    if (h8bVar != null) {
                        f4b f4bVar = qpVar.a;
                        Long l = (Long) f4bVar.get(h8bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                f4bVar.remove(h8bVar);
                            }
                        }
                        long j2 = h8bVar.i;
                        if (j2 == 0) {
                            h8bVar.i = uptimeMillis;
                            h8bVar.g(h8bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            h8bVar.i = uptimeMillis;
                            int i2 = (h8bVar.n > Float.MAX_VALUE ? 1 : (h8bVar.n == Float.MAX_VALUE ? 0 : -1));
                            i8b i8bVar = h8bVar.m;
                            if (i2 != 0) {
                                double d = i8bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = i8bVar.c(h8bVar.b, h8bVar.a, j4);
                                i8b i8bVar2 = h8bVar.m;
                                i8bVar2.i = h8bVar.n;
                                h8bVar.n = Float.MAX_VALUE;
                                r1 c2 = i8bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                h8bVar.b = f;
                                h8bVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = i8bVar.c(h8bVar.b, h8bVar.a, j3);
                                f = c3.a;
                                h8bVar.b = f;
                                h8bVar.a = c3.b;
                            }
                            float max = Math.max(f, h8bVar.h);
                            h8bVar.b = max;
                            h8bVar.b = Math.min(max, h8bVar.g);
                            float f2 = h8bVar.a;
                            i8b i8bVar3 = h8bVar.m;
                            if (Math.abs(f2) < i8bVar3.e && Math.abs(min - ((float) i8bVar3.i)) < i8bVar3.d) {
                                h8bVar.b = (float) h8bVar.m.i;
                                h8bVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(h8bVar.b, h8bVar.g);
                            h8bVar.b = min2;
                            float max2 = Math.max(min2, h8bVar.h);
                            h8bVar.b = max2;
                            h8bVar.g(max2);
                            if (z2) {
                                h8bVar.e(false);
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
                    ma7 ma7Var = qpVar.d;
                    if (ma7Var == null) {
                        ma7Var = new ma7(qpVar.c);
                        qpVar.d = ma7Var;
                    }
                    ((Choreographer) ma7Var.c).postFrameCallback((pp) ma7Var.d);
                    return;
                }
                return;
            default:
                k6c k6cVar = ((m6c) this.b).a;
                if (k6cVar != null) {
                    Handler handler = k6cVar.getHandler();
                    if (handler != null && k6cVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((m6c) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
