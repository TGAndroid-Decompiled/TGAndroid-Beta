package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final d01[] b;

    public g5(d01[] d01VarArr, byte b) {
        this.a = b;
        this.b = d01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].dismiss();
                return;
            case 1:
                d01VarArr[0].dismiss();
                return;
            case 2:
                d01VarArr[0].dismiss();
                return;
            case 3:
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    return;
                }
                return;
            case 4:
                d01VarArr[0].dismiss();
                return;
            case 5:
                d01 d01Var2 = d01VarArr[0];
                if (d01Var2 != null) {
                    d01Var2.dismiss();
                    return;
                }
                return;
            case 6:
                d01VarArr[0].dismiss();
                return;
            case 7:
                d01VarArr[0].dismiss();
                return;
            case 8:
                d01VarArr[0].dismiss();
                return;
            default:
                d01VarArr[0].dismiss();
                return;
        }
    }
}
