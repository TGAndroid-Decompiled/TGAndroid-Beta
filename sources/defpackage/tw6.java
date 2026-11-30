package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class tw6 extends na9 {
    public nx6 A;
    public final yw6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public tw6(yw6 yw6Var, View view) {
        super(view);
        this.B = yw6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        ax6 ax6Var = yw6Var.x;
        this.z = kwe.c(ax6Var.E);
        kwe.i(ax6Var.E, progressBar);
    }
}
