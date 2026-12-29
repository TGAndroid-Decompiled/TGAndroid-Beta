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
public abstract class mob {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static hif a(lif lifVar, fk2 fk2Var, a43 a43Var) {
        a43Var.getClass();
        Class a = fk2Var.a();
        a.getClass();
        return lifVar.M0(a, a43Var);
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

    public static o63 e(fpb fpbVar, byte[] bArr, int i) {
        dv5 p = fv5.p();
        fpbVar.k0(bArr, 0, i, epb.c, new tlb(p, (byte) 1));
        return new o63(p.g());
    }

    public static void f(e0f e0fVar, r88 r88Var, int i) {
        e0fVar.b(r88Var, i, 0);
    }

    public static float g(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static w61 h(int i, ule uleVar, Context context, boolean z) {
        w61 w61Var = new w61(uleVar, context, z);
        w61Var.setRoundRadius(i);
        return w61Var;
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

    public static String l(StringBuilder sb, String str, kh8 kh8Var) {
        sb.append(str);
        return kh8Var.f(sb.toString());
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
        bng.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap p(Class cls, icg icgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, icgVar);
        return hashMap;
    }

    public static HashMap q(Class cls, edg edgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, edgVar);
        return hashMap;
    }

    public static icg r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new icg(i);
    }

    public static edg s(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new edg(i);
    }

    public static void t(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void u(dt4 dt4Var, e0f e0fVar) {
        e0fVar.g(new et4(dt4Var));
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
            s98.d();
        }
    }

    public static void w(String str, int i, v41 v41Var, ule uleVar) {
        v41Var.t(fj6.M0(i, str), uleVar).j();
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
