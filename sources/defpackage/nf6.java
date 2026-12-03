package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class nf6 implements tq6, vx4, t17, l37, kv2, j37 {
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
        String str = ((lq6) obj).a;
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
        tl8 tl8Var = (tl8) obj;
        switch (this.a) {
            case 19:
                tl8Var.C0();
                return;
            case 20:
                tl8Var.d0();
                return;
            case 21:
            default:
                tl8Var.I();
                return;
            case 22:
                tl8Var.E0();
                return;
            case 23:
                tl8Var.C();
                return;
        }
    }

    @Override
    public final void b(s07 s07Var, int i) {
        switch (this.a) {
            case 14:
                s07Var.getClass();
                return;
            case 15:
                s07Var.b(i);
                return;
            default:
                s07Var.getClass();
                return;
        }
    }

    @Override
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        switch (this.a) {
            case 27:
                tl8Var.w0(list);
                return;
            default:
                tl8Var.w0(list);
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
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        switch (this.a) {
            case 17:
                u17Var.getClass();
                throw new ClassCastException();
            case 18:
                u17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                u17Var.getClass();
                throw new ClassCastException();
            case 21:
                return u17Var.m(t07Var);
            case 24:
                u17Var.getClass();
                throw new ClassCastException();
            case 25:
                jqf jqfVar = u17Var.e;
                u17Var.q(t07Var);
                jqfVar.getClass();
                return due.c(new sfa(-6));
        }
    }

    public nf6(byte b) {
        this.a = b;
    }
}
