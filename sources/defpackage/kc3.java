package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class kc3 implements td6, ss2, ud, exb, fxb, xt3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(la4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(la4.class).getConstructor(null);
        }
    }

    @Override
    public final void c(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof zo2) {
            Drawable drawable = ((zo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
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
    public final Object d0(ao2 ao2Var) {
        Set G = ao2Var.G(ib0.class);
        a55 a55Var = a55.b;
        if (a55Var == null) {
            synchronized (a55.class) {
                a55Var = a55.b;
                if (a55Var == null) {
                    a55Var = new a55((byte) 0);
                    a55.b = a55Var;
                }
            }
        }
        return new vf3(G, a55Var);
    }

    @Override
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof zo2) {
            Drawable drawable = ((zo2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        ok okVar = (ok) obj;
        switch (this.a) {
            case 0:
                okVar.getClass();
                return;
            case 1:
                okVar.getClass();
                return;
            case 2:
                okVar.getClass();
                return;
            case 3:
                okVar.getClass();
                return;
            case 4:
                okVar.getClass();
                return;
            case 5:
                okVar.getClass();
                return;
            case 6:
                okVar.getClass();
                return;
            case 7:
                okVar.getClass();
                return;
            case 8:
                okVar.getClass();
                return;
            case 9:
                okVar.getClass();
                return;
            case 10:
                okVar.getClass();
                return;
            default:
                okVar.getClass();
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 17:
                li7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                li7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public kc3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
