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
                    ae4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                b03 b03Var = (b03) ((nd1) obj).f;
                b03Var.getClass();
                v07.y();
                u07 u07Var = b03Var.c;
                String str = (String) u07Var.b;
                if (!new File((File) ((ef4) u07Var.c).c, str).exists()) {
                    if (b03Var.e() == null || !b03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((ef4) u07Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new fy5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                uc1 uc1Var = (uc1) ((ap4) obj).c;
                yd3 yd3Var = (yd3) uc1Var.a;
                yga ygaVar = (yga) uc1Var.c;
                String str2 = yd3Var.b;
                v07.z();
                try {
                    HashMap c = yd3.c(ygaVar);
                    vn3 vn3Var = new vn3(str2, c);
                    vn3Var.B("User-Agent", "Crashlytics Android SDK/20.1.1");
                    vn3Var.B("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    yd3.b(vn3Var, ygaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + c;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return yd3Var.d(vn3Var.t());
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
