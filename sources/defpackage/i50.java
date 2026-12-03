package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class i50 implements hlb {
    public final byte a;

    public i50(byte b) {
        this.a = b;
    }

    @Override
    public final Object get() {
        boolean z;
        Object el7Var;
        switch (this.a) {
            case 0:
                if (Build.VERSION.SDK_INT > 37 && Objects.equals(gic.J("persist.audio.compressed_offload_implicit_aac"), "false")) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof el7) {
                    return (el7) newSingleThreadExecutor;
                }
                if (newSingleThreadExecutor instanceof ScheduledExecutorService) {
                    el7Var = new hl7((ScheduledExecutorService) newSingleThreadExecutor);
                } else {
                    el7Var = new el7(newSingleThreadExecutor);
                }
                return el7Var;
            case 2:
                byte[] bArr = new byte[12];
                me3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new de3(new zf0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, xe9.h);
            case 4:
                String J = gic.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return twe.f(J);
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
                    bqa.k(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
