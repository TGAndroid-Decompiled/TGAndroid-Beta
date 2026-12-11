package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ih6 implements qs6, ny4, d37, v47, sv2, t47 {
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

    public static void i(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((is6) obj).a;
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
        fo8 fo8Var = (fo8) obj;
        switch (this.a) {
            case 19:
                fo8Var.C0();
                return;
            case 20:
                fo8Var.d0();
                return;
            case 21:
            default:
                fo8Var.I();
                return;
            case 22:
                fo8Var.E0();
                return;
            case 23:
                fo8Var.C();
                return;
        }
    }

    @Override
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        switch (this.a) {
            case 27:
                fo8Var.w0(list);
                return;
            default:
                fo8Var.w0(list);
                return;
        }
    }

    @Override
    public final void e(c27 c27Var, int i) {
        switch (this.a) {
            case 14:
                c27Var.getClass();
                return;
            case 15:
                c27Var.b(i);
                return;
            default:
                c27Var.getClass();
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
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        switch (this.a) {
            case 17:
                e37Var.getClass();
                throw new ClassCastException();
            case 18:
                e37Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                e37Var.getClass();
                throw new ClassCastException();
            case 21:
                return e37Var.m(d27Var);
            case 24:
                e37Var.getClass();
                throw new ClassCastException();
            case 25:
                psf psfVar = e37Var.e;
                e37Var.q(d27Var);
                psfVar.getClass();
                return jwe.c(new yha(-6));
        }
    }

    public ih6(byte b) {
        this.a = b;
    }
}
