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
                po poVar = (po) ((p15) ((oz6) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    qsa qsaVar = (qsa) arrayList.get(i);
                    if (qsaVar != null) {
                        poa poaVar = poVar.a;
                        Long l = (Long) poaVar.get(qsaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                poaVar.remove(qsaVar);
                            }
                        }
                        long j2 = qsaVar.i;
                        if (j2 == 0) {
                            qsaVar.i = uptimeMillis;
                            qsaVar.g(qsaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            qsaVar.i = uptimeMillis;
                            int i2 = (qsaVar.n > Float.MAX_VALUE ? 1 : (qsaVar.n == Float.MAX_VALUE ? 0 : -1));
                            rsa rsaVar = qsaVar.m;
                            if (i2 != 0) {
                                double d = rsaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = rsaVar.c(qsaVar.b, qsaVar.a, j4);
                                rsa rsaVar2 = qsaVar.m;
                                rsaVar2.i = qsaVar.n;
                                qsaVar.n = Float.MAX_VALUE;
                                s1 c2 = rsaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                qsaVar.b = f;
                                qsaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = rsaVar.c(qsaVar.b, qsaVar.a, j3);
                                f = c3.a;
                                qsaVar.b = f;
                                qsaVar.a = c3.b;
                            }
                            float max = Math.max(f, qsaVar.h);
                            qsaVar.b = max;
                            qsaVar.b = Math.min(max, qsaVar.g);
                            float f2 = qsaVar.a;
                            rsa rsaVar3 = qsaVar.m;
                            if (Math.abs(f2) < rsaVar3.e && Math.abs(min - ((float) rsaVar3.i)) < rsaVar3.d) {
                                qsaVar.b = (float) qsaVar.m.i;
                                qsaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(qsaVar.b, qsaVar.g);
                            qsaVar.b = min2;
                            float max2 = Math.max(min2, qsaVar.h);
                            qsaVar.b = max2;
                            qsaVar.g(max2);
                            if (z2) {
                                qsaVar.e(false);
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
                    oz6 oz6Var = poVar.d;
                    if (oz6Var == null) {
                        oz6Var = new oz6(poVar.c);
                        poVar.d = oz6Var;
                    }
                    ((Choreographer) oz6Var.c).postFrameCallback((oo) oz6Var.d);
                    return;
                }
                return;
            default:
                gqb gqbVar = ((iqb) this.b).a;
                if (gqbVar != null) {
                    Handler handler = gqbVar.getHandler();
                    if (handler != null && gqbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((iqb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
