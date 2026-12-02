package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
public final class cc3 implements zb6, js2, md, sub, tub, pt3, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public static void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override
    public final Object X(rn2 rn2Var) {
        Set H = rn2Var.H(xa0.class);
        g35 g35Var = g35.b;
        if (g35Var == null) {
            synchronized (g35.class) {
                g35Var = g35.b;
                if (g35Var == null) {
                    g35Var = new g35((byte) 0);
                    g35.b = g35Var;
                }
            }
        }
        return new mf3(H, g35Var);
    }

    @Override
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof po2) {
            Drawable drawable = ((po2) background).a;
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
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(fa4.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(fa4.class).getConstructor(null);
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
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof po2) {
            Drawable drawable = ((po2) background).a;
            if (drawable instanceof ColorDrawable) {
                return ((ColorDrawable) drawable).getColor();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        switch (this.a) {
            case 0:
                ckVar.getClass();
                return;
            case 1:
                ckVar.getClass();
                return;
            case 2:
                ckVar.getClass();
                return;
            case 3:
                ckVar.getClass();
                return;
            case 4:
                ckVar.getClass();
                return;
            case 5:
                ckVar.getClass();
                return;
            case 6:
                ckVar.getClass();
                return;
            case 7:
                ckVar.getClass();
                return;
            case 8:
                ckVar.getClass();
                return;
            case 9:
                ckVar.getClass();
                return;
            case 10:
                ckVar.getClass();
                return;
            default:
                ckVar.getClass();
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 17:
                zg7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                zg7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public cc3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
