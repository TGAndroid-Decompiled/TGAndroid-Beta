package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class ap implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public ap(Object obj, byte b) {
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
                bp bpVar = (bp) ((i75) ((w37) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = bpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    xxa xxaVar = (xxa) arrayList.get(i);
                    if (xxaVar != null) {
                        wta wtaVar = bpVar.a;
                        Long l = (Long) wtaVar.get(xxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                wtaVar.remove(xxaVar);
                            }
                        }
                        long j2 = xxaVar.i;
                        if (j2 == 0) {
                            xxaVar.i = uptimeMillis;
                            xxaVar.g(xxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            xxaVar.i = uptimeMillis;
                            int i2 = (xxaVar.n > Float.MAX_VALUE ? 1 : (xxaVar.n == Float.MAX_VALUE ? 0 : -1));
                            yxa yxaVar = xxaVar.m;
                            if (i2 != 0) {
                                double d = yxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = yxaVar.c(xxaVar.b, xxaVar.a, j4);
                                yxa yxaVar2 = xxaVar.m;
                                yxaVar2.i = xxaVar.n;
                                xxaVar.n = Float.MAX_VALUE;
                                r1 c2 = yxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                xxaVar.b = f;
                                xxaVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = yxaVar.c(xxaVar.b, xxaVar.a, j3);
                                f = c3.a;
                                xxaVar.b = f;
                                xxaVar.a = c3.b;
                            }
                            float max = Math.max(f, xxaVar.h);
                            xxaVar.b = max;
                            xxaVar.b = Math.min(max, xxaVar.g);
                            float f2 = xxaVar.a;
                            yxa yxaVar3 = xxaVar.m;
                            if (Math.abs(f2) < yxaVar3.e && Math.abs(min - ((float) yxaVar3.i)) < yxaVar3.d) {
                                xxaVar.b = (float) xxaVar.m.i;
                                xxaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(xxaVar.b, xxaVar.g);
                            xxaVar.b = min2;
                            float max2 = Math.max(min2, xxaVar.h);
                            xxaVar.b = max2;
                            xxaVar.g(max2);
                            if (z2) {
                                xxaVar.e(false);
                            }
                        }
                    }
                }
                if (bpVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    bpVar.e = false;
                }
                if (arrayList.size() > 0) {
                    w37 w37Var = bpVar.d;
                    if (w37Var == null) {
                        w37Var = new w37(bpVar.c);
                        bpVar.d = w37Var;
                    }
                    ((Choreographer) w37Var.c).postFrameCallback((ap) w37Var.d);
                    return;
                }
                return;
            default:
                hie hieVar = ((jie) this.b).a;
                if (hieVar != null) {
                    Handler handler = hieVar.getHandler();
                    if (handler != null && hieVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((jie) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
