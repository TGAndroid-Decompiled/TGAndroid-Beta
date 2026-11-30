package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class ie implements View.OnClickListener {
    public final byte a;
    public final bh2[] b;

    public ie(bh2[] bh2VarArr, byte b) {
        this.a = b;
        this.b = bh2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bh2[] bh2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                bh2VarArr[num.intValue()].c(!bh2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                bh2VarArr[num2.intValue()].c(!bh2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                bh2VarArr[num3.intValue()].c(!bh2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                bh2 bh2Var = bh2VarArr[0];
                bh2Var.c(!bh2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.Z6;
                bh2 bh2Var2 = bh2VarArr[0];
                bh2Var2.c(!bh2Var2.b(), true);
                return;
        }
    }
}
