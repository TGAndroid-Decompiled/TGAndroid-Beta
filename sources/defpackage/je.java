package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class je implements View.OnClickListener {
    public final byte a;
    public final ch2[] b;

    public je(ch2[] ch2VarArr, byte b) {
        this.a = b;
        this.b = ch2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ch2[] ch2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ch2VarArr[num.intValue()].c(!ch2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ch2VarArr[num2.intValue()].c(!ch2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ch2VarArr[num3.intValue()].c(!ch2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ch2 ch2Var = ch2VarArr[0];
                ch2Var.c(!ch2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.Z6;
                ch2 ch2Var2 = ch2VarArr[0];
                ch2Var2.c(!ch2Var2.b(), true);
                return;
        }
    }
}
