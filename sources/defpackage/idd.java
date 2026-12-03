package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class idd implements OnCompleteListener {
    public final y35 a;
    public final char b;
    public final uo c;
    public final long d;
    public final long e;

    public idd(y35 y35Var, int i, uo uoVar, long j, long j2) {
        this.a = y35Var;
        this.b = i;
        this.c = uoVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.uu2 a(defpackage.cdd r4, defpackage.gh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.idd.a(cdd, gh0, int):uu2");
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
        y35 y35Var = this.a;
        if (y35Var.f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            if (ms9Var == null || ms9Var.b) {
                cdd cddVar = (cdd) y35Var.s.get(this.c);
                if (cddVar != null) {
                    o35 o35Var = cddVar.b;
                    if (o35Var instanceof gh0) {
                        o35 o35Var2 = o35Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = o35Var2.v;
                        if (ms9Var != null) {
                            z &= ms9Var.c;
                            i = ms9Var.d;
                            i3 = ms9Var.e;
                            i2 = ms9Var.a;
                            if (o35Var2.B != null && !o35Var2.r()) {
                                uu2 a = a(cddVar, o35Var2, this.b);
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
                            if (exception instanceof oo) {
                                Status status = ((oo) exception).getStatus();
                                i4 = status.a;
                                su2 su2Var = status.d;
                                if (su2Var != null) {
                                    i5 = i4;
                                    i7 = su2Var.b;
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
                        jdd jddVar = new jdd(new hk7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        le9 le9Var = y35Var.y;
                        le9Var.sendMessage(le9Var.obtainMessage(18, jddVar));
                    }
                }
            }
        }
    }
}
