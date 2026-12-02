package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class mz6 extends pd9 {
    public g07 A;
    public final rz6 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public mz6(rz6 rz6Var, View view) {
        super(view);
        this.B = rz6Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        tz6 tz6Var = rz6Var.x;
        this.z = j0f.c(tz6Var.E);
        j0f.i(tz6Var.E, progressBar);
    }
}
