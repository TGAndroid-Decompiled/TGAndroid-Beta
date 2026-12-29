package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class e8g implements OnCompleteListener {
    public final a85 a;
    public final char b;
    public final tp c;
    public final long d;
    public final long e;

    public e8g(a85 a85Var, int i, tp tpVar, long j, long j2) {
        this.a = a85Var;
        this.b = i;
        this.c = tpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.yu2 a(defpackage.y7g r4, defpackage.hi0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e8g.a(y7g, hi0, int):yu2");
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
        a85 a85Var = this.a;
        if (a85Var.f()) {
            tw9 tw9Var = (tw9) sw9.I0().b;
            if (tw9Var == null || tw9Var.b) {
                y7g y7gVar = (y7g) a85Var.s.get(this.c);
                if (y7gVar != null) {
                    q75 q75Var = y7gVar.b;
                    if (q75Var instanceof hi0) {
                        q75 q75Var2 = q75Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = q75Var2.v;
                        if (tw9Var != null) {
                            z &= tw9Var.c;
                            i = tw9Var.d;
                            i3 = tw9Var.e;
                            i2 = tw9Var.a;
                            if (q75Var2.B != null && !q75Var2.r()) {
                                yu2 a = a(y7gVar, q75Var2, this.b);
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
                            if (exception instanceof np) {
                                Status status = ((np) exception).getStatus();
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
                        f8g f8gVar = new f8g(new vn7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        yi9 yi9Var = a85Var.y;
                        yi9Var.sendMessage(yi9Var.obtainMessage(18, f8gVar));
                    }
                }
            }
        }
    }
}
