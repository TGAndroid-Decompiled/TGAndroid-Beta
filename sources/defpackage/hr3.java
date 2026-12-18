package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class hr3 implements rvc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hr3(kr3 kr3Var, boolean[] zArr, long j, ir3 ir3Var) {
        this.c = kr3Var;
        this.d = zArr;
        this.b = j;
        this.e = ir3Var;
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
                ir3 ir3Var = (ir3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((kr3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        cm.g3(new gj3(ir3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        ir3Var.d(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                l47 l47Var = (l47) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    pj4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    l47Var.k();
                    if (l47.j((TL_aicompose.inputAiComposeStyle) l47Var.u1.f(j), inputaicomposestyle)) {
                        l47Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                pcb pcbVar = (pcb) obj4;
                ee eeVar = (ee) obj5;
                y65 y65Var = (y65) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    eeVar.dismiss();
                    new d51(y65Var.c, pcbVar.K0).g0(tL_error3, false);
                    return;
                }
                b46 b46Var = new b46(pcbVar, new boolean[1], eeVar, y65Var, this.b, stargiftdepositpayload);
                gka gkaVar = new gka(r1, b46Var, (byte) 24);
                cm.g3(gkaVar, 5000L);
                Runnable[] runnableArr = {c.D(pcbVar.a).j(stargiftdepositpayload, new tm7(gkaVar, b46Var, (byte) 11))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                lm7 lm7Var = (lm7) obj4;
                hmd hmdVar = (hmd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cm.r(lm7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        hmdVar.b(0, amd.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    hmdVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public hr3(l47 l47Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = l47Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public hr3(pcb pcbVar, ee eeVar, y65 y65Var, long j) {
        this.c = pcbVar;
        this.d = eeVar;
        this.e = y65Var;
        this.b = j;
    }

    public hr3(boolean[] zArr, lm7 lm7Var, hmd hmdVar, long j) {
        this.d = zArr;
        this.c = lm7Var;
        this.e = hmdVar;
        this.b = j;
    }
}
