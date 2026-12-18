package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class ef implements View.OnClickListener {
    public final byte a;
    public final gk2[] b;

    public ef(gk2[] gk2VarArr, byte b) {
        this.a = b;
        this.b = gk2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gk2[] gk2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                gk2VarArr[num.intValue()].c(!gk2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                gk2VarArr[num2.intValue()].c(!gk2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                gk2VarArr[num3.intValue()].c(!gk2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                gk2 gk2Var = gk2VarArr[0];
                gk2Var.c(!gk2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.v7;
                gk2 gk2Var2 = gk2VarArr[0];
                gk2Var2.c(!gk2Var2.b(), true);
                return;
        }
    }
}
