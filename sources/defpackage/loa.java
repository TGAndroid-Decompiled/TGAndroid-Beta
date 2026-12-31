package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.graphics.Canvas;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public abstract class loa {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static kqf a(oqf oqfVar, ti2 ti2Var, m23 m23Var) {
        m23Var.getClass();
        Class a = ti2Var.a();
        a.getClass();
        return oqfVar.y(a, m23Var);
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

    public static z43 e(uhb uhbVar, byte[] bArr, int i) {
        tr5 p = vr5.p();
        uhbVar.O0(bArr, 0, i, thb.c, new i9b(p, (byte) 4));
        return new z43(p.g());
    }

    public static void f(m8f m8fVar, h48 h48Var, int i) {
        m8fVar.b(h48Var, i, 0);
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (f3 - (f / f2)) * f4;
    }

    public static int h(float f, float f2, int i) {
        return Math.max(i, Math.round(f / f2));
    }

    public static k61 i(int i, wue wueVar, Context context, boolean z) {
        k61 k61Var = new k61(wueVar, context, z);
        k61Var.setRoundRadius(i);
        return k61Var;
    }

    public static TextPaint j(TextPaint textPaint, int i) {
        textPaint.setTypeface(pm.o());
        return new TextPaint(i);
    }

    public static String k(int i, String str) {
        return str + i;
    }

    public static String l(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, oc8 oc8Var) {
        sb.append(str);
        return oc8Var.f(sb.toString());
    }

    public static StringBuilder n(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException p(Parcel parcel) {
        qug.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap q(Class cls, xjg xjgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, xjgVar);
        return hashMap;
    }

    public static void r(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(pq4 pq4Var, m8f m8fVar) {
        m8fVar.g(new qq4(pq4Var));
    }

    public static void u(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
        } else if (autoCloseable instanceof ExecutorService) {
            b3.k((ExecutorService) autoCloseable);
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
            h58.d();
        }
    }

    public static void v(String str, int i, j41 j41Var, wue wueVar) {
        j41Var.t(rf6.M0(i, str), wueVar).j();
    }

    public static float w(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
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
