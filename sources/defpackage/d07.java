package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class d07 extends ef9 {
    public x07 A;
    public final i07 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public d07(i07 i07Var, View view) {
        super(view);
        this.B = i07Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        k07 k07Var = i07Var.x;
        this.z = d2f.c(k07Var.E);
        d2f.i(k07Var.E, progressBar);
    }
}
