package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class kv0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kv0(ow0 ow0Var, boolean[] zArr, mw0 mw0Var, String str) {
        this.a = (byte) 0;
        this.c = ow0Var;
        this.b = zArr;
        this.d = mw0Var;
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
                ow0 ow0Var = (ow0) obj3;
                mw0 mw0Var = (mw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                ky0[] ky0VarArr = (ky0[]) obj2;
                ky0[] ky0VarArr2 = (ky0[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    ky0VarArr[0] = null;
                }
                rv7.a = null;
                ky0 ky0Var2 = ky0VarArr2[0];
                if (ky0Var2 != null) {
                    ky0Var2.dismiss();
                    ky0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                pic picVar = (pic) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                iic iicVar = (iic) obj;
                if (picVar != null && !zArr[0]) {
                    picVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        iicVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                pic picVar2 = (pic) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                pic picVar3 = (pic) obj;
                if (picVar2 != null && !zArr[0]) {
                    picVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && picVar3 != null) {
                        picVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kv0(b3b b3bVar, pic picVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = picVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public kv0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, ky0[] ky0VarArr, ky0[] ky0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = ky0VarArr;
        this.e = ky0VarArr2;
    }
}
