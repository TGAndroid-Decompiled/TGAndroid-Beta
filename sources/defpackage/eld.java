package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class eld implements OnCompleteListener {
    public final t65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public eld(t65 t65Var, int i, hp hpVar, long j, long j2) {
        this.a = t65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.mv2 a(defpackage.ykd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eld.a(ykd, rh0, int):mv2");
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
        t65 t65Var = this.a;
        if (t65Var.f()) {
            wx9 wx9Var = (wx9) vx9.a0().b;
            if (wx9Var == null || wx9Var.b) {
                ykd ykdVar = (ykd) t65Var.s.get(this.c);
                if (ykdVar != null) {
                    k65 k65Var = ykdVar.b;
                    if (k65Var instanceof rh0) {
                        k65 k65Var2 = k65Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = k65Var2.v;
                        if (wx9Var != null) {
                            z &= wx9Var.c;
                            i = wx9Var.d;
                            i3 = wx9Var.e;
                            i2 = wx9Var.a;
                            if (k65Var2.B != null && !k65Var2.r()) {
                                mv2 a = a(ykdVar, k65Var2, this.b);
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
                                kv2 kv2Var = status.d;
                                if (kv2Var != null) {
                                    i5 = i4;
                                    i7 = kv2Var.b;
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
                        fld fldVar = new fld(new wn7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        yj9 yj9Var = t65Var.y;
                        yj9Var.sendMessage(yj9Var.obtainMessage(18, fldVar));
                    }
                }
            }
        }
    }
}
