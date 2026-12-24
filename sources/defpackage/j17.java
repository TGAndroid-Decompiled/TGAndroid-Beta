package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class j17 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final f27 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public j17(MediaController mediaController, boolean z, boolean z2, f27 f27Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = f27Var;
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
        f27 f27Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        if (z2 || z3) {
            boolean z5 = f27Var.b.W;
            synchronized (mediaController.b) {
                f27Var.b.W = false;
            }
            mediaController.f0.remove(f27Var);
            mediaController.d0.remove(f27Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.e(z);
            if (f27Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == f27Var) {
                f27 f27Var2 = MediaController.x().e0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (f27Var2 != null) {
                    videoEncodingService2.a(f27Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.x0();
        }
        if (z2) {
            j38.f(f27Var.c).k(j38.e2, f27Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            j38.f(f27Var.c).k(j38.c2, f27Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        j38 f2 = j38.f(f27Var.c);
        int i = j38.d2;
        fi7 fi7Var = f27Var.a;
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
        objArr[0] = fi7Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
