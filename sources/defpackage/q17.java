package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class q17 extends bh9 {
    public j27 A;
    public final v17 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public q17(v17 v17Var, View view) {
        super(view);
        this.B = v17Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        x17 x17Var = v17Var.x;
        this.z = j4f.c(x17Var.E);
        j4f.i(x17Var.E, progressBar);
    }
}
