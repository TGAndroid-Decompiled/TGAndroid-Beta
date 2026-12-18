package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class hl implements Callable {
    public final byte a;
    public final Object b;

    public hl(Object obj, byte b) {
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
                    return (Boolean) ((ml) obj).run();
                } catch (Exception e) {
                    pj4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                t23 t23Var = (t23) ((ef1) obj).f;
                t23Var.getClass();
                p97.s();
                yk2 yk2Var = t23Var.c;
                String str = (String) yk2Var.b;
                if (!new File((File) ((wk4) yk2Var.c).c, str).exists()) {
                    if (t23Var.e() == null || !t23Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((wk4) yk2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new x66((JsReplyProxyBoundaryInterface) obj);
            case 3:
                le1 le1Var = (le1) ((iga) obj).c;
                ha5 ha5Var = (ha5) le1Var.e;
                ita itaVar = (ita) le1Var.b;
                String str2 = (String) ha5Var.a;
                p97.v();
                try {
                    HashMap y = ha5.y(itaVar);
                    re3 re3Var = new re3(str2, y);
                    re3Var.y("User-Agent", "Crashlytics Android SDK/20.1.1");
                    re3Var.y("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ha5.r(re3Var, itaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + y;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ha5Var.A(re3Var.p());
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
