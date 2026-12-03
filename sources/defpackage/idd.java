package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class idd implements OnCompleteListener {
    public final w35 a;
    public final char b;
    public final to c;
    public final long d;
    public final long e;

    public idd(w35 w35Var, int i, to toVar, long j, long j2) {
        this.a = w35Var;
        this.b = i;
        this.c = toVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.tu2 a(defpackage.cdd r4, defpackage.fh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.idd.a(cdd, fh0, int):tu2");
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
        w35 w35Var = this.a;
        if (w35Var.f()) {
            ls9 ls9Var = (ls9) ks9.D().b;
            if (ls9Var == null || ls9Var.b) {
                cdd cddVar = (cdd) w35Var.s.get(this.c);
                if (cddVar != null) {
                    m35 m35Var = cddVar.b;
                    if (m35Var instanceof fh0) {
                        m35 m35Var2 = m35Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = m35Var2.v;
                        if (ls9Var != null) {
                            z &= ls9Var.c;
                            i = ls9Var.d;
                            i3 = ls9Var.e;
                            i2 = ls9Var.a;
                            if (m35Var2.B != null && !m35Var2.r()) {
                                tu2 a = a(cddVar, m35Var2, this.b);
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
                            if (exception instanceof no) {
                                Status status = ((no) exception).getStatus();
                                i4 = status.a;
                                ru2 ru2Var = status.d;
                                if (ru2Var != null) {
                                    i5 = i4;
                                    i7 = ru2Var.b;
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
                        jdd jddVar = new jdd(new gk7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        ke9 ke9Var = w35Var.y;
                        ke9Var.sendMessage(ke9Var.obtainMessage(18, jddVar));
                    }
                }
            }
        }
    }
}
