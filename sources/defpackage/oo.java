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
                po poVar = (po) ((pv2) ((s37) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    jza jzaVar = (jza) arrayList.get(i);
                    if (jzaVar != null) {
                        iva ivaVar = poVar.a;
                        Long l = (Long) ivaVar.get(jzaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ivaVar.remove(jzaVar);
                            }
                        }
                        long j2 = jzaVar.i;
                        if (j2 == 0) {
                            jzaVar.i = uptimeMillis;
                            jzaVar.g(jzaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            jzaVar.i = uptimeMillis;
                            int i2 = (jzaVar.n > Float.MAX_VALUE ? 1 : (jzaVar.n == Float.MAX_VALUE ? 0 : -1));
                            kza kzaVar = jzaVar.m;
                            if (i2 != 0) {
                                double d = kzaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = kzaVar.c(jzaVar.b, jzaVar.a, j4);
                                kza kzaVar2 = jzaVar.m;
                                kzaVar2.i = jzaVar.n;
                                jzaVar.n = Float.MAX_VALUE;
                                s1 c2 = kzaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                jzaVar.b = f;
                                jzaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = kzaVar.c(jzaVar.b, jzaVar.a, j3);
                                f = c3.a;
                                jzaVar.b = f;
                                jzaVar.a = c3.b;
                            }
                            float max = Math.max(f, jzaVar.h);
                            jzaVar.b = max;
                            jzaVar.b = Math.min(max, jzaVar.g);
                            float f2 = jzaVar.a;
                            kza kzaVar3 = jzaVar.m;
                            if (Math.abs(f2) < kzaVar3.e && Math.abs(min - ((float) kzaVar3.i)) < kzaVar3.d) {
                                jzaVar.b = (float) jzaVar.m.i;
                                jzaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(jzaVar.b, jzaVar.g);
                            jzaVar.b = min2;
                            float max2 = Math.max(min2, jzaVar.h);
                            jzaVar.b = max2;
                            jzaVar.g(max2);
                            if (z2) {
                                jzaVar.e(false);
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
                    s37 s37Var = poVar.d;
                    if (s37Var == null) {
                        s37Var = new s37(poVar.c);
                        poVar.d = s37Var;
                    }
                    ((Choreographer) s37Var.c).postFrameCallback((oo) s37Var.d);
                    return;
                }
                return;
            default:
                cxb cxbVar = ((exb) this.b).a;
                if (cxbVar != null) {
                    Handler handler = cxbVar.getHandler();
                    if (handler != null && cxbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((exb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
