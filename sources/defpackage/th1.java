package defpackage;

import android.content.Context;
public final class th1 extends vj5 {
    public final db6 r;

    public th1(Context context, nvb nvbVar) {
        super(context, nvbVar);
        int i;
        db6 db6Var = new db6(context, nvbVar);
        this.r = db6Var;
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, svb.z6, nvbVar);
        qwb.G(db6Var, svb.L6, nvbVar);
        db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        if (fg6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(db6Var, n0f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
