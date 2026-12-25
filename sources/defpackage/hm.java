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
                    rk4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                t33 t33Var = (t33) ((cg1) obj).f;
                t33Var.getClass();
                ma7.q();
                la7 la7Var = t33Var.c;
                String str = (String) la7Var.b;
                if (!new File((File) ((yl4) la7Var.c).c, str).exists()) {
                    if (t33Var.e() == null || !t33Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((yl4) la7Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new c86((JsReplyProxyBoundaryInterface) obj);
            case 3:
                jf1 jf1Var = (jf1) ((yi4) obj).c;
                mi3 mi3Var = (mi3) jf1Var.a;
                zta ztaVar = (zta) jf1Var.c;
                String str2 = mi3Var.a;
                ma7.r();
                try {
                    HashMap b2 = mi3.b(ztaVar);
                    z63 z63Var = new z63(str2, b2);
                    z63Var.w("User-Agent", "Crashlytics Android SDK/20.1.1");
                    z63Var.w("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    mi3.a(z63Var, ztaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return mi3Var.c(z63Var.n());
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
