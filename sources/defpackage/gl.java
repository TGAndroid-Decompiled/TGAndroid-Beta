package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class gl implements Callable {
    public final byte a;
    public final Object b;

    public gl(Object obj, byte b) {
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
                    return (Boolean) ((ll) obj).run();
                } catch (Exception e) {
                    zf4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                l13 l13Var = (l13) ((je1) obj).f;
                l13Var.getClass();
                b57.u();
                vj2 vj2Var = l13Var.c;
                String str = (String) vj2Var.b;
                if (!new File((File) ((eh4) vj2Var.c).c, str).exists()) {
                    if (l13Var.e() == null || !l13Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((eh4) vj2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new d26((JsReplyProxyBoundaryInterface) obj);
            case 3:
                rd1 rd1Var = (rd1) ((xq4) obj).c;
                kf3 kf3Var = (kf3) rd1Var.a;
                jna jnaVar = (jna) rd1Var.c;
                String str2 = kf3Var.b;
                b57.v();
                try {
                    HashMap b2 = kf3.b(jnaVar);
                    ue3 ue3Var = new ue3(str2, b2);
                    ue3Var.z("User-Agent", "Crashlytics Android SDK/20.1.1");
                    ue3Var.z("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    kf3.a(ue3Var, jnaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return kf3Var.c(ue3Var.r());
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
