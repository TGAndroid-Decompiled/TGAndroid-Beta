package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class u17 extends fh9 {
    public n27 A;
    public final z17 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public u17(z17 z17Var, View view) {
        super(view);
        this.B = z17Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        b27 b27Var = z17Var.x;
        this.z = v4f.c(b27Var.E);
        v4f.i(b27Var.E, progressBar);
    }
}
