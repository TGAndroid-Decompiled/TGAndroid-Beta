package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class ty6 extends yc9 {
    public nz6 A;
    public final yy6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public ty6(yy6 yy6Var, View view) {
        super(view);
        this.B = yy6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        az6 az6Var = yy6Var.x;
        this.z = kze.c(az6Var.E);
        kze.i(az6Var.E, progressBar);
    }
}
