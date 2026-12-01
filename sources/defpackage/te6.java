package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class te6 implements aq6, bx4, a17, s27, ru2, q27 {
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
        String str = ((sp6) obj).a;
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
        el8 el8Var = (el8) obj;
        switch (this.a) {
            case 19:
                el8Var.C0();
                return;
            case 20:
                el8Var.d0();
                return;
            case 21:
            default:
                el8Var.I();
                return;
            case 22:
                el8Var.E0();
                return;
            case 23:
                el8Var.C();
                return;
        }
    }

    @Override
    public final void b(zz6 zz6Var, int i) {
        switch (this.a) {
            case 14:
                zz6Var.getClass();
                return;
            case 15:
                zz6Var.b(i);
                return;
            default:
                zz6Var.getClass();
                return;
        }
    }

    @Override
    public final void c(el8 el8Var, a07 a07Var, List list) {
        switch (this.a) {
            case 27:
                el8Var.w0(list);
                return;
            default:
                el8Var.w0(list);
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
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        switch (this.a) {
            case 17:
                b17Var.getClass();
                throw new ClassCastException();
            case 18:
                b17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                b17Var.getClass();
                throw new ClassCastException();
            case 21:
                return b17Var.m(a07Var);
            case 24:
                b17Var.getClass();
                throw new ClassCastException();
            case 25:
                kpf kpfVar = b17Var.e;
                b17Var.q(a07Var);
                kpfVar.getClass();
                return fte.c(new efa(-6));
        }
    }

    public te6(byte b) {
        this.a = b;
    }
}
