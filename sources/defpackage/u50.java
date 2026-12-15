package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import j$.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class u50 implements tpb {
    public final byte a;

    public u50(byte b) {
        this.a = b;
    }

    @Override
    public final Object get() {
        boolean z;
        Object sn7Var;
        switch (this.a) {
            case 0:
                if (Build.VERSION.SDK_INT > 37 && Objects.equals(smc.J("persist.audio.compressed_offload_implicit_aac"), "false")) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof sn7) {
                    return (sn7) newSingleThreadExecutor;
                }
                if (newSingleThreadExecutor instanceof ScheduledExecutorService) {
                    sn7Var = new vn7((ScheduledExecutorService) newSingleThreadExecutor);
                } else {
                    sn7Var = new sn7(newSingleThreadExecutor);
                }
                return sn7Var;
            case 2:
                byte[] bArr = new byte[12];
                jf3.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new af3(new lg0(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, qi9.h);
            case 4:
                String J = smc.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return j1f.f(J);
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
                    mja.l(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
