package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class sl implements Callable {
    public final byte a;
    public final Object b;

    public sl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        VideoFrame.I420Buffer lambda$toI420$1;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (Boolean) ((xl) obj).run();
                } catch (Exception e) {
                    ug4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                u03 u03Var = (u03) ((qe1) obj).f;
                u03Var.getClass();
                d57.w();
                gj2 gj2Var = u03Var.c;
                String str = (String) gj2Var.b;
                if (!new File((File) ((bi4) gj2Var.c).c, str).exists()) {
                    if (u03Var.e() == null || !u03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((bi4) gj2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new g26((JsReplyProxyBoundaryInterface) obj);
            case 3:
                w89 w89Var = (w89) ((ul9) obj).c;
                zd3 zd3Var = (zd3) w89Var.f;
                cma cmaVar = (cma) w89Var.c;
                String str2 = (String) zd3Var.b;
                d57.x();
                try {
                    HashMap s0 = zd3.s0(cmaVar);
                    cl2 cl2Var = new cl2(str2, s0);
                    cl2Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    cl2Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    zd3.n0(cl2Var, cmaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + s0;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return zd3Var.u0(cl2Var.n());
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
                    return null;
                }
            default:
                lambda$toI420$1 = ((TextureBufferImpl) obj).lambda$toI420$1();
                return lambda$toI420$1;
        }
    }
}
