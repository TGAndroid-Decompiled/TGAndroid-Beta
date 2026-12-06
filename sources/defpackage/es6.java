package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class es6 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final ht6 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public es6(MediaController mediaController, boolean z, boolean z2, ht6 ht6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = ht6Var;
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
        ht6 ht6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        if (z2 || z3) {
            boolean z5 = ht6Var.b.V;
            synchronized (mediaController.b) {
                ht6Var.b.V = false;
            }
            mediaController.c0.remove(ht6Var);
            mediaController.a0.remove(ht6Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.f(z);
            if (ht6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == ht6Var) {
                ht6 ht6Var2 = MediaController.z().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (ht6Var2 != null) {
                    videoEncodingService2.a(ht6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.C0();
        }
        if (z2) {
            yt7.f(ht6Var.c).k(yt7.e2, ht6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            yt7.f(ht6Var.c).k(yt7.c2, ht6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        yt7 f2 = yt7.f(ht6Var.c);
        int i = yt7.d2;
        k97 k97Var = ht6Var.a;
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
        objArr[0] = k97Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
