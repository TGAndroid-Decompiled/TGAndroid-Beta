package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class lb6 extends FrameLayout {
    public final ib6 a;
    public final df0 b;
    public final rc0 c;
    public final ImageView d;
    public final jb6 e;
    public nb6 f;

    public lb6(Context context) {
        super(context);
        s1f.a(this);
        ib6 ib6Var = new ib6(this, context);
        this.a = ib6Var;
        ib6Var.setOrientation(0);
        addView(ib6Var, dve.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(11.0f));
        ib6Var.addView(df0Var, dve.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        ib6Var.addView(imageView, dve.t(18, 18, 19, 0, 0, 3, 0));
        jb6 jb6Var = new jb6(context);
        this.e = jb6Var;
        jb6Var.setLines(1);
        jb6Var.setSingleLine();
        jb6Var.setTextColor(-1);
        jb6Var.setTextSize(1, 14.0f);
        jb6Var.setTypeface(hm.o());
        ib6Var.addView(jb6Var, dve.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(nb6 nb6Var) {
        this.f = nb6Var;
        int i = (nb6Var.b > 0L ? 1 : (nb6Var.b == 0L ? 0 : -1));
        int i2 = aec.t0;
        df0 df0Var = this.b;
        rc0 rc0Var = this.c;
        if (i >= 0) {
            TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(nb6Var.b));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
        } else {
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-nb6Var.b));
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
        }
        int i3 = nb6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ef1(getContext(), nb6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(fh3.k(aec.t0, nb6Var.b));
        this.a.invalidate();
    }
}
