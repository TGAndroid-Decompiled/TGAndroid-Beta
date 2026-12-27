package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class eg implements View.OnClickListener {
    public final byte a;
    public final al2[] b;

    public eg(al2[] al2VarArr, byte b) {
        this.a = b;
        this.b = al2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        al2[] al2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                al2VarArr[num.intValue()].c(!al2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                al2VarArr[num2.intValue()].c(!al2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                al2VarArr[num3.intValue()].c(!al2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                al2 al2Var = al2VarArr[0];
                al2Var.c(!al2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                al2 al2Var2 = al2VarArr[0];
                al2Var2.c(!al2Var2.b(), true);
                return;
        }
    }
}
