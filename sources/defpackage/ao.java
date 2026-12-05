package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class ao implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public ao(Object obj, byte b) {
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
                bo boVar = (bo) ((p35) ((z17) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = boVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    axa axaVar = (axa) arrayList.get(i);
                    if (axaVar != null) {
                        xsa xsaVar = boVar.a;
                        Long l = (Long) xsaVar.get(axaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                xsaVar.remove(axaVar);
                            }
                        }
                        long j2 = axaVar.i;
                        if (j2 == 0) {
                            axaVar.i = uptimeMillis;
                            axaVar.g(axaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            axaVar.i = uptimeMillis;
                            int i2 = (axaVar.n > Float.MAX_VALUE ? 1 : (axaVar.n == Float.MAX_VALUE ? 0 : -1));
                            bxa bxaVar = axaVar.m;
                            if (i2 != 0) {
                                double d = bxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = bxaVar.c(axaVar.b, axaVar.a, j4);
                                bxa bxaVar2 = axaVar.m;
                                bxaVar2.i = axaVar.n;
                                axaVar.n = Float.MAX_VALUE;
                                s1 c2 = bxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                axaVar.b = f;
                                axaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = bxaVar.c(axaVar.b, axaVar.a, j3);
                                f = c3.a;
                                axaVar.b = f;
                                axaVar.a = c3.b;
                            }
                            float max = Math.max(f, axaVar.h);
                            axaVar.b = max;
                            axaVar.b = Math.min(max, axaVar.g);
                            float f2 = axaVar.a;
                            bxa bxaVar3 = axaVar.m;
                            if (Math.abs(f2) < bxaVar3.e && Math.abs(min - ((float) bxaVar3.i)) < bxaVar3.d) {
                                axaVar.b = (float) axaVar.m.i;
                                axaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(axaVar.b, axaVar.g);
                            axaVar.b = min2;
                            float max2 = Math.max(min2, axaVar.h);
                            axaVar.b = max2;
                            axaVar.g(max2);
                            if (z2) {
                                axaVar.e(false);
                            }
                        }
                    }
                }
                if (boVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    boVar.e = false;
                }
                if (arrayList.size() > 0) {
                    z17 z17Var = boVar.d;
                    if (z17Var == null) {
                        z17Var = new z17(boVar.c);
                        boVar.d = z17Var;
                    }
                    ((Choreographer) z17Var.c).postFrameCallback((ao) z17Var.d);
                    return;
                }
                return;
            default:
                rub rubVar = ((tub) this.b).a;
                if (rubVar != null) {
                    Handler handler = rubVar.getHandler();
                    if (handler != null && rubVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((tub) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
