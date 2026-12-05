package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class re implements View.OnClickListener {
    public final byte a;
    public final ii2[] b;

    public re(ii2[] ii2VarArr, byte b) {
        this.a = b;
        this.b = ii2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ii2[] ii2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ii2VarArr[num.intValue()].c(!ii2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ii2VarArr[num2.intValue()].c(!ii2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ii2VarArr[num3.intValue()].c(!ii2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ii2 ii2Var = ii2VarArr[0];
                ii2Var.c(!ii2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.a7;
                ii2 ii2Var2 = ii2VarArr[0];
                ii2Var2.c(!ii2Var2.b(), true);
                return;
        }
    }
}
