package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class l94 extends LinearLayout {
    public final ImageView a;
    public final ya6 b;
    public final ya6 c;

    public l94(int i, hvb hvbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = pl.M(f);
        int M2 = pl.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, pl.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = lvb.G6;
        jwb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setTypeface(pl.o());
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, i2, hvbVar);
        int i3 = lvb.Xc;
        jwb.G(ya6Var, i3, hvbVar);
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 7, 0, 0, 0, 3));
        ya6 ya6Var2 = new ya6(context, null);
        this.c = ya6Var2;
        ya6Var2.setTextSize(1, 14.0f);
        jwb.X(ya6Var2, lvb.z6, hvbVar);
        jwb.G(ya6Var2, i3, hvbVar);
        linearLayout.addView(ya6Var2, j0f.r(-1, -2, 7));
        addView(linearLayout, j0f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
