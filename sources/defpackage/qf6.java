package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import java.io.IOException;
import org.telegram.tgnet.TLObject;
public final class qf6 implements ar6, qx4, m17, f37, zt2 {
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
        String str = ((sq6) obj).a;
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
        yl8 yl8Var = (yl8) obj;
        switch (this.a) {
            case 24:
                yl8Var.C0();
                return;
            case 25:
                yl8Var.d0();
                return;
            case 26:
            default:
                yl8Var.C();
                return;
            case 27:
                yl8Var.E0();
                return;
        }
    }

    @Override
    public final void c(k07 k07Var, int i) {
        switch (this.a) {
            case 19:
                k07Var.getClass();
                return;
            case 20:
                k07Var.b(i);
                return;
            default:
                k07Var.getClass();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 13:
                return new TLObject();
            case 14:
                return new TLObject();
            case 15:
                return new TLObject();
            default:
                return new TLObject();
        }
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        switch (this.a) {
            case 22:
                n17Var.getClass();
                throw new ClassCastException();
            case 23:
                n17Var.getClass();
                throw new ClassCastException();
            case 24:
            case 25:
            default:
                n17Var.getClass();
                throw new ClassCastException();
            case 26:
                return n17Var.m(l07Var);
        }
    }

    public qf6(byte b) {
        this.a = b;
    }
}
