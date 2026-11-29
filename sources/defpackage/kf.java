package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class kf implements View.OnClickListener {
    public final byte a;
    public final ai2[] b;

    public kf(ai2[] ai2VarArr, byte b) {
        this.a = b;
        this.b = ai2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ai2[] ai2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ai2VarArr[num.intValue()].c(!ai2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ai2VarArr[num2.intValue()].c(!ai2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ai2VarArr[num3.intValue()].c(!ai2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ai2 ai2Var = ai2VarArr[0];
                ai2Var.c(!ai2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.e7;
                ai2 ai2Var2 = ai2VarArr[0];
                ai2Var2.c(!ai2Var2.b(), true);
                return;
        }
    }
}
