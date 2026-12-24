package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class fg implements View.OnClickListener {
    public final byte a;
    public final jl2[] b;

    public fg(jl2[] jl2VarArr, byte b) {
        this.a = b;
        this.b = jl2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jl2[] jl2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                jl2VarArr[num.intValue()].c(!jl2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                jl2VarArr[num2.intValue()].c(!jl2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                jl2VarArr[num3.intValue()].c(!jl2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                jl2 jl2Var = jl2VarArr[0];
                jl2Var.c(!jl2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                jl2 jl2Var2 = jl2VarArr[0];
                jl2Var2.c(!jl2Var2.b(), true);
                return;
        }
    }
}
