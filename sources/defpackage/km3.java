package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class km3 implements zec {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public km3(nm3 nm3Var, boolean[] zArr, long j, lm3 lm3Var) {
        this.c = nm3Var;
        this.d = zArr;
        this.b = j;
        this.e = lm3Var;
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
                lm3 lm3Var = (lm3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((nm3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        gl.e3(new fe3(lm3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        lm3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                ot6 ot6Var = (ot6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    yc4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    ot6Var.k();
                    if (ot6.j((TL_aicompose.inputAiComposeStyle) ot6Var.r1.f(j), inputaicomposestyle)) {
                        ot6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                kxa kxaVar = (kxa) obj4;
                hd hdVar = (hd) obj5;
                yx4 yx4Var = (yx4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    hdVar.dismiss();
                    new e31(yx4Var.c, kxaVar.J0).g0(tL_error3, false);
                    return;
                }
                kt5 kt5Var = new kt5(kxaVar, new boolean[1], hdVar, yx4Var, this.b, stargiftdepositpayload);
                x9a x9aVar = new x9a(r1, kt5Var, (byte) 15);
                gl.e3(x9aVar, 5000L);
                Runnable[] runnableArr = {c.C(kxaVar.a).j(stargiftdepositpayload, new qb7(x9aVar, kt5Var, (byte) 9))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                lb7 lb7Var = (lb7) obj4;
                n3d n3dVar = (n3d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(lb7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        n3dVar.b(0, h3d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    n3dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public km3(ot6 ot6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = ot6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public km3(kxa kxaVar, hd hdVar, yx4 yx4Var, long j) {
        this.c = kxaVar;
        this.d = hdVar;
        this.e = yx4Var;
        this.b = j;
    }

    public km3(boolean[] zArr, lb7 lb7Var, n3d n3dVar, long j) {
        this.d = zArr;
        this.c = lb7Var;
        this.e = n3dVar;
        this.b = j;
    }
}
