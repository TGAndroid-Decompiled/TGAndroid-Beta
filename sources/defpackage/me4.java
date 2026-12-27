package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class me4 extends LinearLayout {
    public final ImageView a;
    public final pj6 b;
    public final pj6 c;

    public me4(int i, krd krdVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = an.M(f);
        int M2 = an.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, an.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = ord.A6;
        qsd.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setTypeface(an.o());
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i2, krdVar);
        int i3 = ord.Rc;
        qsd.G(pj6Var, i3, krdVar);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 7, 0, 0, 0, 3));
        pj6 pj6Var2 = new pj6(context, null);
        this.c = pj6Var2;
        pj6Var2.setTextSize(1, 14.0f);
        qsd.X(pj6Var2, ord.t6, krdVar);
        qsd.G(pj6Var2, i3, krdVar);
        linearLayout.addView(pj6Var2, tzg.r(-1, -2, 7));
        addView(linearLayout, tzg.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
