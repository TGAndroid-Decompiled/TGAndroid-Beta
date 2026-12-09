package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class i17 extends ig9 {
    public b27 A;
    public final n17 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public i17(n17 n17Var, View view) {
        super(view);
        this.B = n17Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        p17 p17Var = n17Var.x;
        this.z = y2f.c(p17Var.E);
        y2f.i(p17Var.E, progressBar);
    }
}
