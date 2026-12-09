package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t94 extends LinearLayout {
    public final ImageView a;
    public final ic6 b;
    public final ic6 c;

    public t94(int i, iwb iwbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = bm.M(f);
        int M2 = bm.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, bm.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = nwb.G6;
        lxb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setTypeface(bm.o());
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, i2, iwbVar);
        int i3 = nwb.Xc;
        lxb.G(ic6Var, i3, iwbVar);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 7, 0, 0, 0, 3));
        ic6 ic6Var2 = new ic6(context, null);
        this.c = ic6Var2;
        ic6Var2.setTextSize(1, 14.0f);
        lxb.X(ic6Var2, nwb.z6, iwbVar);
        lxb.G(ic6Var2, i3, iwbVar);
        linearLayout.addView(ic6Var2, k1f.r(-1, -2, 7));
        addView(linearLayout, k1f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
