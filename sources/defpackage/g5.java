package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final ky0[] b;

    public g5(ky0[] ky0VarArr, byte b) {
        this.a = b;
        this.b = ky0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ky0[] ky0VarArr = this.b;
        switch (b) {
            case 0:
                ky0VarArr[0].dismiss();
                return;
            case 1:
                ky0VarArr[0].dismiss();
                return;
            case 2:
                ky0VarArr[0].dismiss();
                return;
            case 3:
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    return;
                }
                return;
            case 4:
                ky0VarArr[0].dismiss();
                return;
            case 5:
                ky0 ky0Var2 = ky0VarArr[0];
                if (ky0Var2 != null) {
                    ky0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                ky0VarArr[0].dismiss();
                return;
            case 7:
                ky0VarArr[0].dismiss();
                return;
            case 8:
                ky0VarArr[0].dismiss();
                return;
            default:
                ky0VarArr[0].dismiss();
                return;
        }
    }
}
