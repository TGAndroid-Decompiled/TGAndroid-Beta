package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class ef3 implements bl6, ev2, ve, nsd, osd {
    public final byte a;

    public static void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(mf4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(mf4.class).getConstructor(null);
        }
    }

    @Override
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof kr2) {
            Drawable drawable = ((kr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof kr2) {
            Drawable drawable = ((kr2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        switch (this.a) {
            case 0:
                olVar.getClass();
                return;
            case 1:
                olVar.getClass();
                return;
            case 2:
                olVar.getClass();
                return;
            case 3:
                olVar.getClass();
                return;
            case 4:
                olVar.getClass();
                return;
            case 5:
                olVar.getClass();
                return;
            case 6:
                olVar.getClass();
                return;
            case 7:
                olVar.getClass();
                return;
            case 8:
                olVar.getClass();
                return;
            case 9:
                olVar.getClass();
                return;
            case 10:
                olVar.getClass();
                return;
            case 11:
                olVar.getClass();
                return;
            case 12:
                olVar.getClass();
                return;
            case 13:
                olVar.getClass();
                return;
            case 14:
                olVar.getClass();
                return;
            default:
                olVar.getClass();
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 22:
                kq7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                kq7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    @Override
    public final Object x(jq2 jq2Var) {
        Set G = jq2Var.G(sc0.class);
        kb5 kb5Var = kb5.b;
        if (kb5Var == null) {
            synchronized (kb5.class) {
                kb5Var = kb5.b;
                if (kb5Var == null) {
                    kb5Var = new kb5((byte) 0);
                    kb5.b = kb5Var;
                }
            }
        }
        return new cj3(G, kb5Var);
    }

    public ef3(byte b) {
        this.a = b;
    }
}
