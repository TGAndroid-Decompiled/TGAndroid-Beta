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
public abstract class cyb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static h2d a(k2d k2dVar, xl2 xl2Var, b63 b63Var) {
        b63Var.getClass();
        Class a = xl2Var.a();
        a.getClass();
        return k2dVar.n(a, b63Var);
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

    public static void d(rkc rkcVar, jd8 jd8Var, int i) {
        rkcVar.b(jd8Var, i, 0);
    }

    public static float e(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static f71 f(int i, f6c f6cVar, Context context, boolean z) {
        f71 f71Var = new f71(f6cVar, context, z);
        f71Var.setRoundRadius(i);
        return f71Var;
    }

    public static TextPaint g(TextPaint textPaint, int i) {
        textPaint.setTypeface(cm.o());
        return new TextPaint(i);
    }

    public static String h(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String i(StringBuilder sb, String str, om8 om8Var) {
        sb.append(str);
        return om8Var.f(sb.toString());
    }

    public static StringBuilder j(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException k(Parcel parcel) {
        d7e.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap l(Class cls, mwd mwdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, mwdVar);
        return hashMap;
    }

    public static HashMap m(Class cls, ixd ixdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, ixdVar);
        return hashMap;
    }

    public static HashMap n(Class cls, d6e d6eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, d6eVar);
        return hashMap;
    }

    public static HashMap o(Class cls, e9e e9eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, e9eVar);
        return hashMap;
    }

    public static mwd p(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new mwd(i);
    }

    public static ixd q(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new ixd(i);
    }

    public static e9e r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new e9e(i);
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(dw4 dw4Var, rkc rkcVar) {
        rkcVar.g(new ew4(dw4Var));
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
            ce8.d();
        }
    }

    public static void v(String str, int i, d51 d51Var, f6c f6cVar) {
        d51Var.t(on6.M0(i, str), f6cVar).j();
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
