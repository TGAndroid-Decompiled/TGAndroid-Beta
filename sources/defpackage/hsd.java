package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class hsd implements OnCompleteListener {
    public final za5 a;
    public final char b;
    public final ip c;
    public final long d;
    public final long e;

    public hsd(za5 za5Var, int i, ip ipVar, long j, long j2) {
        this.a = za5Var;
        this.b = i;
        this.c = ipVar;
        this.d = j;
        this.e = j2;
    }

    public static defpackage.uw2 a(defpackage.bsd r4, defpackage.di0 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsd.a(bsd, di0, int):uw2");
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
        za5 za5Var = this.a;
        if (za5Var.f()) {
            z2a z2aVar = (z2a) y2a.V().b;
            if (z2aVar == null || z2aVar.b) {
                bsd bsdVar = (bsd) za5Var.s.get(this.c);
                if (bsdVar != null) {
                    oa5 oa5Var = bsdVar.b;
                    if (oa5Var instanceof di0) {
                        oa5 oa5Var2 = oa5Var;
                        long j3 = this.d;
                        int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                        boolean z2 = true;
                        int i7 = 0;
                        if (i6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        short s = oa5Var2.v;
                        if (z2aVar != null) {
                            z &= z2aVar.c;
                            i = z2aVar.d;
                            i3 = z2aVar.e;
                            i2 = z2aVar.a;
                            if (oa5Var2.B != null && !oa5Var2.r()) {
                                uw2 a = a(bsdVar, oa5Var2, this.b);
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
                            if (exception instanceof cp) {
                                Status status = ((cp) exception).getStatus();
                                i4 = status.a;
                                sw2 sw2Var = status.d;
                                if (sw2Var != null) {
                                    i5 = i4;
                                    i7 = sw2Var.b;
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
                        isd isdVar = new isd(new ls7(this.b, i5, i7, j, j2, null, null, s, i9), i2, i8, i3);
                        yo9 yo9Var = za5Var.y;
                        yo9Var.sendMessage(yo9Var.obtainMessage(18, isdVar));
                    }
                }
            }
        }
    }
}
