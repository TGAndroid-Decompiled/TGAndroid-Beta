package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class so3 implements smc {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public so3(vo3 vo3Var, boolean[] zArr, long j, to3 to3Var) {
        this.c = vo3Var;
        this.d = zArr;
        this.b = j;
        this.e = to3Var;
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
                to3 to3Var = (to3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((vo3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        bm.g3(new vj3(to3Var, tL_composedMessageWithAI, (byte) 11), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        to3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                qy6 qy6Var = (qy6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    cg4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    qy6Var.k();
                    if (qy6.j((TL_aicompose.inputAiComposeStyle) qy6Var.r1.f(j), inputaicomposestyle)) {
                        qy6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                t4b t4bVar = (t4b) obj4;
                de deVar = (de) obj5;
                u25 u25Var = (u25) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    deVar.dismiss();
                    new m41(u25Var.c, t4bVar.H0).g0(tL_error3, false);
                    return;
                }
                wy5 wy5Var = new wy5(t4bVar, new boolean[1], deVar, u25Var, this.b, stargiftdepositpayload);
                bra braVar = new bra(r1, wy5Var, (byte) 9);
                bm.g3(braVar, 5000L);
                Runnable[] runnableArr = {c.D(t4bVar.a).j(stargiftdepositpayload, new ch7(braVar, wy5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                ug7 ug7Var = (ug7) obj4;
                vbd vbdVar = (vbd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(ug7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        vbdVar.b(0, pbd.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    vbdVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public so3(qy6 qy6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = qy6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public so3(t4b t4bVar, de deVar, u25 u25Var, long j) {
        this.c = t4bVar;
        this.d = deVar;
        this.e = u25Var;
        this.b = j;
    }

    public so3(boolean[] zArr, ug7 ug7Var, vbd vbdVar, long j) {
        this.d = zArr;
        this.c = ug7Var;
        this.e = vbdVar;
        this.b = j;
    }
}
