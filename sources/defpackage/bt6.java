package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class bt6 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final au6 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public bt6(MediaController mediaController, boolean z, boolean z2, au6 au6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = au6Var;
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
        au6 au6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.J1;
        if (z2 || z3) {
            boolean z5 = au6Var.b.V;
            synchronized (mediaController.b) {
                au6Var.b.V = false;
            }
            mediaController.c0.remove(au6Var);
            mediaController.a0.remove(au6Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.e(z);
            if (au6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == au6Var) {
                au6 au6Var2 = MediaController.y().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (au6Var2 != null) {
                    videoEncodingService2.a(au6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.y0();
        }
        if (z2) {
            ru7.f(au6Var.c).k(ru7.e2, au6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            ru7.f(au6Var.c).k(ru7.c2, au6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        ru7 f2 = ru7.f(au6Var.c);
        int i = ru7.d2;
        ca7 ca7Var = au6Var.a;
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
        objArr[0] = ca7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
