package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class tc3 implements gf6, ct2, vd, o1c, p1c, pu3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final Object K(ko2 ko2Var) {
        Set F = ko2Var.F(jb0.class);
        d65 d65Var = d65.b;
        if (d65Var == null) {
            synchronized (d65.class) {
                d65Var = d65.b;
                if (d65Var == null) {
                    d65Var = new d65((byte) 0);
                    d65.b = d65Var;
                }
            }
        }
        return new fg3(F, d65Var);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(za4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(za4.class).getConstructor(null);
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
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof jp2) {
            Drawable drawable = ((jp2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof jp2) {
            Drawable drawable = ((jp2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 0:
                pkVar.getClass();
                return;
            case 1:
                pkVar.getClass();
                return;
            case 2:
                pkVar.getClass();
                return;
            case 3:
                pkVar.getClass();
                return;
            case 4:
                pkVar.getClass();
                return;
            case 5:
                pkVar.getClass();
                return;
            case 6:
                pkVar.getClass();
                return;
            case 7:
                pkVar.getClass();
                return;
            case 8:
                pkVar.getClass();
                return;
            case 9:
                pkVar.getClass();
                return;
            case 10:
                pkVar.getClass();
                return;
            default:
                pkVar.getClass();
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 17:
                pk7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                pk7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public tc3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
