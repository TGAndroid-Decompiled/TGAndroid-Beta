package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
public final class dw0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dw0(hx0 hx0Var, boolean[] zArr, fx0 fx0Var, String str) {
        this.a = (byte) 0;
        this.c = hx0Var;
        this.b = zArr;
        this.d = fx0Var;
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
                hx0 hx0Var = (hx0) obj3;
                fx0 fx0Var = (fx0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                rbc[] rbcVarArr = (rbc[]) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                dz0[] dz0VarArr2 = (dz0[]) obj;
                zArr[0] = true;
                rbc rbcVar = rbcVarArr[0];
                if (rbcVar != null) {
                    Arrays.fill(rbcVar.challenge_answer, (byte) 0);
                    rbcVarArr[0] = null;
                }
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                n08.a = null;
                dz0 dz0Var2 = dz0VarArr2[0];
                if (dz0Var2 != null) {
                    dz0Var2.dismiss();
                    dz0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                ubf ubfVar = (ubf) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ubf ubfVar2 = (ubf) obj;
                if (ubfVar != null && !zArr[0]) {
                    ubfVar.a(Boolean.FALSE);
                    if (!zArr2[0] && ubfVar2 != null) {
                        ubfVar2.a("cancelled");
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                ubf ubfVar3 = (ubf) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                nbf nbfVar = (nbf) obj;
                if (ubfVar3 != null && !zArr[0]) {
                    ubfVar3.a(Boolean.FALSE);
                    if (!zArr3[0]) {
                        nbfVar.a("cancelled", 0L);
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dw0(h7b h7bVar, ubf ubfVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = ubfVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public dw0(boolean[] zArr, rbc[] rbcVarArr, dz0[] dz0VarArr, dz0[] dz0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = rbcVarArr;
        this.d = dz0VarArr;
        this.e = dz0VarArr2;
    }
}
