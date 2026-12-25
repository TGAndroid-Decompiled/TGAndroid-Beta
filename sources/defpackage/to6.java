package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import org.telegram.tgnet.TLRPC;
public final class to6 implements h07, j45, sa7, kc7, ly2 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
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

    public static void k(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((zz6) obj).a;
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
        pw8 pw8Var = (pw8) obj;
        switch (this.a) {
            case 24:
                pw8Var.C0();
                return;
            case 25:
                pw8Var.d0();
                return;
            case 26:
            default:
                pw8Var.C();
                return;
            case 27:
                pw8Var.E0();
                return;
        }
    }

    @Override
    public final void e(r97 r97Var, int i) {
        switch (this.a) {
            case 19:
                r97Var.getClass();
                return;
            case 20:
                r97Var.b(i);
                return;
            default:
                r97Var.getClass();
                return;
        }
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        switch (this.a) {
            case 22:
                ta7Var.getClass();
                throw new ClassCastException();
            case 23:
                ta7Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                ta7Var.getClass();
                throw new ClassCastException();
            case 26:
                return ta7Var.m(s97Var);
        }
    }

    @Override
    public final Object l(Object obj) {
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

    public to6(byte b) {
        this.a = b;
    }
}
