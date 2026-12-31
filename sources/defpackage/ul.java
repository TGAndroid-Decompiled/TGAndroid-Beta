package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class ul implements Callable {
    public final byte a;
    public final Object b;

    public ul(Object obj, byte b) {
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
                    return (Boolean) ((zl) obj).run();
                } catch (Exception e) {
                    qe4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                fz2 fz2Var = (fz2) ((be1) obj).f;
                fz2Var.getClass();
                f17.r();
                e17 e17Var = fz2Var.c;
                String str = (String) e17Var.b;
                if (!new File((File) ((xf4) e17Var.c).c, str).exists()) {
                    if (fz2Var.e() == null || !fz2Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((xf4) e17Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new vy5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                n39 n39Var = (n39) ((xc9) obj).c;
                ud3 ud3Var = (ud3) n39Var.f;
                rfa rfaVar = (rfa) n39Var.c;
                String str2 = ud3Var.a;
                f17.s();
                try {
                    HashMap b2 = ud3.b(rfaVar);
                    oh2 oh2Var = new oh2(str2, b2);
                    oh2Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    oh2Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ud3.a(oh2Var, rfaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ud3Var.c(oh2Var.n());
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
