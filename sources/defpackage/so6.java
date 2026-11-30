package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class so6 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final wp6 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public so6(MediaController mediaController, boolean z, boolean z2, wp6 wp6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = wp6Var;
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
        wp6 wp6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        String[] strArr = MediaController.W1;
        if (z2 || z3) {
            boolean z5 = wp6Var.b.V;
            synchronized (mediaController.b) {
                wp6Var.b.V = false;
            }
            mediaController.c0.remove(wp6Var);
            mediaController.a0.remove(wp6Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.f(z);
            if (wp6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == wp6Var) {
                wp6 wp6Var2 = MediaController.z().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (wp6Var2 != null) {
                    videoEncodingService2.a(wp6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.D0();
        }
        if (z2) {
            ep7.f(wp6Var.c).k(ep7.c2, wp6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            ep7.f(wp6Var.c).k(ep7.a2, wp6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        ep7 f2 = ep7.f(wp6Var.c);
        int i = ep7.b2;
        y57 y57Var = wp6Var.a;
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
        objArr[0] = y57Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
