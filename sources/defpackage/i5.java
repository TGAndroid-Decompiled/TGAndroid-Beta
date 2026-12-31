package defpackage;

import android.view.View;
public final class i5 implements View.OnClickListener {
    public final byte a;
    public final sy0[] b;

    public i5(sy0[] sy0VarArr, byte b) {
        this.a = b;
        this.b = sy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sy0[] sy0VarArr = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].dismiss();
                return;
            case 1:
                sy0VarArr[0].dismiss();
                return;
            case 2:
                sy0VarArr[0].dismiss();
                return;
            case 3:
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    return;
                }
                return;
            case 4:
                sy0VarArr[0].dismiss();
                return;
            case 5:
                sy0VarArr[0].dismiss();
                return;
            case 6:
                sy0 sy0Var2 = sy0VarArr[0];
                if (sy0Var2 != null) {
                    sy0Var2.dismiss();
                    return;
                }
                return;
            case 7:
                sy0VarArr[0].dismiss();
                return;
            case 8:
                sy0VarArr[0].dismiss();
                return;
            default:
                sy0VarArr[0].dismiss();
                return;
        }
    }
}
