package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final la9 a;
    public final ic6 b;
    public final ic6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i = nwb.wj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(nwb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, k1f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = nwb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.X(ic6Var, i, iwbVar);
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setTypeface(bm.o());
        linearLayout.addView(ic6Var);
        ic6 ic6Var2 = new ic6(context, null);
        this.c = ic6Var2;
        ic6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.X(ic6Var2, i, iwbVar);
        lxb.G(ic6Var2, i2, iwbVar);
        ic6Var2.setTypeface(Typeface.SANS_SERIF);
        ic6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ic6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        la9 la9Var = this.a;
        la9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            la9Var.h(this.e, str);
        }
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
