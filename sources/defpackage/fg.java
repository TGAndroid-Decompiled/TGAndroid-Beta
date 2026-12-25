package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class fg implements View.OnClickListener {
    public final byte a;
    public final hl2[] b;

    public fg(hl2[] hl2VarArr, byte b) {
        this.a = b;
        this.b = hl2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hl2[] hl2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                hl2VarArr[num.intValue()].c(!hl2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                hl2VarArr[num2.intValue()].c(!hl2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                hl2VarArr[num3.intValue()].c(!hl2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                hl2 hl2Var = hl2VarArr[0];
                hl2Var.c(!hl2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                hl2 hl2Var2 = hl2VarArr[0];
                hl2Var2.c(!hl2Var2.b(), true);
                return;
        }
    }
}
