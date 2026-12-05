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
                    ef4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                u03 u03Var = (u03) ((ae1) obj).f;
                u03Var.getClass();
                z17.y();
                y17 y17Var = u03Var.c;
                String str = (String) y17Var.b;
                if (!new File((File) ((jg4) y17Var.c).c, str).exists()) {
                    if (u03Var.e() == null || !u03Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((jg4) y17Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new kz5((JsReplyProxyBoundaryInterface) obj);
            case 3:
                hd1 hd1Var = (hd1) ((cq4) obj).c;
                re3 re3Var = (re3) hd1Var.a;
                via viaVar = (via) hd1Var.c;
                String str2 = re3Var.b;
                z17.z();
                try {
                    HashMap e2 = re3.e(viaVar);
                    oo3 oo3Var = new oo3(str2, e2);
                    oo3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    oo3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    re3.d(oo3Var, viaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + e2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return re3Var.f(oo3Var.s());
                } catch (IOException e3) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e3);
                    return null;
                }
            default:
                lambda$toI420$1 = ((TextureBufferImpl) obj).lambda$toI420$1();
                return lambda$toI420$1;
        }
    }
}
