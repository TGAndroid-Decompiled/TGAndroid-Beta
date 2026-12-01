package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class gcd implements OnCompleteListener {
    public final c35 a;
    public final char b;
    public final go c;
    public final long d;
    public final long e;

    public gcd(c35 c35Var, int i, go goVar, long j, long j2) {
        this.a = c35Var;
        this.b = i;
        this.c = goVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.bu2 a(defpackage.acd r4, defpackage.sg0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gcd.a(acd, sg0, int):bu2");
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
        c35 c35Var = this.a;
        if (c35Var.f()) {
            rr9 rr9Var = (rr9) qr9.z().b;
            if (rr9Var == null || rr9Var.b) {
                acd acdVar = (acd) c35Var.s.get(this.c);
                if (acdVar != null) {
                    s25 s25Var = acdVar.b;
                    if (s25Var instanceof sg0) {
                        s25 s25Var2 = s25Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = s25Var2.v;
                        if (rr9Var != null) {
                            z &= rr9Var.c;
                            i = rr9Var.d;
                            i3 = rr9Var.e;
                            i2 = rr9Var.a;
                            if (s25Var2.B != null && !s25Var2.r()) {
                                bu2 a = a(acdVar, s25Var2, this.b);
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
                            if (exception instanceof zn) {
                                Status status = ((zn) exception).getStatus();
                                i4 = status.a;
                                zt2 zt2Var = status.d;
                                if (zt2Var != null) {
                                    i5 = i4;
                                    i7 = zt2Var.b;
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
                        hcd hcdVar = new hcd(new mj7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        rd9 rd9Var = c35Var.y;
                        rd9Var.sendMessage(rd9Var.obtainMessage(18, hcdVar));
                    }
                }
            }
        }
    }
}
