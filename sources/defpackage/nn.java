package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class nn implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public nn(Object obj, byte b) {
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
                on onVar = (on) ((o15) ((wz6) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = onVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    pta ptaVar = (pta) arrayList.get(i);
                    if (ptaVar != null) {
                        npa npaVar = onVar.a;
                        Long l = (Long) npaVar.get(ptaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                npaVar.remove(ptaVar);
                            }
                        }
                        long j2 = ptaVar.i;
                        if (j2 == 0) {
                            ptaVar.i = uptimeMillis;
                            ptaVar.g(ptaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            ptaVar.i = uptimeMillis;
                            int i2 = (ptaVar.n > Float.MAX_VALUE ? 1 : (ptaVar.n == Float.MAX_VALUE ? 0 : -1));
                            qta qtaVar = ptaVar.m;
                            if (i2 != 0) {
                                double d = qtaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = qtaVar.c(ptaVar.b, ptaVar.a, j4);
                                qta qtaVar2 = ptaVar.m;
                                qtaVar2.i = ptaVar.n;
                                ptaVar.n = Float.MAX_VALUE;
                                s1 c2 = qtaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                ptaVar.b = f;
                                ptaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = qtaVar.c(ptaVar.b, ptaVar.a, j3);
                                f = c3.a;
                                ptaVar.b = f;
                                ptaVar.a = c3.b;
                            }
                            float max = Math.max(f, ptaVar.h);
                            ptaVar.b = max;
                            ptaVar.b = Math.min(max, ptaVar.g);
                            float f2 = ptaVar.a;
                            qta qtaVar3 = ptaVar.m;
                            if (Math.abs(f2) < qtaVar3.e && Math.abs(min - ((float) qtaVar3.i)) < qtaVar3.d) {
                                ptaVar.b = (float) ptaVar.m.i;
                                ptaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(ptaVar.b, ptaVar.g);
                            ptaVar.b = min2;
                            float max2 = Math.max(min2, ptaVar.h);
                            ptaVar.b = max2;
                            ptaVar.g(max2);
                            if (z2) {
                                ptaVar.e(false);
                            }
                        }
                    }
                }
                if (onVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    onVar.e = false;
                }
                if (arrayList.size() > 0) {
                    wz6 wz6Var = onVar.d;
                    if (wz6Var == null) {
                        wz6Var = new wz6(onVar.c);
                        onVar.d = wz6Var;
                    }
                    ((Choreographer) wz6Var.c).postFrameCallback((nn) wz6Var.d);
                    return;
                }
                return;
            default:
                drb drbVar = ((frb) this.b).a;
                if (drbVar != null) {
                    Handler handler = drbVar.getHandler();
                    if (handler != null && drbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((frb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
