package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class rv0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rv0(vw0 vw0Var, boolean[] zArr, sw0 sw0Var, String str) {
        this.a = (byte) 0;
        this.c = vw0Var;
        this.b = zArr;
        this.d = sw0Var;
        this.e = str;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        boolean[] zArr = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                vw0 vw0Var = (vw0) obj3;
                sw0 sw0Var = (sw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                ry0[] ry0VarArr = (ry0[]) obj2;
                ry0[] ry0VarArr2 = (ry0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    ry0VarArr[0] = null;
                }
                h08.a = null;
                ry0 ry0Var2 = ry0VarArr2[0];
                if (ry0Var2 != null) {
                    ry0Var2.dismiss();
                    ry0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                cqc cqcVar = (cqc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                vpc vpcVar = (vpc) obj;
                if (cqcVar != null && !zArr[0]) {
                    cqcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        vpcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                cqc cqcVar2 = (cqc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                cqc cqcVar3 = (cqc) obj;
                if (cqcVar2 != null && !zArr[0]) {
                    cqcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && cqcVar3 != null) {
                        cqcVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rv0(a9b a9bVar, cqc cqcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = cqcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public rv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, ry0[] ry0VarArr, ry0[] ry0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = ry0VarArr;
        this.e = ry0VarArr2;
    }
}
