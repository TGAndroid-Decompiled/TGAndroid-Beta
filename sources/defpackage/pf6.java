package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class pf6 implements vq6, xx4, v17, n37, lv2, l37 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void h(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void i(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((nq6) obj).a;
        if (!str.startsWith("OMX.google") && !str.startsWith("c2.android")) {
            if (Build.VERSION.SDK_INT < 26 && str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        switch (this.a) {
            case 19:
                ul8Var.C0();
                return;
            case 20:
                ul8Var.d0();
                return;
            case 21:
            default:
                ul8Var.I();
                return;
            case 22:
                ul8Var.E0();
                return;
            case 23:
                ul8Var.C();
                return;
        }
    }

    @Override
    public final void b(t07 t07Var, int i) {
        switch (this.a) {
            case 14:
                t07Var.getClass();
                return;
            case 15:
                t07Var.b(i);
                return;
            default:
                t07Var.getClass();
                return;
        }
    }

    @Override
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        switch (this.a) {
            case 27:
                ul8Var.w0(list);
                return;
            default:
                ul8Var.w0(list);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 8:
                return new TLRPC.TL_messageEntityBold();
            case 9:
                return new TLRPC.TL_messageEntityItalic();
            case 10:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        switch (this.a) {
            case 17:
                w17Var.getClass();
                throw new ClassCastException();
            case 18:
                w17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                w17Var.getClass();
                throw new ClassCastException();
            case 21:
                return w17Var.m(u07Var);
            case 24:
                w17Var.getClass();
                throw new ClassCastException();
            case 25:
                jqf jqfVar = w17Var.e;
                w17Var.q(u07Var);
                jqfVar.getClass();
                return due.c(new tfa(-6));
        }
    }

    public pf6(byte b) {
        this.a = b;
    }
}
