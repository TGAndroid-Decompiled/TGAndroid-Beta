package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class q31 extends o21 {
    public final o79 a;
    public final na6 b;
    public final na6 c;
    public final LinearLayout d;
    public final int e;

    public q31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = xtb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(xtb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, tye.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = xtb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.X(na6Var, i, stbVar);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setTypeface(ol.o());
        linearLayout.addView(na6Var);
        na6 na6Var2 = new na6(context, null);
        this.c = na6Var2;
        na6Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        vub.X(na6Var2, i, stbVar);
        vub.G(na6Var2, i2, stbVar);
        na6Var2.setTypeface(Typeface.SANS_SERIF);
        na6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(na6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        o79 o79Var = this.a;
        o79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            o79Var.h(this.e, str);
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
