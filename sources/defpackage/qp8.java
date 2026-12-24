package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
public final class qp8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final pp8 b;
    public boolean c;

    public qp8(pp8 pp8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = pp8Var;
        this.a = z;
    }

    public static int a(Context context) {
        boolean z;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                z = false;
            } else {
                z = e2f.b("EGL_EXT_protected_content");
            }
            if (!z) {
                return 0;
            }
            if (e2f.b("EGL_KHR_surfaceless_context")) {
                return 1;
            }
            return 2;
        } catch (j45 e2) {
            rtd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (qp8.class) {
            z = true;
            if (!e) {
                d = a(context);
                e = true;
            }
            if (d == 0) {
                z = false;
            }
        }
        return z;
    }

    @Override
    public final void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                pp8 pp8Var = this.b;
                pp8Var.b.getClass();
                pp8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
