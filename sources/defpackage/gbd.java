package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class gbd implements OnCompleteListener {
    public final e25 a;
    public final char b;
    public final ho c;
    public final long d;
    public final long e;

    public gbd(e25 e25Var, int i, ho hoVar, long j, long j2) {
        this.a = e25Var;
        this.b = i;
        this.c = hoVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.it2 a(defpackage.abd r4, defpackage.hg0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gbd.a(abd, hg0, int):it2");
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
        e25 e25Var = this.a;
        if (e25Var.f()) {
            sq9 sq9Var = (sq9) rq9.E0().b;
            if (sq9Var == null || sq9Var.b) {
                abd abdVar = (abd) e25Var.s.get(this.c);
                if (abdVar != null) {
                    v15 v15Var = abdVar.b;
                    if (v15Var instanceof hg0) {
                        v15 v15Var2 = v15Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = v15Var2.v;
                        if (sq9Var != null) {
                            z &= sq9Var.c;
                            i = sq9Var.d;
                            i3 = sq9Var.e;
                            i2 = sq9Var.a;
                            if (v15Var2.B != null && !v15Var2.r()) {
                                it2 a = a(abdVar, v15Var2, this.b);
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
                            if (exception instanceof ao) {
                                Status status = ((ao) exception).getStatus();
                                i4 = status.a;
                                gt2 gt2Var = status.d;
                                if (gt2Var != null) {
                                    i5 = i4;
                                    i7 = gt2Var.b;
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
                        hbd hbdVar = new hbd(new mi7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        qc9 qc9Var = e25Var.y;
                        qc9Var.sendMessage(qc9Var.obtainMessage(18, hbdVar));
                    }
                }
            }
        }
    }
}
