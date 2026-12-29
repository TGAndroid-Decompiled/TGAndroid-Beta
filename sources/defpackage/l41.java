package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class l41 extends k31 {
    public final lc9 a;
    public final od6 b;
    public final od6 c;
    public final LinearLayout d;
    public final int e;

    public l41(Context context, ule uleVar) {
        super(context, uleVar);
        int i = yle.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(yle.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, euh.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = yle.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.X(od6Var, i, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setTypeface(nm.o());
        linearLayout.addView(od6Var);
        od6 od6Var2 = new od6(context, null);
        this.c = od6Var2;
        od6Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ane.X(od6Var2, i, uleVar);
        ane.G(od6Var2, i2, uleVar);
        od6Var2.setTypeface(Typeface.SANS_SERIF);
        od6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(od6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        lc9 lc9Var = this.a;
        lc9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            lc9Var.h(this.e, str);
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
