package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class ma3 implements e96, cr2, ed, krb, lrb, yr3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final byte a;

    public static void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 10:
                if (!Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return null;
                }
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(n84.class).getConstructor(Integer.TYPE);
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(n84.class).getConstructor(null);
        }
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        Set G = jm2Var.G(aa0.class);
        t05 t05Var = t05.b;
        if (t05Var == null) {
            synchronized (t05.class) {
                t05Var = t05.b;
                if (t05Var == null) {
                    t05Var = new t05((byte) 0);
                    t05.b = t05Var;
                }
            }
        }
        return new vd3(G, t05Var);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        Integer lambda$interToneGap$4;
        switch (this.a) {
            case 25:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 26:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            case 27:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
            default:
                lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
                return lambda$interToneGap$4;
        }
    }

    @Override
    public final void d(int i, View view) {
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
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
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
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 0:
                ujVar.getClass();
                return;
            case 1:
                ujVar.getClass();
                return;
            case 2:
                ujVar.getClass();
                return;
            case 3:
                ujVar.getClass();
                return;
            case 4:
                ujVar.getClass();
                return;
            case 5:
                ujVar.getClass();
                return;
            case 6:
                ujVar.getClass();
                return;
            case 7:
                ujVar.getClass();
                return;
            case 8:
                ujVar.getClass();
                return;
            default:
                ujVar.getClass();
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 15:
                ce7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                return;
            default:
                ce7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                return;
        }
    }

    public ma3(byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
