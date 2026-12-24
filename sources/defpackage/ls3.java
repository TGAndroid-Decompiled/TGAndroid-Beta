package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class ls3 implements dyc {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ls3(os3 os3Var, boolean[] zArr, long j, ms3 ms3Var) {
        this.c = os3Var;
        this.d = zArr;
        this.b = j;
        this.e = ms3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_error tL_error;
        String str;
        byte b = this.a;
        int i = 2;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                ms3 ms3Var = (ms3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ((os3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        cn.h3(new dk3(ms3Var, tL_composedMessageWithAI, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        ms3Var.d(tL_error2, null);
                        return;
                    }
                }
                return;
            case 1:
                x57 x57Var = (x57) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    tk4.d("aicompose.setChatStyle failed: " + tL_error.text);
                    x57Var.l();
                    if (x57.k((TL_aicompose.inputAiComposeStyle) x57Var.u1.f(j), inputaicomposestyle)) {
                        x57Var.H1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                meb mebVar = (meb) obj4;
                ef efVar = (ef) obj5;
                g85 g85Var = (g85) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    efVar.dismiss();
                    new d61(g85Var.c, mebVar.K0).g0(tL_error3, false);
                    return;
                }
                j56 j56Var = new j56(mebVar, new boolean[1], efVar, g85Var, this.b, stargiftdepositpayload);
                abb abbVar = new abb(r1, j56Var, (byte) 2);
                cn.h3(abbVar, 5000L);
                Runnable[] runnableArr = {c.F(mebVar.a).l(stargiftdepositpayload, new nn7(abbVar, j56Var, (byte) 13))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                sn7 sn7Var = (sn7) obj4;
                wod wodVar = (wod) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cn.r(sn7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        wodVar.b(0, ood.C(tL_messages_botWidgetQueryAnswer.result), j);
                        return;
                    }
                    if (tL_error4 != null) {
                        str = tL_error4.text;
                    } else {
                        str = "";
                    }
                    if ("WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                        i = 1;
                    } else if (str == null || !str.startsWith("FLOOD_WAIT")) {
                        i = 3;
                    }
                    wodVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public ls3(x57 x57Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = x57Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public ls3(meb mebVar, ef efVar, g85 g85Var, long j) {
        this.c = mebVar;
        this.d = efVar;
        this.e = g85Var;
        this.b = j;
    }

    public ls3(boolean[] zArr, sn7 sn7Var, wod wodVar, long j) {
        this.d = zArr;
        this.c = sn7Var;
        this.e = wodVar;
        this.b = j;
    }
}
