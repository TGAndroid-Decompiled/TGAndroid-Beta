package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class l94 extends LinearLayout {
    public final ImageView a;
    public final ma6 b;
    public final ma6 c;

    public l94(int i, rtb rtbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = ol.M(f);
        int M2 = ol.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, ol.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = wtb.G6;
        uub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setTypeface(ol.o());
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, i2, rtbVar);
        int i3 = wtb.Xc;
        uub.G(ma6Var, i3, rtbVar);
        linearLayout.addView(ma6Var, sye.t(-1, -2, 7, 0, 0, 0, 3));
        ma6 ma6Var2 = new ma6(context, null);
        this.c = ma6Var2;
        ma6Var2.setTextSize(1, 14.0f);
        uub.X(ma6Var2, wtb.z6, rtbVar);
        uub.G(ma6Var2, i3, rtbVar);
        linearLayout.addView(ma6Var2, sye.r(-1, -2, 7));
        addView(linearLayout, sye.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
