package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import org.telegram.tgnet.TLRPC;
public final class ji6 implements qt6, f05, c47, u57, nv2 {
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

    public static void i(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void l(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((it6) obj).a;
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
        ap8 ap8Var = (ap8) obj;
        switch (this.a) {
            case 24:
                ap8Var.C0();
                return;
            case 25:
                ap8Var.d0();
                return;
            case 26:
            default:
                ap8Var.C();
                return;
            case 27:
                ap8Var.E0();
                return;
        }
    }

    @Override
    public final void c(b37 b37Var, int i) {
        switch (this.a) {
            case 19:
                b37Var.getClass();
                return;
            case 20:
                b37Var.b(i);
                return;
            default:
                b37Var.getClass();
                return;
        }
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        switch (this.a) {
            case 22:
                d47Var.getClass();
                throw new ClassCastException();
            case 23:
                d47Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                d47Var.getClass();
                throw new ClassCastException();
            case 26:
                return d47Var.m(c37Var);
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

    public ji6(byte b) {
        this.a = b;
    }
}
