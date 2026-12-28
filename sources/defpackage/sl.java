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
                    tg4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                s03 s03Var = (s03) ((pe1) obj).f;
                s03Var.getClass();
                w37.w();
                fj2 fj2Var = s03Var.c;
                String str = (String) fj2Var.b;
                if (!new File((File) ((ai4) fj2Var.c).c, str).exists()) {
                    if (s03Var.e() == null || !s03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ai4) fj2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new f26((JsReplyProxyBoundaryInterface) obj);
            case 3:
                wd1 wd1Var = (wd1) ((ck9) obj).c;
                yd3 yd3Var = (yd3) wd1Var.a;
                hka hkaVar = (hka) wd1Var.c;
                String str2 = (String) yd3Var.b;
                w37.x();
                try {
                    HashMap u0 = yd3.u0(hkaVar);
                    bl2 bl2Var = new bl2(str2, u0);
                    bl2Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    bl2Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    yd3.m0(bl2Var, hkaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + u0;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return yd3Var.v0(bl2Var.n());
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
