package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class qhd implements OnCompleteListener {
    public final i65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public qhd(i65 i65Var, int i, hp hpVar, long j, long j2) {
        this.a = i65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.ov2 a(defpackage.khd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qhd.a(khd, rh0, int):ov2");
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
        i65 i65Var = this.a;
        if (i65Var.f()) {
            zv9 zv9Var = (zv9) yv9.z().b;
            if (zv9Var == null || zv9Var.b) {
                khd khdVar = (khd) i65Var.s.get(this.c);
                if (khdVar != null) {
                    y55 y55Var = khdVar.b;
                    if (y55Var instanceof rh0) {
                        y55 y55Var2 = y55Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = y55Var2.v;
                        if (zv9Var != null) {
                            z &= zv9Var.c;
                            i = zv9Var.d;
                            i3 = zv9Var.e;
                            i2 = zv9Var.a;
                            if (y55Var2.B != null && !y55Var2.r()) {
                                ov2 a = a(khdVar, y55Var2, this.b);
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
                            if (exception instanceof bp) {
                                Status status = ((bp) exception).getStatus();
                                i4 = status.a;
                                mv2 mv2Var = status.d;
                                if (mv2Var != null) {
                                    i5 = i4;
                                    i7 = mv2Var.b;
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
                        rhd rhdVar = new rhd(new rm7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        ai9 ai9Var = i65Var.y;
                        ai9Var.sendMessage(ai9Var.obtainMessage(18, rhdVar));
                    }
                }
            }
        }
    }
}
