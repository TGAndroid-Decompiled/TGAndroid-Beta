package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class mu0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mu0(rv0 rv0Var, boolean[] zArr, pv0 pv0Var, String str) {
        this.a = (byte) 0;
        this.c = rv0Var;
        this.b = zArr;
        this.d = pv0Var;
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
                rv0 rv0Var = (rv0) obj3;
                pv0 pv0Var = (pv0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    rv0Var.u(pv0Var, "requested_chat_failed", rv0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                nx0[] nx0VarArr = (nx0[]) obj2;
                nx0[] nx0VarArr2 = (nx0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    nx0VarArr[0] = null;
                }
                ps7.a = null;
                nx0 nx0Var2 = nx0VarArr2[0];
                if (nx0Var2 != null) {
                    nx0Var2.dismiss();
                    nx0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                gfc gfcVar = (gfc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                zec zecVar = (zec) obj;
                if (gfcVar != null && !zArr[0]) {
                    gfcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        zecVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                gfc gfcVar2 = (gfc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                gfc gfcVar3 = (gfc) obj;
                if (gfcVar2 != null && !zArr[0]) {
                    gfcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && gfcVar3 != null) {
                        gfcVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mu0(wza wzaVar, gfc gfcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = gfcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public mu0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, nx0[] nx0VarArr, nx0[] nx0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = nx0VarArr;
        this.e = nx0VarArr2;
    }
}
