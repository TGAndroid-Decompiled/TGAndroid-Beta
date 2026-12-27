package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class s87 extends pp9 {
    public l97 A;
    public final x87 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public s87(x87 x87Var, View view) {
        super(view);
        this.B = x87Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        z87 z87Var = x87Var.x;
        this.z = k1h.c(z87Var.H);
        k1h.i(z87Var.H, progressBar);
    }
}
