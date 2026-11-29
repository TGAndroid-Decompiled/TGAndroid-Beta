package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class nx6 extends xa9 {
    public gy6 A;
    public final sx6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public nx6(sx6 sx6Var, View view) {
        super(view);
        this.B = sx6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        ux6 ux6Var = sx6Var.x;
        this.z = xwe.c(ux6Var.E);
        xwe.i(ux6Var.E, progressBar);
    }
}
