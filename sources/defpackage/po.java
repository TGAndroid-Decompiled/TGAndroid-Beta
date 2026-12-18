package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class po implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public po(Object obj, byte b) {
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
                qo qoVar = (qo) ((ha5) ((p97) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = qoVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    j7b j7bVar = (j7b) arrayList.get(i);
                    if (j7bVar != null) {
                        j3b j3bVar = qoVar.a;
                        Long l = (Long) j3bVar.get(j7bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                j3bVar.remove(j7bVar);
                            }
                        }
                        long j2 = j7bVar.i;
                        if (j2 == 0) {
                            j7bVar.i = uptimeMillis;
                            j7bVar.g(j7bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            j7bVar.i = uptimeMillis;
                            int i2 = (j7bVar.n > Float.MAX_VALUE ? 1 : (j7bVar.n == Float.MAX_VALUE ? 0 : -1));
                            k7b k7bVar = j7bVar.m;
                            if (i2 != 0) {
                                double d = k7bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = k7bVar.c(j7bVar.b, j7bVar.a, j4);
                                k7b k7bVar2 = j7bVar.m;
                                k7bVar2.i = j7bVar.n;
                                j7bVar.n = Float.MAX_VALUE;
                                r1 c2 = k7bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                j7bVar.b = f;
                                j7bVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = k7bVar.c(j7bVar.b, j7bVar.a, j3);
                                f = c3.a;
                                j7bVar.b = f;
                                j7bVar.a = c3.b;
                            }
                            float max = Math.max(f, j7bVar.h);
                            j7bVar.b = max;
                            j7bVar.b = Math.min(max, j7bVar.g);
                            float f2 = j7bVar.a;
                            k7b k7bVar3 = j7bVar.m;
                            if (Math.abs(f2) < k7bVar3.e && Math.abs(min - ((float) k7bVar3.i)) < k7bVar3.d) {
                                j7bVar.b = (float) j7bVar.m.i;
                                j7bVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(j7bVar.b, j7bVar.g);
                            j7bVar.b = min2;
                            float max2 = Math.max(min2, j7bVar.h);
                            j7bVar.b = max2;
                            j7bVar.g(max2);
                            if (z2) {
                                j7bVar.e(false);
                            }
                        }
                    }
                }
                if (qoVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    qoVar.e = false;
                }
                if (arrayList.size() > 0) {
                    p97 p97Var = qoVar.d;
                    if (p97Var == null) {
                        p97Var = new p97(qoVar.c);
                        qoVar.d = p97Var;
                    }
                    ((Choreographer) p97Var.c).postFrameCallback((po) p97Var.d);
                    return;
                }
                return;
            default:
                p5c p5cVar = ((r5c) this.b).a;
                if (p5cVar != null) {
                    Handler handler = p5cVar.getHandler();
                    if (handler != null && p5cVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((r5c) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
