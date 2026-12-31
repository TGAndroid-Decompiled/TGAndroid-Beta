package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class ez6 extends rc9 {
    public xz6 A;
    public final jz6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public ez6(jz6 jz6Var, View view) {
        super(view);
        this.B = jz6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        lz6 lz6Var = jz6Var.x;
        this.z = v3i.c(lz6Var.H);
        v3i.i(lz6Var.H, progressBar);
    }
}
