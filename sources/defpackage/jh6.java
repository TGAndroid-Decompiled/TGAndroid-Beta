package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jh6 implements rs6, py4, p37, h57, uv2, f57 {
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

    public static void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void j(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((js6) obj).a;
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
        po8 po8Var = (po8) obj;
        switch (this.a) {
            case 19:
                po8Var.C0();
                return;
            case 20:
                po8Var.d0();
                return;
            case 21:
            default:
                po8Var.I();
                return;
            case 22:
                po8Var.E0();
                return;
            case 23:
                po8Var.C();
                return;
        }
    }

    @Override
    public final void b(po8 po8Var, p27 p27Var, List list) {
        switch (this.a) {
            case 27:
                po8Var.w0(list);
                return;
            default:
                po8Var.w0(list);
                return;
        }
    }

    @Override
    public final void e(o27 o27Var, int i) {
        switch (this.a) {
            case 14:
                o27Var.getClass();
                return;
            case 15:
                o27Var.b(i);
                return;
            default:
                o27Var.getClass();
                return;
        }
    }

    @Override
    public final Object h(Object obj) {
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
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        switch (this.a) {
            case 17:
                q37Var.getClass();
                throw new ClassCastException();
            case 18:
                q37Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                q37Var.getClass();
                throw new ClassCastException();
            case 21:
                return q37Var.m(p27Var);
            case 24:
                q37Var.getClass();
                throw new ClassCastException();
            case 25:
                xsf xsfVar = q37Var.e;
                q37Var.q(p27Var);
                xsfVar.getClass();
                return rwe.c(new gia(-6));
        }
    }

    public jh6(byte b) {
        this.a = b;
    }
}
