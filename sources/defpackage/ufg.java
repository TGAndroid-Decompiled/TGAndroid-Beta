package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class ufg implements OnCompleteListener {
    public final f55 a;
    public final char b;
    public final vp c;
    public final long d;
    public final long e;

    public ufg(f55 f55Var, int i, vp vpVar, long j, long j2) {
        this.a = f55Var;
        this.b = i;
        this.c = vpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.it2 a(defpackage.ofg r4, defpackage.bi0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufg.a(ofg, bi0, int):it2");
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
        f55 f55Var = this.a;
        if (f55Var.f()) {
            uq9 uq9Var = (uq9) tq9.g0().b;
            if (uq9Var == null || uq9Var.b) {
                ofg ofgVar = (ofg) f55Var.s.get(this.c);
                if (ofgVar != null) {
                    w45 w45Var = ofgVar.b;
                    if (w45Var instanceof bi0) {
                        w45 w45Var2 = w45Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = w45Var2.v;
                        if (uq9Var != null) {
                            z &= uq9Var.c;
                            i = uq9Var.d;
                            i3 = uq9Var.e;
                            i2 = uq9Var.a;
                            if (w45Var2.B != null && !w45Var2.r()) {
                                it2 a = a(ofgVar, w45Var2, this.b);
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
                            if (exception instanceof pp) {
                                Status status = ((pp) exception).getStatus();
                                i4 = status.a;
                                gt2 gt2Var = status.d;
                                if (gt2Var != null) {
                                    i5 = i4;
                                    i7 = gt2Var.b;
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
                        vfg vfgVar = new vfg(new pj7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        od9 od9Var = f55Var.y;
                        od9Var.sendMessage(od9Var.obtainMessage(18, vfgVar));
                    }
                }
            }
        }
    }
}
