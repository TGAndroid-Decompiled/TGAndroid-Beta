package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
public final class mn implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public mn(Object obj, byte b) {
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
                nn nnVar = (nn) ((t05) ((vy6) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = nnVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    hsa hsaVar = (hsa) arrayList.get(i);
                    if (hsaVar != null) {
                        goa goaVar = nnVar.a;
                        Long l = (Long) goaVar.get(hsaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                goaVar.remove(hsaVar);
                            }
                        }
                        long j2 = hsaVar.i;
                        if (j2 == 0) {
                            hsaVar.i = uptimeMillis;
                            hsaVar.g(hsaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            hsaVar.i = uptimeMillis;
                            int i2 = (hsaVar.n > Float.MAX_VALUE ? 1 : (hsaVar.n == Float.MAX_VALUE ? 0 : -1));
                            isa isaVar = hsaVar.m;
                            if (i2 != 0) {
                                double d = isaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = isaVar.c(hsaVar.b, hsaVar.a, j4);
                                isa isaVar2 = hsaVar.m;
                                isaVar2.i = hsaVar.n;
                                hsaVar.n = Float.MAX_VALUE;
                                s1 c2 = isaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                hsaVar.b = f;
                                hsaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = isaVar.c(hsaVar.b, hsaVar.a, j3);
                                f = c3.a;
                                hsaVar.b = f;
                                hsaVar.a = c3.b;
                            }
                            float max = Math.max(f, hsaVar.h);
                            hsaVar.b = max;
                            hsaVar.b = Math.min(max, hsaVar.g);
                            float f2 = hsaVar.a;
                            isa isaVar3 = hsaVar.m;
                            if (Math.abs(f2) < isaVar3.e && Math.abs(min - ((float) isaVar3.i)) < isaVar3.d) {
                                hsaVar.b = (float) hsaVar.m.i;
                                hsaVar.a = 0.0f;
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            float min2 = Math.min(hsaVar.b, hsaVar.g);
                            hsaVar.b = min2;
                            float max2 = Math.max(min2, hsaVar.h);
                            hsaVar.b = max2;
                            hsaVar.g(max2);
                            if (z2) {
                                hsaVar.e(false);
                            }
                        }
                    }
                }
                if (nnVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    nnVar.e = false;
                }
                if (arrayList.size() > 0) {
                    vy6 vy6Var = nnVar.d;
                    if (vy6Var == null) {
                        vy6Var = new vy6(nnVar.c);
                        nnVar.d = vy6Var;
                    }
                    ((Choreographer) vy6Var.c).postFrameCallback((mn) vy6Var.d);
                    return;
                }
                return;
            default:
                vpb vpbVar = ((xpb) this.b).a;
                if (vpbVar != null) {
                    Handler handler = vpbVar.getHandler();
                    if (handler != null && vpbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((xpb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
