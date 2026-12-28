package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class hc3 implements we6, ps2, re, ake, zje {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(wb4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(wb4.class).getConstructor(null);
        }
    }

    @Override
    public final void b(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof vo2) {
            Drawable drawable = ((vo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof vo2) {
            Drawable drawable = ((vo2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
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
    public final Object r0(un2 un2Var) {
        Set K = un2Var.K(cc0.class);
        i75 i75Var = i75.c;
        if (i75Var == null) {
            synchronized (i75.class) {
                i75Var = i75.c;
                if (i75Var == null) {
                    i75Var = new i75((byte) 0);
                    i75.c = i75Var;
                }
            }
        }
        return new hg3(K, i75Var);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 22:
                gj7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                gj7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public hc3(byte b) {
        this.a = b;
    }
}
