package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class uhd implements OnCompleteListener {
    public final l65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public uhd(l65 l65Var, int i, hp hpVar, long j, long j2) {
        this.a = l65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.ov2 a(defpackage.ohd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhd.a(ohd, rh0, int):ov2");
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
        l65 l65Var = this.a;
        if (l65Var.f()) {
            cw9 cw9Var = (cw9) bw9.z().b;
            if (cw9Var == null || cw9Var.b) {
                ohd ohdVar = (ohd) l65Var.s.get(this.c);
                if (ohdVar != null) {
                    b65 b65Var = ohdVar.b;
                    if (b65Var instanceof rh0) {
                        b65 b65Var2 = b65Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = b65Var2.v;
                        if (cw9Var != null) {
                            z &= cw9Var.c;
                            i = cw9Var.d;
                            i3 = cw9Var.e;
                            i2 = cw9Var.a;
                            if (b65Var2.B != null && !b65Var2.r()) {
                                ov2 a = a(ohdVar, b65Var2, this.b);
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
                        vhd vhdVar = new vhd(new um7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        di9 di9Var = l65Var.y;
                        di9Var.sendMessage(di9Var.obtainMessage(18, vhdVar));
                    }
                }
            }
        }
    }
}
