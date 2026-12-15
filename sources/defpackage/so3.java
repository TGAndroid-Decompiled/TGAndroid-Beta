package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class so3 implements jmc {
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
                        bm.g3(new uj3(to3Var, tL_composedMessageWithAI, (byte) 11), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        to3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                my6 my6Var = (my6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    zf4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    my6Var.k();
                    if (my6.j((TL_aicompose.inputAiComposeStyle) my6Var.r1.f(j), inputaicomposestyle)) {
                        my6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p4b p4bVar = (p4b) obj4;
                de deVar = (de) obj5;
                r25 r25Var = (r25) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    deVar.dismiss();
                    new m41(r25Var.c, p4bVar.H0).g0(tL_error3, false);
                    return;
                }
                ty5 ty5Var = new ty5(p4bVar, new boolean[1], deVar, r25Var, this.b, stargiftdepositpayload);
                hra hraVar = new hra(r1, ty5Var, (byte) 8);
                bm.g3(hraVar, 5000L);
                Runnable[] runnableArr = {c.D(p4bVar.a).j(stargiftdepositpayload, new yg7(hraVar, ty5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                qg7 qg7Var = (qg7) obj4;
                kbd kbdVar = (kbd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(qg7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        kbdVar.b(0, ebd.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    kbdVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public so3(my6 my6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = my6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public so3(p4b p4bVar, de deVar, r25 r25Var, long j) {
        this.c = p4bVar;
        this.d = deVar;
        this.e = r25Var;
        this.b = j;
    }

    public so3(boolean[] zArr, qg7 qg7Var, kbd kbdVar, long j) {
        this.d = zArr;
        this.c = qg7Var;
        this.e = kbdVar;
        this.b = j;
    }
}
