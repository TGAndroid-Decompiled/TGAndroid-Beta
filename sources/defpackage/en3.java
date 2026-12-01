package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class en3 implements ohc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public en3(hn3 hn3Var, boolean[] zArr, long j, fn3 fn3Var) {
        this.c = hn3Var;
        this.d = zArr;
        this.b = j;
        this.e = fn3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str;
        byte b = this.a;
        int i = 1;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                fn3 fn3Var = (fn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((hn3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        gl.e3(new bi3(fn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        fn3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                nv6 nv6Var = (nv6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    zd4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    nv6Var.k();
                    if (nv6.j((TL_aicompose.inputAiComposeStyle) nv6Var.r1.f(j), inputaicomposestyle)) {
                        nv6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                xza xzaVar = (xza) obj4;
                hd hdVar = (hd) obj5;
                pz4 pz4Var = (pz4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    hdVar.dismiss();
                    new p31(pz4Var.c, xzaVar.H0).g0(tL_error3, false);
                    return;
                }
                lv5 lv5Var = new lv5(xzaVar, new boolean[1], hdVar, pz4Var, this.b, stargiftdepositpayload);
                vba vbaVar = new vba(r1, lv5Var, (byte) 17);
                gl.e3(vbaVar, 5000L);
                Runnable[] runnableArr = {c.D(xzaVar.a).j(stargiftdepositpayload, new td7(vbaVar, lv5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                od7 od7Var = (od7) obj4;
                k6d k6dVar = (k6d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(od7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        k6dVar.b(0, e6d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        return;
                    }
                    if (tL_error4 != null) {
                        str = tL_error4.text;
                    } else {
                        str = "";
                    }
                    if (!"WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                        if (str != null && str.startsWith("FLOOD_WAIT")) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                    }
                    k6dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public en3(nv6 nv6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = nv6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public en3(xza xzaVar, hd hdVar, pz4 pz4Var, long j) {
        this.c = xzaVar;
        this.d = hdVar;
        this.e = pz4Var;
        this.b = j;
    }

    public en3(boolean[] zArr, od7 od7Var, k6d k6dVar, long j) {
        this.d = zArr;
        this.c = od7Var;
        this.e = k6dVar;
        this.b = j;
    }
}
