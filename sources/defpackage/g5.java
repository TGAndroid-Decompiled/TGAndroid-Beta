package defpackage;

import android.view.View;
public final class g5 implements View.OnClickListener {
    public final byte a;
    public final qy0[] b;

    public g5(qy0[] qy0VarArr, byte b) {
        this.a = b;
        this.b = qy0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qy0[] qy0VarArr = this.b;
        switch (b) {
            case 0:
                qy0VarArr[0].dismiss();
                return;
            case 1:
                qy0VarArr[0].dismiss();
                return;
            case 2:
                qy0VarArr[0].dismiss();
                return;
            case 3:
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                    return;
                }
                return;
            case 4:
                qy0VarArr[0].dismiss();
                return;
            case 5:
                qy0 qy0Var2 = qy0VarArr[0];
                if (qy0Var2 != null) {
                    qy0Var2.dismiss();
                    return;
                }
                return;
            case 6:
                qy0VarArr[0].dismiss();
                return;
            case 7:
                qy0VarArr[0].dismiss();
                return;
            case 8:
                qy0VarArr[0].dismiss();
                return;
            default:
                qy0VarArr[0].dismiss();
                return;
        }
    }
}
