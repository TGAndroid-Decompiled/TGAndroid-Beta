package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class no implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public no(Object obj, byte b) {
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
                oo ooVar = (oo) ((a55) ((j37) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = ooVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    fya fyaVar = (fya) arrayList.get(i);
                    if (fyaVar != null) {
                        hua huaVar = ooVar.a;
                        Long l = (Long) huaVar.get(fyaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                huaVar.remove(fyaVar);
                            }
                        }
                        long j2 = fyaVar.i;
                        if (j2 == 0) {
                            fyaVar.i = uptimeMillis;
                            fyaVar.g(fyaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            fyaVar.i = uptimeMillis;
                            int i2 = (fyaVar.n > Float.MAX_VALUE ? 1 : (fyaVar.n == Float.MAX_VALUE ? 0 : -1));
                            gya gyaVar = fyaVar.m;
                            if (i2 != 0) {
                                double d = gyaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = gyaVar.c(fyaVar.b, fyaVar.a, j4);
                                gya gyaVar2 = fyaVar.m;
                                gyaVar2.i = fyaVar.n;
                                fyaVar.n = Float.MAX_VALUE;
                                s1 c2 = gyaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                fyaVar.b = f;
                                fyaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = gyaVar.c(fyaVar.b, fyaVar.a, j3);
                                f = c3.a;
                                fyaVar.b = f;
                                fyaVar.a = c3.b;
                            }
                            float max = Math.max(f, fyaVar.h);
                            fyaVar.b = max;
                            fyaVar.b = Math.min(max, fyaVar.g);
                            float f2 = fyaVar.a;
                            gya gyaVar3 = fyaVar.m;
                            if (Math.abs(f2) < gyaVar3.e && Math.abs(min - ((float) gyaVar3.i)) < gyaVar3.d) {
                                fyaVar.b = (float) fyaVar.m.i;
                                fyaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(fyaVar.b, fyaVar.g);
                            fyaVar.b = min2;
                            float max2 = Math.max(min2, fyaVar.h);
                            fyaVar.b = max2;
                            fyaVar.g(max2);
                            if (z2) {
                                fyaVar.e(false);
                            }
                        }
                    }
                }
                if (ooVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    ooVar.e = false;
                }
                if (arrayList.size() > 0) {
                    j37 j37Var = ooVar.d;
                    if (j37Var == null) {
                        j37Var = new j37(ooVar.c);
                        ooVar.d = j37Var;
                    }
                    ((Choreographer) j37Var.c).postFrameCallback((no) j37Var.d);
                    return;
                }
                return;
            default:
                tvb tvbVar = ((vvb) this.b).a;
                if (tvbVar != null) {
                    Handler handler = tvbVar.getHandler();
                    if (handler != null && tvbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((vvb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
