package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.text.TextPaint;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public abstract class ayb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static xne a(aoe aoeVar, sm2 sm2Var, x63 x63Var) {
        x63Var.getClass();
        Class a = sm2Var.a();
        a.getClass();
        return aoeVar.o(a, x63Var);
    }

    public static byte[] b(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeCallback) {
            return ((TL_keyboard.TL_inlineButtonTypeCallback) type).data;
        }
        return null;
    }

    public static String c(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            return ((TL_keyboard.TL_inlineButtonTypeUrl) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrlAuth) {
            return ((TL_keyboard.TL_inlineButtonTypeUrlAuth) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeWebView) {
            return ((TL_keyboard.TL_inlineButtonTypeWebView) type).url;
        }
        if (type instanceof TL_keyboard.TL_buttonTypeSimpleWebView) {
            return ((TL_keyboard.TL_buttonTypeSimpleWebView) type).url;
        }
        return null;
    }

    public static j93 d(uyb uybVar, byte[] bArr, int i) {
        r06 p = t06.p();
        uybVar.u(bArr, 0, i, tyb.c, new ryb(p, (byte) 0));
        return new j93(p.g());
    }

    public static void e(z5e z5eVar, te8 te8Var, int i) {
        z5eVar.b(te8Var, i, 0);
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static z71 g(int i, krd krdVar, Context context, boolean z) {
        z71 z71Var = new z71(krdVar, context, z);
        z71Var.setRoundRadius(i);
        return z71Var;
    }

    public static TextPaint h(TextPaint textPaint, int i) {
        textPaint.setTypeface(an.o());
        return new TextPaint(i);
    }

    public static String i(int i, String str) {
        return str + i;
    }

    public static String j(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, wn8 wn8Var) {
        sb.append(str);
        return wn8Var.f(sb.toString());
    }

    public static StringBuilder l(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException n(Parcel parcel) {
        zsf.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap o(Class cls, hif hifVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, hifVar);
        return hashMap;
    }

    public static HashMap p(Class cls, djf djfVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, djfVar);
        return hashMap;
    }

    public static hif q(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new hif(i);
    }

    public static djf r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new djf(i);
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(bx4 bx4Var, z5e z5eVar) {
        z5eVar.g(new cx4(bx4Var));
    }

    public static void u(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
        } else if (autoCloseable instanceof ExecutorService) {
            a3.k((ExecutorService) autoCloseable);
        } else if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
        } else if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
        } else if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
        } else if (autoCloseable instanceof DrmManagerClient) {
            ((DrmManagerClient) autoCloseable).release();
        } else if (autoCloseable instanceof ContentProviderClient) {
            ((ContentProviderClient) autoCloseable).release();
        } else {
            lf8.d();
        }
    }

    public static void v(String str, int i, x51 x51Var, krd krdVar) {
        x51Var.t(qo6.M0(i, str), krdVar).j();
    }

    public static void w(HashMap hashMap) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
    }

    public static float x(float f, float f2, float f3, float f4) {
        return f4 - ((f / f2) * f3);
    }

    public static float y(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f + f2));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f - f2));
    }
}
