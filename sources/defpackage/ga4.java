package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class ga4 extends LinearLayout {
    public final ImageView a;
    public final ud6 b;
    public final ud6 c;

    public ga4(int i, k0c k0cVar, Context context) {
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
        int i2 = p0c.A6;
        r1c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setTypeface(bm.o());
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, i2, k0cVar);
        int i3 = p0c.Rc;
        r1c.G(ud6Var, i3, k0cVar);
        linearLayout.addView(ud6Var, n6f.t(-1, -2, 7, 0, 0, 0, 3));
        ud6 ud6Var2 = new ud6(context, null);
        this.c = ud6Var2;
        ud6Var2.setTextSize(1, 14.0f);
        r1c.X(ud6Var2, p0c.t6, k0cVar);
        r1c.G(ud6Var2, i3, k0cVar);
        linearLayout.addView(ud6Var2, n6f.r(-1, -2, 7));
        addView(linearLayout, n6f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
