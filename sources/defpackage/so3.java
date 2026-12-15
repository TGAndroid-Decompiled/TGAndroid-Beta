package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class so3 implements qmc {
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
                py6 py6Var = (py6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    bg4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    py6Var.k();
                    if (py6.j((TL_aicompose.inputAiComposeStyle) py6Var.r1.f(j), inputaicomposestyle)) {
                        py6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                s4b s4bVar = (s4b) obj4;
                de deVar = (de) obj5;
                t25 t25Var = (t25) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    deVar.dismiss();
                    new m41(t25Var.c, s4bVar.H0).g0(tL_error3, false);
                    return;
                }
                vy5 vy5Var = new vy5(s4bVar, new boolean[1], deVar, t25Var, this.b, stargiftdepositpayload);
                ara araVar = new ara(r1, vy5Var, (byte) 9);
                bm.g3(araVar, 5000L);
                Runnable[] runnableArr = {c.D(s4bVar.a).j(stargiftdepositpayload, new bh7(araVar, vy5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                tg7 tg7Var = (tg7) obj4;
                tbd tbdVar = (tbd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(tg7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        tbdVar.b(0, nbd.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    tbdVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public so3(py6 py6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = py6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public so3(s4b s4bVar, de deVar, t25 t25Var, long j) {
        this.c = s4bVar;
        this.d = deVar;
        this.e = t25Var;
        this.b = j;
    }

    public so3(boolean[] zArr, tg7 tg7Var, tbd tbdVar, long j) {
        this.d = zArr;
        this.c = tg7Var;
        this.e = tbdVar;
        this.b = j;
    }
}
