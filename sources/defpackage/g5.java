package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final i01[] b;

    public g5(i01[] i01VarArr, byte b) {
        this.a = b;
        this.b = i01VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i01[] i01VarArr = this.b;
        switch (b) {
            case 0:
                i01VarArr[0].dismiss();
                return;
            case 1:
                i01VarArr[0].dismiss();
                return;
            case 2:
                i01VarArr[0].dismiss();
                return;
            case 3:
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    return;
                }
                return;
            case 4:
                i01VarArr[0].dismiss();
                return;
            case 5:
                i01 i01Var2 = i01VarArr[0];
                if (i01Var2 != null) {
                    i01Var2.dismiss();
                    return;
                }
                return;
            case 6:
                i01VarArr[0].dismiss();
                return;
            case 7:
                i01VarArr[0].dismiss();
                return;
            case 8:
                i01VarArr[0].dismiss();
                return;
            default:
                i01VarArr[0].dismiss();
                return;
        }
    }
}
