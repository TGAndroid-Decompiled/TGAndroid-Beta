package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class o9d implements OnCompleteListener {
    public final k15 a;
    public final char b;
    public final go c;
    public final long d;
    public final long e;

    public o9d(k15 k15Var, int i, go goVar, long j, long j2) {
        this.a = k15Var;
        this.b = i;
        this.c = goVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.ht2 a(defpackage.i9d r4, defpackage.hg0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o9d.a(i9d, hg0, int):ht2");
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
        k15 k15Var = this.a;
        if (k15Var.f()) {
            lp9 lp9Var = (lp9) kp9.I0().b;
            if (lp9Var == null || lp9Var.b) {
                i9d i9dVar = (i9d) k15Var.s.get(this.c);
                if (i9dVar != null) {
                    a15 a15Var = i9dVar.b;
                    if (a15Var instanceof hg0) {
                        a15 a15Var2 = a15Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = a15Var2.v;
                        if (lp9Var != null) {
                            z &= lp9Var.c;
                            i = lp9Var.d;
                            i3 = lp9Var.e;
                            i2 = lp9Var.a;
                            if (a15Var2.B != null && !a15Var2.r()) {
                                ht2 a = a(i9dVar, a15Var2, this.b);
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
                            if (exception instanceof zn) {
                                Status status = ((zn) exception).getStatus();
                                i4 = status.a;
                                ft2 ft2Var = status.d;
                                if (ft2Var != null) {
                                    i5 = i4;
                                    i7 = ft2Var.b;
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
                        p9d p9dVar = new p9d(new jh7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        jb9 jb9Var = k15Var.y;
                        jb9Var.sendMessage(jb9Var.obtainMessage(18, p9dVar));
                    }
                }
            }
        }
    }
}
