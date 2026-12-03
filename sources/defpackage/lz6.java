package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class lz6 extends od9 {
    public f07 A;
    public final qz6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public lz6(qz6 qz6Var, View view) {
        super(view);
        this.B = qz6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        sz6 sz6Var = qz6Var.x;
        this.z = i0f.c(sz6Var.E);
        i0f.i(sz6Var.E, progressBar);
    }
}
