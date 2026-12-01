package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final yx0[] b;

    public g5(yx0[] yx0VarArr, byte b) {
        this.a = b;
        this.b = yx0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yx0[] yx0VarArr = this.b;
        switch (b) {
            case 0:
                yx0VarArr[0].dismiss();
                return;
            case 1:
                yx0VarArr[0].dismiss();
                return;
            case 2:
                yx0VarArr[0].dismiss();
                return;
            case 3:
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    return;
                }
                return;
            case 4:
                yx0VarArr[0].dismiss();
                return;
            case 5:
                yx0 yx0Var2 = yx0VarArr[0];
                if (yx0Var2 != null) {
                    yx0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                yx0VarArr[0].dismiss();
                return;
            case 7:
                yx0VarArr[0].dismiss();
                return;
            case 8:
                yx0VarArr[0].dismiss();
                return;
            default:
                yx0VarArr[0].dismiss();
                return;
        }
    }
}
