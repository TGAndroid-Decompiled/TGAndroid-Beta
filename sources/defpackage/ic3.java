package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class ic3 implements af6, qs2, re, yme, xme {
    public final byte a;

    public static void d(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof wo2) {
            Drawable drawable = ((wo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int b(View view) {
        Drawable background = view.getBackground();
        if (background instanceof wo2) {
            Drawable drawable = ((wo2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    public final Constructor c() {
        switch (this.a) {
            case 17:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(xb4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(xb4.class).getConstructor(null);
        }
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        switch (this.a) {
            case 0:
                blVar.getClass();
                return;
            case 1:
                blVar.getClass();
                return;
            case 2:
                blVar.getClass();
                return;
            case 3:
                blVar.getClass();
                return;
            case 4:
                blVar.getClass();
                return;
            case 5:
                blVar.getClass();
                return;
            case 6:
                blVar.getClass();
                return;
            case 7:
                blVar.getClass();
                return;
            case 8:
                blVar.getClass();
                return;
            case 9:
                blVar.getClass();
                return;
            case 10:
                blVar.getClass();
                return;
            case 11:
                blVar.getClass();
                return;
            case 12:
                blVar.getClass();
                return;
            case 13:
                blVar.getClass();
                return;
            case 14:
                blVar.getClass();
                return;
            default:
                blVar.getClass();
                return;
        }
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        Set K = vn2Var.K(cc0.class);
        j75 j75Var = j75.c;
        if (j75Var == null) {
            synchronized (j75.class) {
                j75Var = j75.c;
                if (j75Var == null) {
                    j75Var = new j75((byte) 0);
                    j75.c = j75Var;
                }
            }
        }
        return new ig3(K, j75Var);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 22:
                mk7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                mk7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public ic3(byte b) {
        this.a = b;
    }
}
