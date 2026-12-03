package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class lv0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lv0(pw0 pw0Var, boolean[] zArr, nw0 nw0Var, String str) {
        this.a = (byte) 0;
        this.c = pw0Var;
        this.b = zArr;
        this.d = nw0Var;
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
                pw0 pw0Var = (pw0) obj3;
                nw0 nw0Var = (nw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                ly0[] ly0VarArr = (ly0[]) obj2;
                ly0[] ly0VarArr2 = (ly0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    ly0VarArr[0] = null;
                }
                sv7.a = null;
                ly0 ly0Var2 = ly0VarArr2[0];
                if (ly0Var2 != null) {
                    ly0Var2.dismiss();
                    ly0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                qic qicVar = (qic) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                jic jicVar = (jic) obj;
                if (qicVar != null && !zArr[0]) {
                    qicVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        jicVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                qic qicVar2 = (qic) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                qic qicVar3 = (qic) obj;
                if (qicVar2 != null && !zArr[0]) {
                    qicVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && qicVar3 != null) {
                        qicVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lv0(c3b c3bVar, qic qicVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = qicVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public lv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, ly0[] ly0VarArr, ly0[] ly0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = ly0VarArr;
        this.e = ly0VarArr2;
    }
}
