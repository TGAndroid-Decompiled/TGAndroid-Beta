package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class nn6 implements lz6, h35, v97, mb7, kx2 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static MediaMetricsManager g(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void k(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void o(String str) {
        throw new IOException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((dz6) obj).a;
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
        cw8 cw8Var = (cw8) obj;
        switch (this.a) {
            case 24:
                cw8Var.C0();
                return;
            case 25:
                cw8Var.d0();
                return;
            case 26:
            default:
                cw8Var.C();
                return;
            case 27:
                cw8Var.E0();
                return;
        }
    }

    @Override
    public final void f(u87 u87Var, int i) {
        switch (this.a) {
            case 19:
                u87Var.getClass();
                return;
            case 20:
                u87Var.b(i);
                return;
            default:
                u87Var.getClass();
                return;
        }
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        switch (this.a) {
            case 22:
                w97Var.getClass();
                throw new ClassCastException();
            case 23:
                w97Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                w97Var.getClass();
                throw new ClassCastException();
            case 26:
                return w97Var.m(v87Var);
        }
    }

    @Override
    public final Object m(Object obj) {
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

    public nn6(byte b) {
        this.a = b;
    }
}
