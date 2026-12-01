package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class ny6 extends yc9 {
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final oy6 z;

    public ny6(oy6 oy6Var, View view) {
        super(view);
        this.z = oy6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296570);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296572);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296571);
        kze.i(oy6Var.r.n, progressBar);
    }
}
