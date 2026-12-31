package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class ta3 implements mb6, ar2, te, zve, yve {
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(w94.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(w94.class).getConstructor(null);
        }
    }

    @Override
    public final void b(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            Drawable drawable = ((in2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            Drawable drawable = ((in2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        switch (this.a) {
            case 0:
                dlVar.getClass();
                return;
            case 1:
                dlVar.getClass();
                return;
            case 2:
                dlVar.getClass();
                return;
            case 3:
                dlVar.getClass();
                return;
            case 4:
                dlVar.getClass();
                return;
            case 5:
                dlVar.getClass();
                return;
            case 6:
                dlVar.getClass();
                return;
            case 7:
                dlVar.getClass();
                return;
            case 8:
                dlVar.getClass();
                return;
            case 9:
                dlVar.getClass();
                return;
            case 10:
                dlVar.getClass();
                return;
            case 11:
                dlVar.getClass();
                return;
            case 12:
                dlVar.getClass();
                return;
            case 13:
                dlVar.getClass();
                return;
            case 14:
                dlVar.getClass();
                return;
            default:
                dlVar.getClass();
                return;
        }
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        Set M = hm2Var.M(xb0.class);
        p45 p45Var = p45.b;
        if (p45Var == null) {
            synchronized (p45.class) {
                p45Var = p45.b;
                if (p45Var == null) {
                    p45Var = new p45((byte) 0);
                    p45.b = p45Var;
                }
            }
        }
        return new re3(M, p45Var);
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 22:
                gg7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                gg7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public ta3(byte b) {
        this.a = b;
    }
}
