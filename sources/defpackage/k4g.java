package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class k4g implements OnCompleteListener {
    public final z75 a;
    public final char b;
    public final tp c;
    public final long d;
    public final long e;

    public k4g(z75 z75Var, int i, tp tpVar, long j, long j2) {
        this.a = z75Var;
        this.b = i;
        this.c = tpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.xu2 a(defpackage.e4g r4, defpackage.hi0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4g.a(e4g, hi0, int):xu2");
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
        z75 z75Var = this.a;
        if (z75Var.f()) {
            zu9 zu9Var = (zu9) yu9.I0().b;
            if (zu9Var == null || zu9Var.b) {
                e4g e4gVar = (e4g) z75Var.s.get(this.c);
                if (e4gVar != null) {
                    p75 p75Var = e4gVar.b;
                    if (p75Var instanceof hi0) {
                        p75 p75Var2 = p75Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = p75Var2.v;
                        if (zu9Var != null) {
                            z &= zu9Var.c;
                            i = zu9Var.d;
                            i3 = zu9Var.e;
                            i2 = zu9Var.a;
                            if (p75Var2.B != null && !p75Var2.r()) {
                                xu2 a = a(e4gVar, p75Var2, this.b);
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
                                vu2 vu2Var = status.d;
                                if (vu2Var != null) {
                                    i5 = i4;
                                    i7 = vu2Var.b;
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
                        l4g l4gVar = new l4g(new qm7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        gh9 gh9Var = z75Var.y;
                        gh9Var.sendMessage(gh9Var.obtainMessage(18, l4gVar));
                    }
                }
            }
        }
    }
}
