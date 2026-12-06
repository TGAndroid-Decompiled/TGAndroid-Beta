package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class go implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public go(Object obj, byte b) {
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
                ho hoVar = (ho) ((v35) ((f27) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = hoVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    jxa jxaVar = (jxa) arrayList.get(i);
                    if (jxaVar != null) {
                        kta ktaVar = hoVar.a;
                        Long l = (Long) ktaVar.get(jxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ktaVar.remove(jxaVar);
                            }
                        }
                        long j2 = jxaVar.i;
                        if (j2 == 0) {
                            jxaVar.i = uptimeMillis;
                            jxaVar.g(jxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            jxaVar.i = uptimeMillis;
                            int i2 = (jxaVar.n > Float.MAX_VALUE ? 1 : (jxaVar.n == Float.MAX_VALUE ? 0 : -1));
                            kxa kxaVar = jxaVar.m;
                            if (i2 != 0) {
                                double d = kxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = kxaVar.c(jxaVar.b, jxaVar.a, j4);
                                kxa kxaVar2 = jxaVar.m;
                                kxaVar2.i = jxaVar.n;
                                jxaVar.n = Float.MAX_VALUE;
                                s1 c2 = kxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                jxaVar.b = f;
                                jxaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = kxaVar.c(jxaVar.b, jxaVar.a, j3);
                                f = c3.a;
                                jxaVar.b = f;
                                jxaVar.a = c3.b;
                            }
                            float max = Math.max(f, jxaVar.h);
                            jxaVar.b = max;
                            jxaVar.b = Math.min(max, jxaVar.g);
                            float f2 = jxaVar.a;
                            kxa kxaVar3 = jxaVar.m;
                            if (Math.abs(f2) < kxaVar3.e && Math.abs(min - ((float) kxaVar3.i)) < kxaVar3.d) {
                                jxaVar.b = (float) jxaVar.m.i;
                                jxaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(jxaVar.b, jxaVar.g);
                            jxaVar.b = min2;
                            float max2 = Math.max(min2, jxaVar.h);
                            jxaVar.b = max2;
                            jxaVar.g(max2);
                            if (z2) {
                                jxaVar.e(false);
                            }
                        }
                    }
                }
                if (hoVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    hoVar.e = false;
                }
                if (arrayList.size() > 0) {
                    f27 f27Var = hoVar.d;
                    if (f27Var == null) {
                        f27Var = new f27(hoVar.c);
                        hoVar.d = f27Var;
                    }
                    ((Choreographer) f27Var.c).postFrameCallback((go) f27Var.d);
                    return;
                }
                return;
            default:
                yub yubVar = ((avb) this.b).a;
                if (yubVar != null) {
                    Handler handler = yubVar.getHandler();
                    if (handler != null && yubVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((avb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
