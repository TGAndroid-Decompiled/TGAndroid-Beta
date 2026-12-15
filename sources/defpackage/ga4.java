package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class ga4 extends LinearLayout {
    public final ImageView a;
    public final dd6 b;
    public final dd6 c;

    public ga4(int i, rxb rxbVar, Context context) {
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
        int i2 = vxb.A6;
        xyb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setTypeface(bm.o());
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, i2, rxbVar);
        int i3 = vxb.Rc;
        xyb.G(dd6Var, i3, rxbVar);
        linearLayout.addView(dd6Var, x2f.t(-1, -2, 7, 0, 0, 0, 3));
        dd6 dd6Var2 = new dd6(context, null);
        this.c = dd6Var2;
        dd6Var2.setTextSize(1, 14.0f);
        xyb.X(dd6Var2, vxb.t6, rxbVar);
        xyb.G(dd6Var2, i3, rxbVar);
        linearLayout.addView(dd6Var2, x2f.r(-1, -2, 7));
        addView(linearLayout, x2f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
