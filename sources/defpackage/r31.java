package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class r31 extends p21 {
    public final o79 a;
    public final oa6 b;
    public final oa6 c;
    public final LinearLayout d;
    public final int e;

    public r31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = wtb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(wtb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, sye.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = wtb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.X(oa6Var, i, stbVar);
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setTypeface(pl.o());
        linearLayout.addView(oa6Var);
        oa6 oa6Var2 = new oa6(context, null);
        this.c = oa6Var2;
        oa6Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        uub.X(oa6Var2, i, stbVar);
        uub.G(oa6Var2, i2, stbVar);
        oa6Var2.setTypeface(Typeface.SANS_SERIF);
        oa6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(oa6Var2);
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
