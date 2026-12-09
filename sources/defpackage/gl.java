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
                    mf4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                e13 e13Var = (e13) ((ke1) obj).f;
                e13Var.getClass();
                j37.x();
                i37 i37Var = e13Var.c;
                String str = (String) i37Var.b;
                if (!new File((File) ((rg4) i37Var.c).c, str).exists()) {
                    if (e13Var.e() == null || !e13Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((rg4) i37Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new t06((JsReplyProxyBoundaryInterface) obj);
            case 3:
                rd1 rd1Var = (rd1) ((dq4) obj).c;
                cf3 cf3Var = (cf3) rd1Var.a;
                bka bkaVar = (bka) rd1Var.c;
                String str2 = cf3Var.a;
                j37.y();
                try {
                    HashMap b2 = cf3.b(bkaVar);
                    xo3 xo3Var = new xo3(str2, b2);
                    xo3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    xo3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    cf3.a(xo3Var, bkaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return cf3Var.c(xo3Var.s());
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
