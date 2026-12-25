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
public abstract class bxb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static g3d a(j3d j3dVar, ym2 ym2Var, d73 d73Var) {
        d73Var.getClass();
        Class a = ym2Var.a();
        a.getClass();
        return j3dVar.h(a, d73Var);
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

    public static q93 d(uxb uxbVar, byte[] bArr, int i) {
        v06 p = x06.p();
        uxbVar.s(bArr, 0, i, txb.c, new cka(p, (byte) 28));
        return new q93(p.g());
    }

    public static void e(llc llcVar, yd8 yd8Var, int i) {
        llcVar.b(yd8Var, i, 0);
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static d81 g(int i, z6c z6cVar, Context context, boolean z) {
        d81 d81Var = new d81(z6cVar, context, z);
        d81Var.setRoundRadius(i);
        return d81Var;
    }

    public static TextPaint h(TextPaint textPaint, int i) {
        textPaint.setTypeface(cn.o());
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

    public static String k(StringBuilder sb, String str, an8 an8Var) {
        sb.append(str);
        return an8Var.f(sb.toString());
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
        j8e.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap o(Class cls, rxd rxdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, rxdVar);
        return hashMap;
    }

    public static HashMap p(Class cls, nyd nydVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, nydVar);
        return hashMap;
    }

    public static rxd q(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new rxd(i);
    }

    public static nyd r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new nyd(i);
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(fx4 fx4Var, llc llcVar) {
        llcVar.g(new gx4(fx4Var));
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
            qe8.d();
        }
    }

    public static void v(String str, int i, b61 b61Var, z6c z6cVar) {
        b61Var.t(uo6.M0(i, str), z6cVar).j();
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
