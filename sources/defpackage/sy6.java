package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class sy6 extends vc9 {
    public mz6 A;
    public final xy6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public sy6(xy6 xy6Var, View view) {
        super(view);
        this.B = xy6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        zy6 zy6Var = xy6Var.x;
        this.z = hze.c(zy6Var.E);
        hze.i(zy6Var.E, progressBar);
    }
}
