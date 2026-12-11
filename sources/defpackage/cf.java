package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class cf implements View.OnClickListener {
    public final byte a;
    public final ri2[] b;

    public cf(ri2[] ri2VarArr, byte b) {
        this.a = b;
        this.b = ri2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ri2[] ri2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ri2VarArr[num.intValue()].c(!ri2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ri2VarArr[num2.intValue()].c(!ri2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ri2VarArr[num3.intValue()].c(!ri2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ri2 ri2Var = ri2VarArr[0];
                ri2Var.c(!ri2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.s7;
                ri2 ri2Var2 = ri2VarArr[0];
                ri2Var2.c(!ri2Var2.b(), true);
                return;
        }
    }
}
