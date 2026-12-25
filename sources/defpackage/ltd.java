package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class ltd implements OnCompleteListener {
    public final ec5 a;
    public final char b;
    public final iq c;
    public final long d;
    public final long e;

    public ltd(ec5 ec5Var, int i, iq iqVar, long j, long j2) {
        this.a = ec5Var;
        this.b = i;
        this.c = iqVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.vx2 a(defpackage.ftd r4, defpackage.dj0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ltd.a(ftd, dj0, int):vx2");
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
        ec5 ec5Var = this.a;
        if (ec5Var.f()) {
            n3a n3aVar = (n3a) m3a.V().b;
            if (n3aVar == null || n3aVar.b) {
                ftd ftdVar = (ftd) ec5Var.s.get(this.c);
                if (ftdVar != null) {
                    vb5 vb5Var = ftdVar.b;
                    if (vb5Var instanceof dj0) {
                        vb5 vb5Var2 = vb5Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = vb5Var2.v;
                        if (n3aVar != null) {
                            z &= n3aVar.c;
                            i = n3aVar.d;
                            i3 = n3aVar.e;
                            i2 = n3aVar.a;
                            if (vb5Var2.B != null && !vb5Var2.r()) {
                                vx2 a = a(ftdVar, vb5Var2, this.b);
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
                                tx2 tx2Var = status.d;
                                if (tx2Var != null) {
                                    i5 = i4;
                                    i7 = tx2Var.b;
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
                        mtd mtdVar = new mtd(new jt7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        rp9 rp9Var = ec5Var.y;
                        rp9Var.sendMessage(rp9Var.obtainMessage(18, mtdVar));
                    }
                }
            }
        }
    }
}
