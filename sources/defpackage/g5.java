package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final dz0[] b;

    public g5(dz0[] dz0VarArr, byte b) {
        this.a = b;
        this.b = dz0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dz0[] dz0VarArr = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].dismiss();
                return;
            case 1:
                dz0VarArr[0].dismiss();
                return;
            case 2:
                dz0VarArr[0].dismiss();
                return;
            case 3:
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    return;
                }
                return;
            case 4:
                dz0VarArr[0].dismiss();
                return;
            case 5:
                dz0 dz0Var2 = dz0VarArr[0];
                if (dz0Var2 != null) {
                    dz0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                dz0VarArr[0].dismiss();
                return;
            case 7:
                dz0VarArr[0].dismiss();
                return;
            case 8:
                dz0VarArr[0].dismiss();
                return;
            default:
                dz0VarArr[0].dismiss();
                return;
        }
    }
}
