package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class n84 extends LinearLayout {
    public final ImageView a;
    public final n86 b;
    public final n86 c;

    public n84(int i, wqb wqbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int L = hm.L(f);
        int L2 = hm.L(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(L, 0, L2, hm.L(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = brb.G6;
        asb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setTypeface(hm.o());
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, i2, wqbVar);
        int i3 = brb.Xc;
        asb.G(n86Var, i3, wqbVar);
        linearLayout.addView(n86Var, dve.t(-1, -2, 7, 0, 0, 0, 3));
        n86 n86Var2 = new n86(context, null);
        this.c = n86Var2;
        n86Var2.setTextSize(1, 14.0f);
        asb.X(n86Var2, brb.z6, wqbVar);
        asb.G(n86Var2, i3, wqbVar);
        linearLayout.addView(n86Var2, dve.r(-1, -2, 7));
        addView(linearLayout, dve.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
