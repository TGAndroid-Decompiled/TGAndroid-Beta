package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class hx6 extends xa9 {
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final ix6 z;

    public hx6(ix6 ix6Var, View view) {
        super(view);
        this.z = ix6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296570);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296572);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296571);
        xwe.i(ix6Var.r.n, progressBar);
    }
}
