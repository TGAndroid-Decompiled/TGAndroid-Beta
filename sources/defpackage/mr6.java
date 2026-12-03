package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
public final class mr6 implements Runnable {
    public final MediaController a;
    public final boolean b;
    public final boolean c;
    public final ps6 d;
    public final File e;
    public final float f;
    public final long h;
    public final boolean n;
    public final long r;

    public mr6(MediaController mediaController, boolean z, boolean z2, ps6 ps6Var, File file, float f, long j, boolean z3, long j2) {
        this.a = mediaController;
        this.b = z;
        this.c = z2;
        this.d = ps6Var;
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
        ps6 ps6Var = this.d;
        File file = this.e;
        float f = this.f;
        long j2 = this.h;
        boolean z4 = this.n;
        long j3 = this.r;
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        if (z2 || z3) {
            boolean z5 = ps6Var.b.V;
            synchronized (mediaController.b) {
                ps6Var.b.V = false;
            }
            mediaController.c0.remove(ps6Var);
            mediaController.a0.remove(ps6Var);
            if (!z5 && !z2) {
                z = false;
            } else {
                z = true;
            }
            mediaController.f(z);
            if (ps6Var.d && (videoEncodingService = VideoEncodingService.e) != null && videoEncodingService.b == ps6Var) {
                ps6 ps6Var2 = MediaController.y().b0;
                VideoEncodingService videoEncodingService2 = VideoEncodingService.e;
                if (ps6Var2 != null) {
                    videoEncodingService2.a(ps6Var2);
                } else {
                    videoEncodingService2.stopSelf();
                }
            }
            mediaController.B0();
        }
        if (z2) {
            ds7.f(ps6Var.c).k(ds7.c2, ps6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
            return;
        }
        if (z4) {
            c = 1;
            ds7.f(ps6Var.c).k(ds7.a2, ps6Var.a, file.toString(), Float.valueOf(f), Long.valueOf(j2));
        } else {
            c = 1;
        }
        ds7 f2 = ds7.f(ps6Var.c);
        int i = ds7.b2;
        s87 s87Var = ps6Var.a;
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
        objArr[0] = s87Var;
        objArr[c] = file2;
        objArr[2] = valueOf;
        objArr[3] = valueOf2;
        objArr[4] = valueOf3;
        objArr[5] = valueOf4;
        f2.k(i, objArr);
    }
}
