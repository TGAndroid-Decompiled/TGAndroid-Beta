package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class si implements View.OnClickListener {
    public final byte a;
    public final oi2[] b;

    public si(oi2[] oi2VarArr, byte b) {
        this.a = b;
        this.b = oi2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oi2[] oi2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                oi2VarArr[num.intValue()].c(!oi2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                oi2VarArr[num2.intValue()].c(!oi2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                oi2VarArr[num3.intValue()].c(!oi2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                oi2 oi2Var = oi2VarArr[0];
                oi2Var.c(!oi2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                oi2 oi2Var2 = oi2VarArr[0];
                oi2Var2.c(!oi2Var2.b(), true);
                return;
        }
    }
}
