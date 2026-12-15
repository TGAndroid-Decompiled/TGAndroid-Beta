package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class gi6 implements nt6, dz4, c47, t57, ew2, r57 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info g(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static void h(int i, StringBuilder sb) {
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
        String str = ((ft6) obj).a;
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
        ip8 ip8Var = (ip8) obj;
        switch (this.a) {
            case 20:
                ip8Var.C0();
                return;
            case 21:
                ip8Var.d0();
                return;
            case 22:
            default:
                ip8Var.I();
                return;
            case 23:
                ip8Var.E0();
                return;
            case 24:
                ip8Var.C();
                return;
        }
    }

    @Override
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        switch (this.a) {
            case 28:
                ip8Var.w0(list);
                return;
            default:
                ip8Var.w0(list);
                return;
        }
    }

    @Override
    public final void d(z27 z27Var, int i) {
        switch (this.a) {
            case 15:
                z27Var.getClass();
                return;
            case 16:
                z27Var.b(i);
                return;
            default:
                z27Var.getClass();
                return;
        }
    }

    @Override
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        switch (this.a) {
            case 18:
                d47Var.getClass();
                throw new ClassCastException();
            case 19:
                d47Var.getClass();
                throw new ClassCastException();
            case 22:
                return d47Var.m(a37Var);
            case 25:
                d47Var.getClass();
                throw new ClassCastException();
            default:
                suf sufVar = d47Var.e;
                d47Var.q(a37Var);
                sufVar.getClass();
                return nye.c(new mja(-6));
        }
    }

    @Override
    public final Object n(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 9:
                return new TLRPC.TL_messageEntityBold();
            case 10:
                return new TLRPC.TL_messageEntityItalic();
            case 11:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    public gi6(byte b) {
        this.a = b;
    }
}
