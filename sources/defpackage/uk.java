package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class uk implements Callable {
    public final byte a;
    public final Object b;

    public uk(Object obj, byte b) {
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
                    return (Boolean) ((zk) obj).run();
                } catch (Exception e) {
                    ve4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                v03 v03Var = (v03) ((ae1) obj).f;
                v03Var.getClass();
                p17.y();
                o17 o17Var = v03Var.c;
                String str = (String) o17Var.b;
                if (!new File((File) ((ag4) o17Var.c).c, str).exists()) {
                    if (v03Var.e() == null || !v03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ag4) o17Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new az5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                hd1 hd1Var = (hd1) ((up4) obj).c;
                se3 se3Var = (se3) hd1Var.a;
                oha ohaVar = (oha) hd1Var.c;
                String str2 = se3Var.a;
                p17.z();
                try {
                    HashMap c = se3.c(ohaVar);
                    oo3 oo3Var = new oo3(str2, c);
                    oo3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    oo3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    se3.b(oo3Var, ohaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + c;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return se3Var.d(oo3Var.s());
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
