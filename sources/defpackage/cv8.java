package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
public final class cv8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final bv8 b;
    public boolean c;

    public cv8(bv8 bv8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bv8Var;
        this.a = z;
    }

    public static int a(Context context) {
        boolean z;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                z = false;
            } else {
                z = i1e.t("EGL_EXT_protected_content");
            }
            if (!z) {
                return 0;
            }
            if (i1e.t("EGL_KHR_surfaceless_context")) {
                return 1;
            }
            return 2;
        } catch (u95 e2) {
            b2e.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (cv8.class) {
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
                bv8 bv8Var = this.b;
                bv8Var.b.getClass();
                bv8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
