package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t74 extends LinearLayout {
    public final ImageView a;
    public final s76 b;
    public final s76 c;

    public t74(int i, kqb kqbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = gl.M(f);
        int M2 = gl.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, gl.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = pqb.G6;
        nrb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setTypeface(gl.o());
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, i2, kqbVar);
        int i3 = pqb.Xc;
        nrb.G(s76Var, i3, kqbVar);
        linearLayout.addView(s76Var, que.t(-1, -2, 7, 0, 0, 0, 3));
        s76 s76Var2 = new s76(context, null);
        this.c = s76Var2;
        s76Var2.setTextSize(1, 14.0f);
        nrb.X(s76Var2, pqb.z6, kqbVar);
        nrb.G(s76Var2, i3, kqbVar);
        linearLayout.addView(s76Var2, que.r(-1, -2, 7));
        addView(linearLayout, que.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
