package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class jdd implements OnCompleteListener {
    public final x35 a;
    public final char b;
    public final to c;
    public final long d;
    public final long e;

    public jdd(x35 x35Var, int i, to toVar, long j, long j2) {
        this.a = x35Var;
        this.b = i;
        this.c = toVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.tu2 a(defpackage.ddd r4, defpackage.fh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdd.a(ddd, fh0, int):tu2");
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
        x35 x35Var = this.a;
        if (x35Var.f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            if (ms9Var == null || ms9Var.b) {
                ddd dddVar = (ddd) x35Var.s.get(this.c);
                if (dddVar != null) {
                    n35 n35Var = dddVar.b;
                    if (n35Var instanceof fh0) {
                        n35 n35Var2 = n35Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = n35Var2.v;
                        if (ms9Var != null) {
                            z &= ms9Var.c;
                            i = ms9Var.d;
                            i3 = ms9Var.e;
                            i2 = ms9Var.a;
                            if (n35Var2.B != null && !n35Var2.r()) {
                                tu2 a = a(dddVar, n35Var2, this.b);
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
                        kdd kddVar = new kdd(new hk7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        le9 le9Var = x35Var.y;
                        le9Var.sendMessage(le9Var.obtainMessage(18, kddVar));
                    }
                }
            }
        }
    }
}
