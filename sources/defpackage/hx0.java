package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class hx0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hx0(ly0 ly0Var, boolean[] zArr, iy0 iy0Var, String str) {
        this.a = (byte) 0;
        this.c = ly0Var;
        this.b = zArr;
        this.d = iy0Var;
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
                ly0 ly0Var = (ly0) obj3;
                iy0 iy0Var = (iy0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj3;
                h01[] h01VarArr = (h01[]) obj2;
                h01[] h01VarArr2 = (h01[]) obj;
                zArr[0] = true;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
                if (inputtonconnectoauthsession != null) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    inputtonconnectoauthsessionArr[0] = null;
                }
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    h01VarArr[0] = null;
                }
                f68.a = null;
                h01 h01Var2 = h01VarArr2[0];
                if (h01Var2 != null) {
                    h01Var2.dismiss();
                    h01VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                cxc cxcVar = (cxc) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                vwc vwcVar = (vwc) obj;
                if (cxcVar != null && !zArr[0]) {
                    cxcVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        vwcVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                cxc cxcVar2 = (cxc) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                cxc cxcVar3 = (cxc) obj;
                if (cxcVar2 != null && !zArr[0]) {
                    cxcVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && cxcVar3 != null) {
                        cxcVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hx0(zfb zfbVar, cxc cxcVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = cxcVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public hx0(boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, h01[] h01VarArr, h01[] h01VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = inputtonconnectoauthsessionArr;
        this.d = h01VarArr;
        this.e = h01VarArr2;
    }
}
