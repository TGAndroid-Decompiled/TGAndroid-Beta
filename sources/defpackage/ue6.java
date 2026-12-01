package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ue6 implements bq6, cx4, b17, t27, ru2, r27 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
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

    public static void j(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((tp6) obj).a;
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
        cl8 cl8Var = (cl8) obj;
        switch (this.a) {
            case 19:
                cl8Var.C0();
                return;
            case 20:
                cl8Var.d0();
                return;
            case 21:
            default:
                cl8Var.I();
                return;
            case 22:
                cl8Var.E0();
                return;
            case 23:
                cl8Var.C();
                return;
        }
    }

    @Override
    public final void b(cl8 cl8Var, b07 b07Var, List list) {
        switch (this.a) {
            case 27:
                cl8Var.w0(list);
                return;
            default:
                cl8Var.w0(list);
                return;
        }
    }

    @Override
    public final void e(a07 a07Var, int i) {
        switch (this.a) {
            case 14:
                a07Var.getClass();
                return;
            case 15:
                a07Var.b(i);
                return;
            default:
                a07Var.getClass();
                return;
        }
    }

    @Override
    public final Object i(Object obj) {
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
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        switch (this.a) {
            case 17:
                c17Var.getClass();
                throw new ClassCastException();
            case 18:
                c17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                c17Var.getClass();
                throw new ClassCastException();
            case 21:
                return c17Var.m(b07Var);
            case 24:
                c17Var.getClass();
                throw new ClassCastException();
            case 25:
                jpf jpfVar = c17Var.e;
                c17Var.q(b07Var);
                jpfVar.getClass();
                return ete.c(new dfa(-6));
        }
    }

    public ue6(byte b) {
        this.a = b;
    }
}
