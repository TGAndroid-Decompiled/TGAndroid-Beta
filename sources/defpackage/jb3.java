package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class jb3 implements fb6, wr2, ed, ztb, aub, vs3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final Object X(dn2 dn2Var) {
        Set H = dn2Var.H(ka0.class);
        l25 l25Var = l25.b;
        if (l25Var == null) {
            synchronized (l25.class) {
                l25Var = l25.b;
                if (l25Var == null) {
                    l25Var = new l25((byte) 0);
                    l25.b = l25Var;
                }
            }
        }
        return new te3(H, l25Var);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof co2) {
            Drawable drawable = ((co2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    public final Constructor b() {
        switch (this.a) {
            case 12:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(k94.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(k94.class).getConstructor(null);
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        switch (this.a) {
            case 27:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 28:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            default:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
        }
    }

    @Override
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof co2) {
            Drawable drawable = ((co2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 0:
                ujVar.getClass();
                return;
            case 1:
                ujVar.getClass();
                return;
            case 2:
                ujVar.getClass();
                return;
            case 3:
                ujVar.getClass();
                return;
            case 4:
                ujVar.getClass();
                return;
            case 5:
                ujVar.getClass();
                return;
            case 6:
                ujVar.getClass();
                return;
            case 7:
                ujVar.getClass();
                return;
            case 8:
                ujVar.getClass();
                return;
            case 9:
                ujVar.getClass();
                return;
            case 10:
                ujVar.getClass();
                return;
            default:
                ujVar.getClass();
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 17:
                fg7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                fg7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public jb3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
