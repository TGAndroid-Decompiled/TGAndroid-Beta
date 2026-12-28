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
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public abstract class emb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static kef a(oef oefVar, ek2 ek2Var, z33 z33Var) {
        z33Var.getClass();
        Class a = ek2Var.a();
        a.getClass();
        return oefVar.L0(a, z33Var);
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

    public static boolean d(TLEnum tLEnum, TLObject tLObject) {
        if ((tLObject instanceof TLEnumObject) && ((TLEnumObject) tLObject).value == tLEnum) {
            return true;
        }
        return false;
    }

    public static n63 e(xmb xmbVar, byte[] bArr, int i) {
        bv5 p = dv5.p();
        xmbVar.l0(bArr, 0, i, wmb.c, new saa(p, (byte) 28));
        return new n63(p.g());
    }

    public static void f(axe axeVar, z68 z68Var, int i) {
        axeVar.b(z68Var, i, 0);
    }

    public static float g(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static v61 h(int i, wie wieVar, Context context, boolean z) {
        v61 v61Var = new v61(wieVar, context, z);
        v61Var.setRoundRadius(i);
        return v61Var;
    }

    public static TextPaint i(TextPaint textPaint, int i) {
        textPaint.setTypeface(nm.o());
        return new TextPaint(i);
    }

    public static String j(int i, String str) {
        return str + i;
    }

    public static String k(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, sf8 sf8Var) {
        sb.append(str);
        return sf8Var.f(sb.toString());
    }

    public static StringBuilder m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException o(Parcel parcel) {
        hjg.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap p(Class cls, o8g o8gVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, o8gVar);
        return hashMap;
    }

    public static HashMap q(Class cls, k9g k9gVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, k9gVar);
        return hashMap;
    }

    public static o8g r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new o8g(i);
    }

    public static k9g s(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new k9g(i);
    }

    public static void t(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void u(ct4 ct4Var, axe axeVar) {
        axeVar.g(new dt4(ct4Var));
    }

    public static void v(AutoCloseable autoCloseable) {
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
            q78.d();
        }
    }

    public static void w(String str, int i, u41 u41Var, wie wieVar) {
        u41Var.t(ki6.M0(i, str), wieVar).j();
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
