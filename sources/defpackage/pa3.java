package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class pa3 implements ha6, dr2, fd, ssb, tsb, bs3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof jn2) {
            Drawable drawable = ((jn2) background).a;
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(p84.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(p84.class).getConstructor(null);
        }
    }

    @Override
    public final Object b0(km2 km2Var) {
        Set G = km2Var.G(aa0.class);
        o15 o15Var = o15.b;
        if (o15Var == null) {
            synchronized (o15.class) {
                o15Var = o15.b;
                if (o15Var == null) {
                    o15Var = new o15((byte) 0);
                    o15.b = o15Var;
                }
            }
        }
        return new yd3(G, o15Var);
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
        if (background instanceof jn2) {
            Drawable drawable = ((jn2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        vj vjVar = (vj) obj;
        switch (this.a) {
            case 0:
                vjVar.getClass();
                return;
            case 1:
                vjVar.getClass();
                return;
            case 2:
                vjVar.getClass();
                return;
            case 3:
                vjVar.getClass();
                return;
            case 4:
                vjVar.getClass();
                return;
            case 5:
                vjVar.getClass();
                return;
            case 6:
                vjVar.getClass();
                return;
            case 7:
                vjVar.getClass();
                return;
            case 8:
                vjVar.getClass();
                return;
            case 9:
                vjVar.getClass();
                return;
            case 10:
                vjVar.getClass();
                return;
            default:
                vjVar.getClass();
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 17:
                ef7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                ef7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public pa3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
