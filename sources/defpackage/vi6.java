package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class vi6 implements ru6, kz4, h57, z67, cw2, x67 {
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

    public static void l(String str) {
        throw new IOException(str);
    }

    @Override
    public final int a(Object obj) {
        String str = ((ku6) obj).a;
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
        br8 br8Var = (br8) obj;
        switch (this.a) {
            case 20:
                br8Var.C0();
                return;
            case 21:
                br8Var.d0();
                return;
            case 22:
            default:
                br8Var.I();
                return;
            case 23:
                br8Var.E0();
                return;
            case 24:
                br8Var.C();
                return;
        }
    }

    @Override
    public final void b(br8 br8Var, g47 g47Var, List list) {
        switch (this.a) {
            case 28:
                br8Var.w0(list);
                return;
            default:
                br8Var.w0(list);
                return;
        }
    }

    @Override
    public final void d(f47 f47Var, int i) {
        switch (this.a) {
            case 15:
                f47Var.getClass();
                return;
            case 16:
                f47Var.b(i);
                return;
            default:
                f47Var.getClass();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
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

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        switch (this.a) {
            case 18:
                i57Var.getClass();
                throw new ClassCastException();
            case 19:
                i57Var.getClass();
                throw new ClassCastException();
            case 22:
                return i57Var.m(g47Var);
            case 25:
                i57Var.getClass();
                throw new ClassCastException();
            default:
                eyf eyfVar = i57Var.e;
                i57Var.q(g47Var);
                eyfVar.getClass();
                return v1f.c(new mla(-6));
        }
    }

    public vi6(byte b) {
        this.a = b;
    }
}
