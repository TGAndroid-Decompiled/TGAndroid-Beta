package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class mo6 implements uo6, fw4, uz6, m17, tu2, k17 {
    public final byte a;

    public static MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static void f(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override
    public final int a(Object obj) {
        String str = ((lo6) obj).a;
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
        zi8 zi8Var = (zi8) obj;
        switch (this.a) {
            case 14:
                zi8Var.C0();
                return;
            case 15:
                zi8Var.d0();
                return;
            case 17:
                zi8Var.E0();
                return;
            case 18:
                zi8Var.C();
                return;
            case 21:
                zi8Var.I();
                return;
            case 25:
                zi8Var.a0();
                return;
            case 27:
                zi8Var.E();
                return;
            default:
                zi8Var.a();
                return;
        }
    }

    @Override
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        switch (this.a) {
            case 22:
                zi8Var.w0(list);
                return;
            default:
                zi8Var.w0(list);
                return;
        }
    }

    @Override
    public final void c(ty6 ty6Var, int i) {
        switch (this.a) {
            case 9:
                ty6Var.getClass();
                return;
            case 10:
                ty6Var.b(i);
                return;
            default:
                ty6Var.getClass();
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 3:
                return new TLRPC.TL_messageEntityBold();
            case 4:
                return new TLRPC.TL_messageEntityItalic();
            case 5:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        switch (this.a) {
            case 12:
                vz6Var.getClass();
                throw new ClassCastException();
            case 13:
                vz6Var.getClass();
                throw new ClassCastException();
            case 16:
                return vz6Var.m(uy6Var);
            case 19:
                vz6Var.getClass();
                throw new ClassCastException();
            case 20:
                bnf bnfVar = vz6Var.e;
                vz6Var.q(uy6Var);
                bnfVar.getClass();
                return pqe.c(new zca(-6));
            case 24:
                vz6Var.getClass();
                throw new ClassCastException();
            case 26:
                vz6Var.getClass();
                throw new ClassCastException();
            default:
                vz6Var.getClass();
                throw new ClassCastException();
        }
    }

    public mo6(byte b) {
        this.a = b;
    }
}
