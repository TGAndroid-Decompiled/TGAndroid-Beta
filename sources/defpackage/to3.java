package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class to3 implements vpc {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public to3(wo3 wo3Var, boolean[] zArr, long j, uo3 uo3Var) {
        this.c = wo3Var;
        this.d = zArr;
        this.b = j;
        this.e = uo3Var;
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
                uo3 uo3Var = (uo3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((wo3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        bm.h3(new uj3(uo3Var, tL_composedMessageWithAI, (byte) 11), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        uo3Var.d(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                uz6 uz6Var = (uz6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    zf4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    uz6Var.l();
                    if (uz6.k((TL_aicompose.inputAiComposeStyle) uz6Var.r1.f(j), inputaicomposestyle)) {
                        uz6Var.H1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                o6b o6bVar = (o6b) obj4;
                de deVar = (de) obj5;
                e35 e35Var = (e35) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    deVar.dismiss();
                    new j41(e35Var.c, o6bVar.H0).g0(tL_error3, false);
                    return;
                }
                jz5 jz5Var = new jz5(o6bVar, new boolean[1], deVar, e35Var, this.b, stargiftdepositpayload);
                qma qmaVar = new qma(r1, jz5Var, (byte) 18);
                bm.h3(qmaVar, 5000L);
                Runnable[] runnableArr = {c.F(o6bVar.a).l(stargiftdepositpayload, new ji7(qmaVar, jz5Var, (byte) 11))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                rh7 rh7Var = (rh7) obj4;
                ffd ffdVar = (ffd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(rh7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        ffdVar.b(0, zed.C(tL_messages_botWidgetQueryAnswer.result), j);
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
                    ffdVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public to3(uz6 uz6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = uz6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public to3(o6b o6bVar, de deVar, e35 e35Var, long j) {
        this.c = o6bVar;
        this.d = deVar;
        this.e = e35Var;
        this.b = j;
    }

    public to3(boolean[] zArr, rh7 rh7Var, ffd ffdVar, long j) {
        this.d = zArr;
        this.c = rh7Var;
        this.e = ffdVar;
        this.b = j;
    }
}
