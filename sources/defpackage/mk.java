package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class mk implements Callable {
    public final byte a;
    public final Object b;

    public mk(Object obj, byte b) {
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
                    return (Boolean) ((rk) obj).run();
                } catch (Exception e) {
                    ed4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                iz2 iz2Var = (iz2) ((bd1) obj).f;
                iz2Var.getClass();
                wz6.w();
                uh2 uh2Var = iz2Var.c;
                String str = (String) uh2Var.b;
                if (!new File((File) ((ie4) uh2Var.c).c, str).exists()) {
                    if (iz2Var.e() == null || !iz2Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ie4) uh2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new gx5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                jc1 jc1Var = (jc1) ((wn4) obj).c;
                ed3 ed3Var = (ed3) jc1Var.a;
                ufa ufaVar = (ufa) jc1Var.c;
                String str2 = ed3Var.a;
                wz6.x();
                try {
                    HashMap b2 = ed3.b(ufaVar);
                    cn3 cn3Var = new cn3(str2, b2);
                    cn3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    cn3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ed3.a(cn3Var, ufaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ed3Var.c(cn3Var.s());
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
