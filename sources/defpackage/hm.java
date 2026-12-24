package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class hm implements Callable {
    public final byte a;
    public final Object b;

    public hm(Object obj, byte b) {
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
                    return (Boolean) ((mm) obj).run();
                } catch (Exception e) {
                    tk4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                v33 v33Var = (v33) ((eg1) obj).f;
                v33Var.getClass();
                bb7.q();
                ab7 ab7Var = v33Var.c;
                String str = (String) ab7Var.b;
                if (!new File((File) ((am4) ab7Var.c).c, str).exists()) {
                    if (v33Var.e() == null || !v33Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((am4) ab7Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new f86((JsReplyProxyBoundaryInterface) obj);
            case 3:
                lf1 lf1Var = (lf1) ((aj4) obj).c;
                oi3 oi3Var = (oi3) lf1Var.a;
                zua zuaVar = (zua) lf1Var.c;
                String str2 = oi3Var.a;
                bb7.r();
                try {
                    HashMap b2 = oi3.b(zuaVar);
                    b73 b73Var = new b73(str2, b2);
                    b73Var.w("User-Agent", "Crashlytics Android SDK/20.1.1");
                    b73Var.w("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    oi3.a(b73Var, zuaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return oi3Var.c(b73Var.n());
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
