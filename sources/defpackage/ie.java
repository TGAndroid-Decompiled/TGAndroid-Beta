package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class ie implements View.OnClickListener {
    public final byte a;
    public final vh2[] b;

    public ie(vh2[] vh2VarArr, byte b) {
        this.a = b;
        this.b = vh2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vh2[] vh2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                vh2VarArr[num.intValue()].c(!vh2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                vh2VarArr[num2.intValue()].c(!vh2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                vh2VarArr[num3.intValue()].c(!vh2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                vh2 vh2Var = vh2VarArr[0];
                vh2Var.c(!vh2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.Z6;
                vh2 vh2Var2 = vh2VarArr[0];
                vh2Var2.c(!vh2Var2.b(), true);
                return;
        }
    }
}
