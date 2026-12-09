package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class go3 implements zkc {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public go3(jo3 jo3Var, boolean[] zArr, long j, ho3 ho3Var) {
        this.c = jo3Var;
        this.d = zArr;
        this.b = j;
        this.e = ho3Var;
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
                ho3 ho3Var = (ho3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((jo3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        bm.g3(new gg3(ho3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        ho3Var.d(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                dy6 dy6Var = (dy6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    mf4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    dy6Var.k();
                    if (dy6.j((TL_aicompose.inputAiComposeStyle) dy6Var.r1.f(j), inputaicomposestyle)) {
                        dy6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h3b h3bVar = (h3b) obj4;
                de deVar = (de) obj5;
                d25 d25Var = (d25) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    deVar.dismiss();
                    new m41(d25Var.c, h3bVar.H0).g0(tL_error3, false);
                    return;
                }
                zx5 zx5Var = new zx5(h3bVar, new boolean[1], deVar, d25Var, this.b, stargiftdepositpayload);
                fqa fqaVar = new fqa(r1, zx5Var, (byte) 8);
                bm.g3(fqaVar, 5000L);
                Runnable[] runnableArr = {c.D(h3bVar.a).j(stargiftdepositpayload, new lg7(fqaVar, zx5Var, (byte) 11))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                gg7 gg7Var = (gg7) obj4;
                y9d y9dVar = (y9d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    bm.r(gg7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        y9dVar.b(0, s9d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    y9dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public go3(dy6 dy6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = dy6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public go3(h3b h3bVar, de deVar, d25 d25Var, long j) {
        this.c = h3bVar;
        this.d = deVar;
        this.e = d25Var;
        this.b = j;
    }

    public go3(boolean[] zArr, gg7 gg7Var, y9d y9dVar, long j) {
        this.d = zArr;
        this.c = gg7Var;
        this.e = y9dVar;
        this.b = j;
    }
}
