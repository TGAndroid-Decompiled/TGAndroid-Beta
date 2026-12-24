package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final ry0[] b;

    public g5(ry0[] ry0VarArr, byte b) {
        this.a = b;
        this.b = ry0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ry0[] ry0VarArr = this.b;
        switch (b) {
            case 0:
                ry0VarArr[0].dismiss();
                return;
            case 1:
                ry0VarArr[0].dismiss();
                return;
            case 2:
                ry0VarArr[0].dismiss();
                return;
            case 3:
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    return;
                }
                return;
            case 4:
                ry0VarArr[0].dismiss();
                return;
            case 5:
                ry0 ry0Var2 = ry0VarArr[0];
                if (ry0Var2 != null) {
                    ry0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                ry0VarArr[0].dismiss();
                return;
            case 7:
                ry0VarArr[0].dismiss();
                return;
            case 8:
                ry0VarArr[0].dismiss();
                return;
            default:
                ry0VarArr[0].dismiss();
                return;
        }
    }
}
