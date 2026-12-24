package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
public final class mf3 implements hl6, mv2, we, k9c, l9c {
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(tf4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(tf4.class).getConstructor(null);
        }
    }

    @Override
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof sr2) {
            Drawable drawable = ((sr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (background instanceof sr2) {
            Drawable drawable = ((sr2) background).a;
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
    public final Object w(rq2 rq2Var) {
        Set H = rq2Var.H(uc0.class);
        qb5 qb5Var = qb5.b;
        if (qb5Var == null) {
            synchronized (qb5.class) {
                qb5Var = qb5.b;
                if (qb5Var == null) {
                    qb5Var = new qb5((byte) 0);
                    qb5.b = qb5Var;
                }
            }
        }
        return new lj3(H, qb5Var);
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 22:
                pq7.g1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                pq7.g1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public mf3(byte b) {
        this.a = b;
    }
}
