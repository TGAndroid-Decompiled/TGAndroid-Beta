package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class po6 implements o07, g45, za7, rc7, fy2 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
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

    public static void o(String str) {
        throw new IOException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((g07) obj).a;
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
        kx8 kx8Var = (kx8) obj;
        switch (this.a) {
            case 24:
                kx8Var.C0();
                return;
            case 25:
                kx8Var.d0();
                return;
            case 26:
            default:
                kx8Var.C();
                return;
            case 27:
                kx8Var.E0();
                return;
        }
    }

    @Override
    public final void d(y97 y97Var, int i) {
        switch (this.a) {
            case 19:
                y97Var.getClass();
                return;
            case 20:
                y97Var.b(i);
                return;
            default:
                y97Var.getClass();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 13:
                return new TLRPC.TL_messageEntityBold();
            case 14:
                return new TLRPC.TL_messageEntityItalic();
            case 15:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        switch (this.a) {
            case 22:
                ab7Var.getClass();
                throw new ClassCastException();
            case 23:
                ab7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ab7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ab7Var.m(z97Var);
        }
    }

    public po6(byte b) {
        this.a = b;
    }
}
