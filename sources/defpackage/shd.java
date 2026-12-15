package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class shd implements OnCompleteListener {
    public final j65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public shd(j65 j65Var, int i, hp hpVar, long j, long j2) {
        this.a = j65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.ov2 a(defpackage.mhd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shd.a(mhd, rh0, int):ov2");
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
        j65 j65Var = this.a;
        if (j65Var.f()) {
            aw9 aw9Var = (aw9) zv9.z().b;
            if (aw9Var == null || aw9Var.b) {
                mhd mhdVar = (mhd) j65Var.s.get(this.c);
                if (mhdVar != null) {
                    z55 z55Var = mhdVar.b;
                    if (z55Var instanceof rh0) {
                        z55 z55Var2 = z55Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = z55Var2.v;
                        if (aw9Var != null) {
                            z &= aw9Var.c;
                            i = aw9Var.d;
                            i3 = aw9Var.e;
                            i2 = aw9Var.a;
                            if (z55Var2.B != null && !z55Var2.r()) {
                                ov2 a = a(mhdVar, z55Var2, this.b);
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
                        thd thdVar = new thd(new sm7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        bi9 bi9Var = j65Var.y;
                        bi9Var.sendMessage(bi9Var.obtainMessage(18, thdVar));
                    }
                }
            }
        }
    }
}
