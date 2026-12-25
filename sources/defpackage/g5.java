package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final h01[] b;

    public g5(h01[] h01VarArr, byte b) {
        this.a = b;
        this.b = h01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].dismiss();
                return;
            case 1:
                h01VarArr[0].dismiss();
                return;
            case 2:
                h01VarArr[0].dismiss();
                return;
            case 3:
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    return;
                }
                return;
            case 4:
                h01VarArr[0].dismiss();
                return;
            case 5:
                h01 h01Var2 = h01VarArr[0];
                if (h01Var2 != null) {
                    h01Var2.dismiss();
                    return;
                }
                return;
            case 6:
                h01VarArr[0].dismiss();
                return;
            case 7:
                h01VarArr[0].dismiss();
                return;
            case 8:
                h01VarArr[0].dismiss();
                return;
            default:
                h01VarArr[0].dismiss();
                return;
        }
    }
}
