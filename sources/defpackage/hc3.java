package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class hc3 implements pc6, os2, td, nwb, owb, vt3, NativeLifecycleLock.NativePointerCallable {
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(ia4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(ia4.class).getConstructor(null);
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
    public final Object d0(vn2 vn2Var) {
        Set G = vn2Var.G(db0.class);
        v35 v35Var = v35.c;
        if (v35Var == null) {
            synchronized (v35.class) {
                v35Var = v35.c;
                if (v35Var == null) {
                    v35Var = new v35((byte) 0);
                    v35.c = v35Var;
                }
            }
        }
        return new sf3(G, v35Var);
    }

    @Override
    public final void e(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof uo2) {
            Drawable drawable = ((uo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int h(View view) {
        Drawable background = view.getBackground();
        if (background instanceof uo2) {
            Drawable drawable = ((uo2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        switch (this.a) {
            case 0:
                jkVar.getClass();
                return;
            case 1:
                jkVar.getClass();
                return;
            case 2:
                jkVar.getClass();
                return;
            case 3:
                jkVar.getClass();
                return;
            case 4:
                jkVar.getClass();
                return;
            case 5:
                jkVar.getClass();
                return;
            case 6:
                jkVar.getClass();
                return;
            case 7:
                jkVar.getClass();
                return;
            case 8:
                jkVar.getClass();
                return;
            case 9:
                jkVar.getClass();
                return;
            case 10:
                jkVar.getClass();
                return;
            default:
                jkVar.getClass();
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 17:
                qh7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                qh7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public hc3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
