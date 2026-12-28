package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
public final class dw0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dw0(hx0 hx0Var, boolean[] zArr, ex0 ex0Var, String str) {
        this.a = (byte) 0;
        this.c = hx0Var;
        this.b = zArr;
        this.d = ex0Var;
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
                ex0 ex0Var = (ex0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                a9c[] a9cVarArr = (a9c[]) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                dz0[] dz0VarArr2 = (dz0[]) obj;
                zArr[0] = true;
                a9c a9cVar = a9cVarArr[0];
                if (a9cVar != null) {
                    Arrays.fill(a9cVar.challenge_answer, (byte) 0);
                    a9cVarArr[0] = null;
                }
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                hz7.a = null;
                dz0 dz0Var2 = dz0VarArr2[0];
                if (dz0Var2 != null) {
                    dz0Var2.dismiss();
                    dz0VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                d8f d8fVar = (d8f) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                d8f d8fVar2 = (d8f) obj;
                if (d8fVar != null && !zArr[0]) {
                    d8fVar.a(Boolean.FALSE);
                    if (!zArr2[0] && d8fVar2 != null) {
                        d8fVar2.a("cancelled");
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                d8f d8fVar3 = (d8f) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                w7f w7fVar = (w7f) obj;
                if (d8fVar3 != null && !zArr[0]) {
                    d8fVar3.a(Boolean.FALSE);
                    if (!zArr3[0]) {
                        w7fVar.a("cancelled", 0L);
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dw0(o5b o5bVar, d8f d8fVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = d8fVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public dw0(boolean[] zArr, a9c[] a9cVarArr, dz0[] dz0VarArr, dz0[] dz0VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = a9cVarArr;
        this.d = dz0VarArr;
        this.e = dz0VarArr2;
    }
}
