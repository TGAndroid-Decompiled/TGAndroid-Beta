package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class s94 extends LinearLayout {
    public final ImageView a;
    public final hc6 b;
    public final hc6 c;

    public s94(int i, ewb ewbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = am.M(f);
        int M2 = am.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, am.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = jwb.G6;
        hxb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setTypeface(am.o());
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, i2, ewbVar);
        int i3 = jwb.Xc;
        hxb.G(hc6Var, i3, ewbVar);
        linearLayout.addView(hc6Var, b1f.t(-1, -2, 7, 0, 0, 0, 3));
        hc6 hc6Var2 = new hc6(context, null);
        this.c = hc6Var2;
        hc6Var2.setTextSize(1, 14.0f);
        hxb.X(hc6Var2, jwb.z6, ewbVar);
        hxb.G(hc6Var2, i3, ewbVar);
        linearLayout.addView(hc6Var2, b1f.r(-1, -2, 7));
        addView(linearLayout, b1f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
