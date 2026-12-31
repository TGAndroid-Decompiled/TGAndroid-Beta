package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
public final class sv0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sv0(ww0 ww0Var, boolean[] zArr, uw0 uw0Var, String str) {
        this.a = (byte) 0;
        this.c = ww0Var;
        this.b = zArr;
        this.d = uw0Var;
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
                ww0 ww0Var = (ww0) obj3;
                uw0 uw0Var = (uw0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                v7c[] v7cVarArr = (v7c[]) obj3;
                sy0[] sy0VarArr = (sy0[]) obj2;
                sy0[] sy0VarArr2 = (sy0[]) obj;
                zArr[0] = true;
                v7c v7cVar = v7cVarArr[0];
                if (v7cVar != null) {
                    Arrays.fill(v7cVar.challenge_answer, (byte) 0);
                    v7cVarArr[0] = null;
                }
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    sy0VarArr[0] = null;
                }
                gw7.a = null;
                sy0 sy0Var2 = sy0VarArr2[0];
                if (sy0Var2 != null) {
                    sy0Var2.dismiss();
                    sy0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                yjf yjfVar = (yjf) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                rjf rjfVar = (rjf) obj;
                if (yjfVar != null && !zArr[0]) {
                    yjfVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        rjfVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                yjf yjfVar2 = (yjf) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                yjf yjfVar3 = (yjf) obj;
                if (yjfVar2 != null && !zArr[0]) {
                    yjfVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && yjfVar3 != null) {
                        yjfVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sv0(l0b l0bVar, yjf yjfVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = yjfVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public sv0(boolean[] zArr, v7c[] v7cVarArr, sy0[] sy0VarArr, sy0[] sy0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = v7cVarArr;
        this.d = sy0VarArr;
        this.e = sy0VarArr2;
    }
}
