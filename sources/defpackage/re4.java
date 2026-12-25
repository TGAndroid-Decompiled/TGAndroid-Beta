package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class re4 extends LinearLayout {
    public final ImageView a;
    public final tj6 b;
    public final tj6 c;

    public re4(int i, z6c z6cVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = cn.M(f);
        int M2 = cn.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, cn.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = d7c.A6;
        f8c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        tj6Var.setTypeface(cn.o());
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, i2, z6cVar);
        int i3 = d7c.Rc;
        f8c.G(tj6Var, i3, z6cVar);
        linearLayout.addView(tj6Var, eff.t(-1, -2, 7, 0, 0, 0, 3));
        tj6 tj6Var2 = new tj6(context, null);
        this.c = tj6Var2;
        tj6Var2.setTextSize(1, 14.0f);
        f8c.X(tj6Var2, d7c.t6, z6cVar);
        f8c.G(tj6Var2, i3, z6cVar);
        linearLayout.addView(tj6Var2, eff.r(-1, -2, 7));
        addView(linearLayout, eff.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
