package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final jb9 a;
    public final id6 b;
    public final id6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, cyb cybVar) {
        super(context, cybVar);
        int i = gyb.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(gyb.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, l3f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = gyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.X(id6Var, i, cybVar);
        id6Var.setTextSize(1, 14.0f);
        id6Var.setTypeface(bm.o());
        linearLayout.addView(id6Var);
        id6 id6Var2 = new id6(context, null);
        this.c = id6Var2;
        id6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.X(id6Var2, i, cybVar);
        izb.G(id6Var2, i2, cybVar);
        id6Var2.setTypeface(Typeface.SANS_SERIF);
        id6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(id6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        jb9 jb9Var = this.a;
        jb9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            jb9Var.h(this.e, str);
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
