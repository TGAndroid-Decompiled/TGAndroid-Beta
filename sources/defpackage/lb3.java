package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class lb3 implements z96, zr2, fe, xrb, yrb, ws3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof go2) {
            Drawable drawable = ((go2) background).a;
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(h94.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(h94.class).getConstructor(null);
        }
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        Set G = hn2Var.G(ab0.class);
        p15 p15Var = p15.b;
        if (p15Var == null) {
            synchronized (p15.class) {
                p15Var = p15.b;
                if (p15Var == null) {
                    p15Var = new p15((byte) 0);
                    p15.b = p15Var;
                }
            }
        }
        return new ve3(G, p15Var);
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
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof go2) {
            Drawable drawable = ((go2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        vk vkVar = (vk) obj;
        switch (this.a) {
            case 0:
                vkVar.getClass();
                return;
            case 1:
                vkVar.getClass();
                return;
            case 2:
                vkVar.getClass();
                return;
            case 3:
                vkVar.getClass();
                return;
            case 4:
                vkVar.getClass();
                return;
            case 5:
                vkVar.getClass();
                return;
            case 6:
                vkVar.getClass();
                return;
            case 7:
                vkVar.getClass();
                return;
            case 8:
                vkVar.getClass();
                return;
            case 9:
                vkVar.getClass();
                return;
            case 10:
                vkVar.getClass();
                return;
            default:
                vkVar.getClass();
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 17:
                ye7.g1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                ye7.g1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public lb3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
