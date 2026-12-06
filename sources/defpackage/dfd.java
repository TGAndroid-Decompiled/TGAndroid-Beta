package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class dfd implements OnCompleteListener {
    public final m45 a;
    public final char b;
    public final zo c;
    public final long d;
    public final long e;

    public dfd(m45 m45Var, int i, zo zoVar, long j, long j2) {
        this.a = m45Var;
        this.b = i;
        this.c = zoVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.yu2 a(defpackage.xed r4, defpackage.kh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfd.a(xed, kh0, int):yu2");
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
        m45 m45Var = this.a;
        if (m45Var.f()) {
            cu9 cu9Var = (cu9) bu9.m().b;
            if (cu9Var == null || cu9Var.b) {
                xed xedVar = (xed) m45Var.s.get(this.c);
                if (xedVar != null) {
                    c45 c45Var = xedVar.b;
                    if (c45Var instanceof kh0) {
                        c45 c45Var2 = c45Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = c45Var2.v;
                        if (cu9Var != null) {
                            z &= cu9Var.c;
                            i = cu9Var.d;
                            i3 = cu9Var.e;
                            i2 = cu9Var.a;
                            if (c45Var2.B != null && !c45Var2.r()) {
                                yu2 a = a(xedVar, c45Var2, this.b);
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
                            if (exception instanceof to) {
                                Status status = ((to) exception).getStatus();
                                i4 = status.a;
                                wu2 wu2Var = status.d;
                                if (wu2Var != null) {
                                    i5 = i4;
                                    i7 = wu2Var.b;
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
                        efd efdVar = new efd(new yk7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        ag9 ag9Var = m45Var.y;
                        ag9Var.sendMessage(ag9Var.obtainMessage(18, efdVar));
                    }
                }
            }
        }
    }
}
