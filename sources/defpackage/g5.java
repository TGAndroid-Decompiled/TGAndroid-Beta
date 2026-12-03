package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final ly0[] b;

    public g5(ly0[] ly0VarArr, byte b) {
        this.a = b;
        this.b = ly0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].dismiss();
                return;
            case 1:
                ly0VarArr[0].dismiss();
                return;
            case 2:
                ly0VarArr[0].dismiss();
                return;
            case 3:
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    return;
                }
                return;
            case 4:
                ly0VarArr[0].dismiss();
                return;
            case 5:
                ly0 ly0Var2 = ly0VarArr[0];
                if (ly0Var2 != null) {
                    ly0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                ly0VarArr[0].dismiss();
                return;
            case 7:
                ly0VarArr[0].dismiss();
                return;
            case 8:
                ly0VarArr[0].dismiss();
                return;
            default:
                ly0VarArr[0].dismiss();
                return;
        }
    }
}
