package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class kf3 implements fl6, kv2, we, c8c, d8c {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof qr2) {
            Drawable drawable = ((qr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    public final Constructor b() {
        switch (this.a) {
            case 17:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(rf4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(rf4.class).getConstructor(null);
        }
    }

    @Override
    public final int d(View view) {
        Drawable background = view.getBackground();
        if (background instanceof qr2) {
            Drawable drawable = ((qr2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        switch (this.a) {
            case 0:
                qlVar.getClass();
                return;
            case 1:
                qlVar.getClass();
                return;
            case 2:
                qlVar.getClass();
                return;
            case 3:
                qlVar.getClass();
                return;
            case 4:
                qlVar.getClass();
                return;
            case 5:
                qlVar.getClass();
                return;
            case 6:
                qlVar.getClass();
                return;
            case 7:
                qlVar.getClass();
                return;
            case 8:
                qlVar.getClass();
                return;
            case 9:
                qlVar.getClass();
                return;
            case 10:
                qlVar.getClass();
                return;
            case 11:
                qlVar.getClass();
                return;
            case 12:
                qlVar.getClass();
                return;
            case 13:
                qlVar.getClass();
                return;
            case 14:
                qlVar.getClass();
                return;
            default:
                qlVar.getClass();
                return;
        }
    }

    @Override
    public final Object w(pq2 pq2Var) {
        Set H = pq2Var.H(uc0.class);
        ob5 ob5Var = ob5.b;
        if (ob5Var == null) {
            synchronized (ob5.class) {
                ob5Var = ob5.b;
                if (ob5Var == null) {
                    ob5Var = new ob5((byte) 0);
                    ob5.b = ob5Var;
                }
            }
        }
        return new jj3(H, ob5Var);
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 22:
                cq7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                cq7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public kf3(byte b) {
        this.a = b;
    }
}
