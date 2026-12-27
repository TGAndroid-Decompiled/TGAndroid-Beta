package defpackage;

import android.content.DialogInterface;
import java.util.Arrays;
public final class dx0 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean[] b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dx0(hy0 hy0Var, boolean[] zArr, ey0 ey0Var, String str) {
        this.a = (byte) 0;
        this.c = hy0Var;
        this.b = zArr;
        this.d = ey0Var;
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
                hy0 hy0Var = (hy0) obj3;
                ey0 ey0Var = (ey0) obj2;
                String str = (String) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                    return;
                }
                return;
            case 1:
                k5c[] k5cVarArr = (k5c[]) obj3;
                d01[] d01VarArr = (d01[]) obj2;
                d01[] d01VarArr2 = (d01[]) obj;
                zArr[0] = true;
                k5c k5cVar = k5cVarArr[0];
                if (k5cVar != null) {
                    Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                    k5cVarArr[0] = null;
                }
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                }
                o68.a = null;
                d01 d01Var2 = d01VarArr2[0];
                if (d01Var2 != null) {
                    d01Var2.dismiss();
                    d01VarArr2[0] = null;
                    return;
                }
                return;
            case 2:
                qhe qheVar = (qhe) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                jhe jheVar = (jhe) obj;
                if (qheVar != null && !zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    if (!zArr2[0]) {
                        jheVar.a("cancelled", 0L);
                        zArr2[0] = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                qhe qheVar2 = (qhe) obj3;
                boolean[] zArr3 = (boolean[]) obj2;
                qhe qheVar3 = (qhe) obj;
                if (qheVar2 != null && !zArr[0]) {
                    qheVar2.a(Boolean.FALSE);
                    if (!zArr3[0] && qheVar3 != null) {
                        qheVar3.a("cancelled");
                        zArr3[0] = true;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dx0(sgb sgbVar, qhe qheVar, boolean[] zArr, boolean[] zArr2, Object obj, byte b) {
        this.a = b;
        this.c = qheVar;
        this.b = zArr;
        this.d = zArr2;
        this.e = obj;
    }

    public dx0(boolean[] zArr, k5c[] k5cVarArr, d01[] d01VarArr, d01[] d01VarArr2) {
        this.a = (byte) 1;
        this.b = zArr;
        this.c = k5cVarArr;
        this.d = d01VarArr;
        this.e = d01VarArr2;
    }
}
