package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class m94 extends LinearLayout {
    public final ImageView a;
    public final oa6 b;
    public final oa6 c;

    public m94(int i, stb stbVar, Context context) {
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
        int i2 = wtb.G6;
        uub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setTypeface(pl.o());
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, i2, stbVar);
        int i3 = wtb.Xc;
        uub.G(oa6Var, i3, stbVar);
        linearLayout.addView(oa6Var, sye.t(-1, -2, 7, 0, 0, 0, 3));
        oa6 oa6Var2 = new oa6(context, null);
        this.c = oa6Var2;
        oa6Var2.setTextSize(1, 14.0f);
        uub.X(oa6Var2, wtb.z6, stbVar);
        uub.G(oa6Var2, i3, stbVar);
        linearLayout.addView(oa6Var2, sye.r(-1, -2, 7));
        addView(linearLayout, sye.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
