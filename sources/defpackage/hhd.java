package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class hhd implements OnCompleteListener {
    public final g65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public hhd(g65 g65Var, int i, hp hpVar, long j, long j2) {
        this.a = g65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.ov2 a(defpackage.bhd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhd.a(bhd, rh0, int):ov2");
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
        g65 g65Var = this.a;
        if (g65Var.f()) {
            wv9 wv9Var = (wv9) vv9.z().b;
            if (wv9Var == null || wv9Var.b) {
                bhd bhdVar = (bhd) g65Var.s.get(this.c);
                if (bhdVar != null) {
                    w55 w55Var = bhdVar.b;
                    if (w55Var instanceof rh0) {
                        w55 w55Var2 = w55Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = w55Var2.v;
                        if (wv9Var != null) {
                            z &= wv9Var.c;
                            i = wv9Var.d;
                            i3 = wv9Var.e;
                            i2 = wv9Var.a;
                            if (w55Var2.B != null && !w55Var2.r()) {
                                ov2 a = a(bhdVar, w55Var2, this.b);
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
                        ihd ihdVar = new ihd(new om7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        xh9 xh9Var = g65Var.y;
                        xh9Var.sendMessage(xh9Var.obtainMessage(18, ihdVar));
                    }
                }
            }
        }
    }
}
