package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class r51 extends p41 {
    public final yi9 a;
    public final tj6 b;
    public final tj6 c;
    public final LinearLayout d;
    public final int e;

    public r51(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i = d7c.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(d7c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, eff.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = d7c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        tj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        f8c.X(tj6Var, i, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setTypeface(cn.o());
        linearLayout.addView(tj6Var);
        tj6 tj6Var2 = new tj6(context, null);
        this.c = tj6Var2;
        tj6Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        f8c.X(tj6Var2, i, z6cVar);
        f8c.G(tj6Var2, i2, z6cVar);
        tj6Var2.setTypeface(Typeface.SANS_SERIF);
        tj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(tj6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        yi9 yi9Var = this.a;
        yi9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            yi9Var.h(this.e, str);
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
