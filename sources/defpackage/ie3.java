package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class ie3 implements yj6, ju2, wd, j7c, k7c {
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(pe4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(pe4.class).getConstructor(null);
        }
    }

    @Override
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof pq2) {
            Drawable drawable = ((pq2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof pq2) {
            Drawable drawable = ((pq2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        switch (this.a) {
            case 0:
                qkVar.getClass();
                return;
            case 1:
                qkVar.getClass();
                return;
            case 2:
                qkVar.getClass();
                return;
            case 3:
                qkVar.getClass();
                return;
            case 4:
                qkVar.getClass();
                return;
            case 5:
                qkVar.getClass();
                return;
            case 6:
                qkVar.getClass();
                return;
            case 7:
                qkVar.getClass();
                return;
            case 8:
                qkVar.getClass();
                return;
            case 9:
                qkVar.getClass();
                return;
            case 10:
                qkVar.getClass();
                return;
            case 11:
                qkVar.getClass();
                return;
            case 12:
                qkVar.getClass();
                return;
            case 13:
                qkVar.getClass();
                return;
            case 14:
                qkVar.getClass();
                return;
            default:
                qkVar.getClass();
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 22:
                ep7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                ep7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    @Override
    public final Object x(pp2 pp2Var) {
        Set H = pp2Var.H(ub0.class);
        ha5 ha5Var = ha5.b;
        if (ha5Var == null) {
            synchronized (ha5.class) {
                ha5Var = ha5.b;
                if (ha5Var == null) {
                    ha5Var = new ha5((byte) 0);
                    ha5.b = ha5Var;
                }
            }
        }
        return new gi3(H, ha5Var);
    }

    public ie3(byte b) {
        this.a = b;
    }
}
