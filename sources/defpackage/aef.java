package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class aef implements OnCompleteListener {
    public final bc5 a;
    public final char b;
    public final gq c;
    public final long d;
    public final long e;

    public aef(bc5 bc5Var, int i, gq gqVar, long j, long j2) {
        this.a = bc5Var;
        this.b = i;
        this.c = gqVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.px2 a(defpackage.udf r4, defpackage.aj0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aef.a(udf, aj0, int):px2");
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
        bc5 bc5Var = this.a;
        if (bc5Var.f()) {
            h4a h4aVar = (h4a) g4a.C().b;
            if (h4aVar == null || h4aVar.b) {
                udf udfVar = (udf) bc5Var.s.get(this.c);
                if (udfVar != null) {
                    sb5 sb5Var = udfVar.b;
                    if (sb5Var instanceof aj0) {
                        sb5 sb5Var2 = sb5Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = sb5Var2.v;
                        if (h4aVar != null) {
                            z &= h4aVar.c;
                            i = h4aVar.d;
                            i3 = h4aVar.e;
                            i2 = h4aVar.a;
                            if (sb5Var2.B != null && !sb5Var2.r()) {
                                px2 a = a(udfVar, sb5Var2, this.b);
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
                            if (exception instanceof aq) {
                                Status status = ((aq) exception).getStatus();
                                i4 = status.a;
                                nx2 nx2Var = status.d;
                                if (nx2Var != null) {
                                    i5 = i4;
                                    i7 = nx2Var.b;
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
                        bef befVar = new bef(new tt7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        lq9 lq9Var = bc5Var.y;
                        lq9Var.sendMessage(lq9Var.obtainMessage(18, befVar));
                    }
                }
            }
        }
    }
}
