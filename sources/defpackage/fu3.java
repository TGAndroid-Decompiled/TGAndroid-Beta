package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.CountDownLatch;
public final class fu3 implements r28 {
    public final String a;
    public final long[] b;
    public final gu3 c;
    public final File[] d;
    public final File e;
    public final CountDownLatch f;

    public fu3(String str, long[] jArr, gu3 gu3Var, File[] fileArr, File file, CountDownLatch countDownLatch) {
        this.a = str;
        this.b = jArr;
        this.c = gu3Var;
        this.d = fileArr;
        this.e = file;
        this.f = countDownLatch;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        File file;
        if (objArr.length != 0) {
            Object obj2 = objArr[0];
            String str = this.a;
            if (str.equals(obj2)) {
                this.b[0] = SystemClock.elapsedRealtime();
                if (i == v28.Z1) {
                    gu3 gu3Var = this.c;
                    if (gu3Var != null) {
                        gu3Var.a(((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue());
                        return;
                    }
                    return;
                }
                if (i == v28.a2) {
                    if (objArr.length > 1) {
                        Object obj3 = objArr[1];
                        if (obj3 instanceof File) {
                            file = (File) obj3;
                            this.d[0] = file;
                        }
                    }
                    file = this.e;
                    this.d[0] = file;
                } else if (i == v28.b2) {
                    StringBuilder p = k09.p("Dictation: speech models: ", str, " download failed (");
                    if (objArr.length > 1) {
                        obj = objArr[1];
                    } else {
                        obj = "";
                    }
                    p.append(obj);
                    p.append(")");
                    rk4.b(p.toString());
                    cq7.g1().edit().remove("speech_models_checked").apply();
                } else {
                    return;
                }
                this.f.countDown();
            }
        }
    }
}
