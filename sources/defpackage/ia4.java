package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class ia4 extends LinearLayout {
    public final ImageView a;
    public final fd6 b;
    public final fd6 c;

    public ia4(int i, yxb yxbVar, Context context) {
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
        int i2 = cyb.A6;
        ezb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setTypeface(bm.o());
        fd6Var.setTextSize(1, 14.0f);
        ezb.X(fd6Var, i2, yxbVar);
        int i3 = cyb.Rc;
        ezb.G(fd6Var, i3, yxbVar);
        linearLayout.addView(fd6Var, h3f.t(-1, -2, 7, 0, 0, 0, 3));
        fd6 fd6Var2 = new fd6(context, null);
        this.c = fd6Var2;
        fd6Var2.setTextSize(1, 14.0f);
        ezb.X(fd6Var2, cyb.t6, yxbVar);
        ezb.G(fd6Var2, i3, yxbVar);
        linearLayout.addView(fd6Var2, h3f.r(-1, -2, 7));
        addView(linearLayout, h3f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
