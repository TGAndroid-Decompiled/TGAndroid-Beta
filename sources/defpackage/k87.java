package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
public final class k87 extends vo9 {
    public e97 A;
    public final p87 B;
    public final View v;
    public final ImageView w;
    public final ProgressBar x;
    public final TextView y;
    public final float z;

    public k87(p87 p87Var, View view) {
        super(view);
        this.B = p87Var;
        this.v = view;
        this.w = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.x = progressBar;
        this.y = (TextView) view.findViewById(2131296523);
        r87 r87Var = p87Var.x;
        this.z = vgf.c(r87Var.H);
        vgf.i(r87Var.H, progressBar);
    }
}
