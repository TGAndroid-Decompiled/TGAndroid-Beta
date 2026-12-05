package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class j50 implements vmb {
    public final byte a;

    public j50(byte b) {
        this.a = b;
    }

    @Override
    public final Object get() {
        boolean z;
        Object ql7Var;
        switch (this.a) {
            case 0:
                if (Build.VERSION.SDK_INT > 37 && Objects.equals(wjc.J("persist.audio.compressed_offload_implicit_aac"), "false")) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof ql7) {
                    return (ql7) newSingleThreadExecutor;
                }
                if (newSingleThreadExecutor instanceof ScheduledExecutorService) {
                    ql7Var = new tl7((ScheduledExecutorService) newSingleThreadExecutor);
                } else {
                    ql7Var = new ql7(newSingleThreadExecutor);
                }
                return ql7Var;
            case 2:
                byte[] bArr = new byte[12];
                me3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new de3(new ag0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, dg9.h);
            case 4:
                String J = wjc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return kye.f(J);
            case 5:
                Resources system = Resources.getSystem();
                int i = system.getDisplayMetrics().widthPixels;
                try {
                    i = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused) {
                }
                return Integer.valueOf(i);
            case 6:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e) {
                    rla.l(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
