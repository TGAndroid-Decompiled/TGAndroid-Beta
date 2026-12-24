package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class uud implements OnCompleteListener {
    public final hc5 a;
    public final char b;
    public final iq c;
    public final long d;
    public final long e;

    public uud(hc5 hc5Var, int i, iq iqVar, long j, long j2) {
        this.a = hc5Var;
        this.b = i;
        this.c = iqVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.xx2 a(defpackage.oud r4, defpackage.dj0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uud.a(oud, dj0, int):xx2");
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        hc5 hc5Var = this.a;
        if (hc5Var.f()) {
            o4a o4aVar = (o4a) n4a.V().b;
            if (o4aVar == null || o4aVar.b) {
                oud oudVar = (oud) hc5Var.s.get(this.c);
                if (oudVar != null) {
                    yb5 yb5Var = oudVar.b;
                    if (yb5Var instanceof dj0) {
                        yb5 yb5Var2 = yb5Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = yb5Var2.v;
                        if (o4aVar != null) {
                            z &= o4aVar.c;
                            i = o4aVar.d;
                            i3 = o4aVar.e;
                            i2 = o4aVar.a;
                            if (yb5Var2.B != null && !yb5Var2.r()) {
                                xx2 a = a(oudVar, yb5Var2, this.b);
                                if (a != null) {
                                    if (!a.c || i6 <= 0) {
                                        z2 = false;
                                    }
                                    i3 = a.e;
                                    z = z2;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i8 = i;
                        int i9 = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i7 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof cq) {
                                Status status = ((cq) exception).getStatus();
                                i4 = status.a;
                                vx2 vx2Var = status.d;
                                if (vx2Var != null) {
                                    i5 = i4;
                                    i7 = vx2Var.b;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i7 = -1;
                        }
                        if (z) {
                            long j4 = this.e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i9 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        vud vudVar = new vud(new xt7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        rq9 rq9Var = hc5Var.y;
                        rq9Var.sendMessage(rq9Var.obtainMessage(18, vudVar));
                    }
                }
            }
        }
    }
}
