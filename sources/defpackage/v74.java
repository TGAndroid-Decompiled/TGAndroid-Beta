package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class v74 extends LinearLayout {
    public final ImageView a;
    public final v86 b;
    public final v86 c;

    public v74(int i, trb trbVar, Context context) {
        super(context);
        float f;
        float f2;
        setOrientation(0);
        if (i == 1) {
            f = 11.0f;
        } else {
            f = 32.0f;
        }
        int M = hl.M(f);
        int M2 = hl.M(i == 1 ? 11.0f : 32.0f);
        if (i == 1) {
            f2 = 8.0f;
        } else {
            f2 = 12.0f;
        }
        setPadding(M, 0, M2, hl.M(f2));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = xrb.G6;
        vsb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setTypeface(hl.o());
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, i2, trbVar);
        int i3 = xrb.Xc;
        vsb.G(v86Var, i3, trbVar);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 7, 0, 0, 0, 3));
        v86 v86Var2 = new v86(context, null);
        this.c = v86Var2;
        v86Var2.setTextSize(1, 14.0f);
        vsb.X(v86Var2, xrb.z6, trbVar);
        vsb.G(v86Var2, i3, trbVar);
        linearLayout.addView(v86Var2, rwe.r(-1, -2, 7));
        addView(linearLayout, rwe.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
