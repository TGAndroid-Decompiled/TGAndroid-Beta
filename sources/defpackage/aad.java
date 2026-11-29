package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class aad implements OnCompleteListener {
    public final f25 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    public aad(f25 f25Var, int i, hp hpVar, long j, long j2) {
        this.a = f25Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.eu2 a(defpackage.u9d r4, defpackage.ih0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aad.a(u9d, ih0, int):eu2");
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
        f25 f25Var = this.a;
        if (f25Var.f()) {
            up9 up9Var = (up9) tp9.E0().b;
            if (up9Var == null || up9Var.b) {
                u9d u9dVar = (u9d) f25Var.s.get(this.c);
                if (u9dVar != null) {
                    w15 w15Var = u9dVar.b;
                    if (w15Var instanceof ih0) {
                        w15 w15Var2 = w15Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = w15Var2.v;
                        if (up9Var != null) {
                            z &= up9Var.c;
                            i = up9Var.d;
                            i3 = up9Var.e;
                            i2 = up9Var.a;
                            if (w15Var2.B != null && !w15Var2.r()) {
                                eu2 a = a(u9dVar, w15Var2, this.b);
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
                                cu2 cu2Var = status.d;
                                if (cu2Var != null) {
                                    i5 = i4;
                                    i7 = cu2Var.b;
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
                        bad badVar = new bad(new fi7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        tb9 tb9Var = f25Var.y;
                        tb9Var.sendMessage(tb9Var.obtainMessage(18, badVar));
                    }
                }
            }
        }
    }
}
