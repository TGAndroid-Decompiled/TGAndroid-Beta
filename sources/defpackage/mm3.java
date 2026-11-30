package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class mm3 implements ggc {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mm3(pm3 pm3Var, boolean[] zArr, long j, nm3 nm3Var) {
        this.c = pm3Var;
        this.d = zArr;
        this.b = j;
        this.e = nm3Var;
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
                nm3 nm3Var = (nm3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((pm3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        hl.e3(new ie3(nm3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        nm3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                qu6 qu6Var = (qu6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ed4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    qu6Var.k();
                    if (qu6.j((TL_aicompose.inputAiComposeStyle) qu6Var.r1.f(j), inputaicomposestyle)) {
                        qu6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sya syaVar = (sya) obj4;
                id idVar = (id) obj5;
                ty4 ty4Var = (ty4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    idVar.dismiss();
                    new e31(ty4Var.c, syaVar.J0).g0(tL_error3, false);
                    return;
                }
                nu5 nu5Var = new nu5(syaVar, new boolean[1], idVar, ty4Var, this.b, stargiftdepositpayload);
                yaa yaaVar = new yaa(r1, nu5Var, (byte) 16);
                hl.e3(yaaVar, 5000L);
                Runnable[] runnableArr = {c.D(syaVar.a).j(stargiftdepositpayload, new sc7(yaaVar, nu5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                nc7 nc7Var = (nc7) obj4;
                f5d f5dVar = (f5d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hl.r(nc7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        f5dVar.b(0, z4d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    f5dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public mm3(qu6 qu6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = qu6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public mm3(sya syaVar, id idVar, ty4 ty4Var, long j) {
        this.c = syaVar;
        this.d = idVar;
        this.e = ty4Var;
        this.b = j;
    }

    public mm3(boolean[] zArr, nc7 nc7Var, f5d f5dVar, long j) {
        this.d = zArr;
        this.c = nc7Var;
        this.e = f5dVar;
        this.b = j;
    }
}
