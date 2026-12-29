package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class b37 extends ci9 {
    public v37 A;
    public final g37 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public b37(g37 g37Var, View view) {
        super(view);
        this.B = g37Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        i37 i37Var = g37Var.x;
        this.z = vvh.c(i37Var.H);
        vvh.i(i37Var.H, progressBar);
    }
}
