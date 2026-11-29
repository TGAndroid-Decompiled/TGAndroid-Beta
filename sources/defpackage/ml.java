package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class ml implements Callable {
    public final byte a;
    public final Object b;

    public ml(Object obj, byte b) {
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
                    return (Boolean) ((rl) obj).run();
                } catch (Exception e) {
                    fd4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                d03 d03Var = (d03) ((ae1) obj).f;
                d03Var.getClass();
                oz6.w();
                nz6 nz6Var = d03Var.c;
                String str = (String) nz6Var.b;
                if (!new File((File) ((je4) nz6Var.c).c, str).exists()) {
                    if (d03Var.e() == null || !d03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((je4) nz6Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new yw5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                d19 d19Var = (d19) ((do4) obj).c;
                ae3 ae3Var = (ae3) d19Var.f;
                uea ueaVar = (uea) d19Var.c;
                String str2 = ae3Var.a;
                oz6.x();
                try {
                    HashMap b2 = ae3.b(ueaVar);
                    wn3 wn3Var = new wn3(str2, b2);
                    wn3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    wn3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ae3.a(wn3Var, ueaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ae3Var.c(wn3Var.s());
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
