package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class te4 extends LinearLayout {
    public final ImageView a;
    public final vj6 b;
    public final vj6 c;

    public te4(int i, h8c h8cVar, Context context) {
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
        int i2 = l8c.A6;
        n9c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setTypeface(cn.o());
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, i2, h8cVar);
        int i3 = l8c.Rc;
        n9c.G(vj6Var, i3, h8cVar);
        linearLayout.addView(vj6Var, mgf.t(-1, -2, 7, 0, 0, 0, 3));
        vj6 vj6Var2 = new vj6(context, null);
        this.c = vj6Var2;
        vj6Var2.setTextSize(1, 14.0f);
        n9c.X(vj6Var2, l8c.t6, h8cVar);
        n9c.G(vj6Var2, i3, h8cVar);
        linearLayout.addView(vj6Var2, mgf.r(-1, -2, 7));
        addView(linearLayout, mgf.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
