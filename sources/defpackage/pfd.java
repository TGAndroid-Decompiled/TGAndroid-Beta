package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class pfd implements OnCompleteListener {
    public final q55 a;
    public final char b;
    public final gp c;
    public final long d;
    public final long e;

    public pfd(q55 q55Var, int i, gp gpVar, long j, long j2) {
        this.a = q55Var;
        this.b = i;
        this.c = gpVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.cv2 a(defpackage.jfd r4, defpackage.rh0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pfd.a(jfd, rh0, int):cv2");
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
        q55 q55Var = this.a;
        if (q55Var.f()) {
            pu9 pu9Var = (pu9) ou9.B().b;
            if (pu9Var == null || pu9Var.b) {
                jfd jfdVar = (jfd) q55Var.s.get(this.c);
                if (jfdVar != null) {
                    h55 h55Var = jfdVar.b;
                    if (h55Var instanceof rh0) {
                        h55 h55Var2 = h55Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = h55Var2.v;
                        if (pu9Var != null) {
                            z &= pu9Var.c;
                            i = pu9Var.d;
                            i3 = pu9Var.e;
                            i2 = pu9Var.a;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                cv2 a = a(jfdVar, h55Var2, this.b);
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
                            if (exception instanceof ap) {
                                Status status = ((ap) exception).getStatus();
                                i4 = status.a;
                                av2 av2Var = status.d;
                                if (av2Var != null) {
                                    i5 = i4;
                                    i7 = av2Var.b;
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
                        qfd qfdVar = new qfd(new rl7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        vg9 vg9Var = q55Var.y;
                        vg9Var.sendMessage(vg9Var.obtainMessage(18, qfdVar));
                    }
                }
            }
        }
    }
}
