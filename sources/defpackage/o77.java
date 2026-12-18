package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class o77 extends co9 {
    public h87 A;
    public final t77 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public o77(t77 t77Var, View view) {
        super(view);
        this.B = t77Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        v77 v77Var = t77Var.x;
        this.z = nff.c(v77Var.H);
        nff.i(v77Var.H, progressBar);
    }
}
