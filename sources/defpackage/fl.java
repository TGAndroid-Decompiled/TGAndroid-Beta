package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.webrtc.TextureBufferImpl;
import org.webrtc.VideoFrame;
public final class fl implements Callable {
    public final byte a;
    public final Object b;

    public fl(Object obj, byte b) {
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
                    return (Boolean) ((kl) obj).run();
                } catch (Exception e) {
                    lf4.g(e, true);
                    return Boolean.FALSE;
                }
            case 1:
                b13 b13Var = (b13) ((je1) obj).f;
                b13Var.getClass();
                x27.x();
                w27 w27Var = b13Var.c;
                String str = (String) w27Var.b;
                if (!new File((File) ((qg4) w27Var.c).c, str).exists()) {
                    if (b13Var.e() == null || !b13Var.j.c()) {
                        z = false;
                    }
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((qg4) w27Var.c).c, str).delete();
                }
                return Boolean.valueOf(z);
            case 2:
                return new r06((JsReplyProxyBoundaryInterface) obj);
            case 3:
                rd1 rd1Var = (rd1) ((bq4) obj).c;
                af3 af3Var = (af3) rd1Var.a;
                uja ujaVar = (uja) rd1Var.c;
                String str2 = af3Var.a;
                x27.z();
                try {
                    HashMap b2 = af3.b(ujaVar);
                    wo3 wo3Var = new wo3(str2, b2);
                    wo3Var.A("User-Agent", "Crashlytics Android SDK/20.1.1");
                    wo3Var.A("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    af3.a(wo3Var, ujaVar);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + b2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return af3Var.c(wo3Var.s());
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
