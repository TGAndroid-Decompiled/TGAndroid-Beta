package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class lk implements Callable {
    public final byte a;
    public final Object b;

    public lk(Object obj, byte b) {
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
                    return (Boolean) ((qk) obj).run();
                } catch (Exception e) {
                    yc4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                hz2 hz2Var = (hz2) ((bd1) obj).f;
                hz2Var.getClass();
                vy6.v();
                th2 th2Var = hz2Var.c;
                String str = (String) th2Var.b;
                if (!new File((File) ((ce4) th2Var.c).c, str).exists()) {
                    if (hz2Var.e() == null || !hz2Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ce4) th2Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new dw5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                v09 v09Var = (v09) ((rn4) obj).c;
                bd3 bd3Var = (bd3) v09Var.f;
                oea oeaVar = (oea) v09Var.c;
                String str2 = bd3Var.a;
                vy6.w();
                try {
                    HashMap b2 = bd3.b(oeaVar);
                    zm3 zm3Var = new zm3(str2, b2);
                    zm3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    zm3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    bd3.a(zm3Var, oeaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return bd3Var.c(zm3Var.s());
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
