package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class bu6 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final zu6 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public bu6(MediaController mediaController, boolean z, boolean z2, zu6 zu6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = zu6Var;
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
        zu6 zu6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        if (z2 || z3) {
            boolean z5 = zu6Var.b.V;
            synchronized (mediaController.b) {
                zu6Var.b.V = false;
            }
            mediaController.c0.remove(zu6Var);
            mediaController.a0.remove(zu6Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.e(z);
            if (zu6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == zu6Var) {
                zu6 zu6Var2 = MediaController.y().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (zu6Var2 != null) {
                    videoEncodingService2.a(zu6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.x0();
        }
        if (z2) {
            sv7.f(zu6Var.c).k(sv7.e2, zu6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            sv7.f(zu6Var.c).k(sv7.c2, zu6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        sv7 f2 = sv7.f(zu6Var.c);
        int i = sv7.d2;
        bb7 bb7Var = zu6Var.a;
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
        objArr[0] = bb7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
