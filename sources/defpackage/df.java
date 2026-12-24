package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class df implements View.OnClickListener {
    public final byte a;
    public final dj2[] b;

    public df(dj2[] dj2VarArr, byte b) {
        this.a = b;
        this.b = dj2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dj2[] dj2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                dj2VarArr[num.intValue()].c(!dj2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                dj2VarArr[num2.intValue()].c(!dj2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                dj2VarArr[num3.intValue()].c(!dj2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                dj2 dj2Var = dj2VarArr[0];
                dj2Var.c(!dj2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.g7;
                dj2 dj2Var2 = dj2VarArr[0];
                dj2Var2.c(!dj2Var2.b(), true);
                return;
        }
    }
}
