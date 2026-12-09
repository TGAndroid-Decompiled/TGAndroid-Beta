package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final vy0[] b;

    public g5(vy0[] vy0VarArr, byte b) {
        this.a = b;
        this.b = vy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].dismiss();
                return;
            case 1:
                vy0VarArr[0].dismiss();
                return;
            case 2:
                vy0VarArr[0].dismiss();
                return;
            case 3:
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    return;
                }
                return;
            case 4:
                vy0VarArr[0].dismiss();
                return;
            case 5:
                vy0 vy0Var2 = vy0VarArr[0];
                if (vy0Var2 != null) {
                    vy0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                vy0VarArr[0].dismiss();
                return;
            case 7:
                vy0VarArr[0].dismiss();
                return;
            case 8:
                vy0VarArr[0].dismiss();
                return;
            default:
                vy0VarArr[0].dismiss();
                return;
        }
    }
}
