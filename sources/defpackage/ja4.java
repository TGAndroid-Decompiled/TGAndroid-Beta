package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class ja4 extends LinearLayout {
    public final ImageView a;
    public final id6 b;
    public final id6 c;

    public ja4(int i, cyb cybVar, Context context) {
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
        int i2 = gyb.A6;
        izb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setTypeface(bm.o());
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, i2, cybVar);
        int i3 = gyb.Rc;
        izb.G(id6Var, i3, cybVar);
        linearLayout.addView(id6Var, l3f.t(-1, -2, 7, 0, 0, 0, 3));
        id6 id6Var2 = new id6(context, null);
        this.c = id6Var2;
        id6Var2.setTextSize(1, 14.0f);
        izb.X(id6Var2, gyb.t6, cybVar);
        izb.G(id6Var2, i3, cybVar);
        linearLayout.addView(id6Var2, l3f.r(-1, -2, 7));
        addView(linearLayout, l3f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
