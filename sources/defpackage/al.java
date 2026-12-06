package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class al implements Callable {
    public final byte a;
    public final Object b;

    public al(Object obj, byte b) {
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
                    return (Boolean) ((el) obj).run();
                } catch (Exception e) {
                    if4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                z03 z03Var = (z03) ((fe1) obj).f;
                z03Var.getClass();
                f27.u();
                e27 e27Var = z03Var.c;
                String str = (String) e27Var.b;
                if (!new File((File) ((ng4) e27Var.c).c, str).exists()) {
                    if (z03Var.e() == null || !z03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ng4) e27Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new pz5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                md1 md1Var = (md1) ((xp4) obj).c;
                xe3 xe3Var = (xe3) md1Var.a;
                gja gjaVar = (gja) md1Var.c;
                String str2 = xe3Var.b;
                f27.w();
                try {
                    HashMap c = xe3.c(gjaVar);
                    uo3 uo3Var = new uo3(str2, c);
                    uo3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    uo3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    xe3.b(uo3Var, gjaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + c;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return xe3Var.d(uo3Var.s());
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
