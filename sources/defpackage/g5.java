package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final jz0[] b;

    public g5(jz0[] jz0VarArr, byte b) {
        this.a = b;
        this.b = jz0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jz0[] jz0VarArr = this.b;
        switch (b) {
            case 0:
                jz0VarArr[0].dismiss();
                return;
            case 1:
                jz0VarArr[0].dismiss();
                return;
            case 2:
                jz0VarArr[0].dismiss();
                return;
            case 3:
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    return;
                }
                return;
            case 4:
                jz0VarArr[0].dismiss();
                return;
            case 5:
                jz0 jz0Var2 = jz0VarArr[0];
                if (jz0Var2 != null) {
                    jz0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                jz0VarArr[0].dismiss();
                return;
            case 7:
                jz0VarArr[0].dismiss();
                return;
            case 8:
                jz0VarArr[0].dismiss();
                return;
            default:
                jz0VarArr[0].dismiss();
                return;
        }
    }
}
