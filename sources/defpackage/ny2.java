package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class ny2 extends LinearLayout {
    public final cg0 a;
    public final bwa b;
    public final ule c;
    public juc d;

    public ny2(Context context, ule uleVar) {
        super(context);
        this.c = uleVar;
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setTextColor(-1);
        setOrientation(0);
        addView(cg0Var, euh.t(24, 24, 17, 17, 0, 17, 0));
        addView(bwaVar, euh.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
