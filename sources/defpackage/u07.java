package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class u07 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final q17 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public u07(MediaController mediaController, boolean z, boolean z2, q17 q17Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = q17Var;
        this.e = file;
        this.f = f;
        this.h = j;
        this.n = z3;
        this.r = j2;
    }

    @Override
    public final void run() {
        boolean z;
        VideoEncodingService videoEncodingService;
        char c;
        long j;
        MediaController mediaController = this.a;
        boolean z2 = this.b;
        boolean z3 = this.c;
        q17 q17Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        if (z2 || z3) {
            boolean z5 = q17Var.b.W;
            synchronized (mediaController.b) {
                q17Var.b.W = false;
            }
            mediaController.f0.remove(q17Var);
            mediaController.d0.remove(q17Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.e(z);
            if (q17Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == q17Var) {
                q17 q17Var2 = MediaController.x().e0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (q17Var2 != null) {
                    videoEncodingService2.a(q17Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.x0();
        }
        if (z2) {
            v28.f(q17Var.c).k(v28.e2, q17Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            v28.f(q17Var.c).k(v28.c2, q17Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        v28 f2 = v28.f(q17Var.c);
        int i = v28.d2;
        qh7 qh7Var = q17Var.a;
        String file2 = file.toString();
        Long valueOf = Long.valueOf(j3);
        if (z3) {
            j = file.length();
        } else {
            j = 0;
        }
        Long valueOf2 = Long.valueOf(j);
        Float valueOf3 = Float.valueOf(f);
        Long valueOf4 = Long.valueOf(j2);
        Object[] objArr = new Object[6];
        objArr[0] = qh7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
