package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class re implements View.OnClickListener {
    public final byte a;
    public final ji2[] b;

    public re(ji2[] ji2VarArr, byte b) {
        this.a = b;
        this.b = ji2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ji2[] ji2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ji2VarArr[num.intValue()].c(!ji2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ji2VarArr[num2.intValue()].c(!ji2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ji2VarArr[num3.intValue()].c(!ji2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ji2 ji2Var = ji2VarArr[0];
                ji2Var.c(!ji2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.a7;
                ji2 ji2Var2 = ji2VarArr[0];
                ji2Var2.c(!ji2Var2.b(), true);
                return;
        }
    }
}
