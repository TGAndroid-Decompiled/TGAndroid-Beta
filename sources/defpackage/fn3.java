package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class fn3 implements lhc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fn3(in3 in3Var, boolean[] zArr, long j, gn3 gn3Var) {
        this.c = in3Var;
        this.d = zArr;
        this.b = j;
        this.e = gn3Var;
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
                gn3 gn3Var = (gn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((in3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        gl.e3(new bi3(gn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        gn3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                ov6 ov6Var = (ov6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ae4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    ov6Var.k();
                    if (ov6.j((TL_aicompose.inputAiComposeStyle) ov6Var.r1.f(j), inputaicomposestyle)) {
                        ov6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                wza wzaVar = (wza) obj4;
                hd hdVar = (hd) obj5;
                qz4 qz4Var = (qz4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    hdVar.dismiss();
                    new p31(qz4Var.c, wzaVar.H0).g0(tL_error3, false);
                    return;
                }
                mv5 mv5Var = new mv5(wzaVar, new boolean[1], hdVar, qz4Var, this.b, stargiftdepositpayload);
                bca bcaVar = new bca(r1, mv5Var, (byte) 16);
                gl.e3(bcaVar, 5000L);
                Runnable[] runnableArr = {c.D(wzaVar.a).j(stargiftdepositpayload, new td7(bcaVar, mv5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                od7 od7Var = (od7) obj4;
                j6d j6dVar = (j6d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(od7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        j6dVar.b(0, d6d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    j6dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public fn3(ov6 ov6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = ov6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public fn3(wza wzaVar, hd hdVar, qz4 qz4Var, long j) {
        this.c = wzaVar;
        this.d = hdVar;
        this.e = qz4Var;
        this.b = j;
    }

    public fn3(boolean[] zArr, od7 od7Var, j6d j6dVar, long j) {
        this.d = zArr;
        this.c = od7Var;
        this.e = j6dVar;
        this.b = j;
    }
}
