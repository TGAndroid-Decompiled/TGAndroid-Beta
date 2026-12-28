package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class ly2 extends LinearLayout {
    public final cg0 a;
    public final hua b;
    public final wie c;
    public rrc d;

    public ly2(Context context, wie wieVar) {
        super(context);
        this.c = wieVar;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        hua huaVar = new hua(context);
        this.b = huaVar;
        huaVar.setTextSize(16);
        huaVar.setTextColor(-1);
        setOrientation(0);
        addView(cg0Var, nqh.t(24, 24, 17, 17, 0, 17, 0));
        addView(huaVar, nqh.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
