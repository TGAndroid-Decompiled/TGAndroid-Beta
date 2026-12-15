package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class t17 extends eh9 {
    public m27 A;
    public final y17 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public t17(y17 y17Var, View view) {
        super(view);
        this.B = y17Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        a27 a27Var = y17Var.x;
        this.z = t4f.c(a27Var.E);
        t4f.i(a27Var.E, progressBar);
    }
}
