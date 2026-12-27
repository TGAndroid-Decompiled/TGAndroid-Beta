package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class n51 extends l41 {
    public final tj9 a;
    public final pj6 b;
    public final pj6 c;
    public final LinearLayout d;
    public final int e;

    public n51(Context context, krd krdVar) {
        super(context, krdVar);
        int i = ord.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(ord.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, tzg.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = ord.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.X(pj6Var, i, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setTypeface(an.o());
        linearLayout.addView(pj6Var);
        pj6 pj6Var2 = new pj6(context, null);
        this.c = pj6Var2;
        pj6Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        qsd.X(pj6Var2, i, krdVar);
        qsd.G(pj6Var2, i2, krdVar);
        pj6Var2.setTypeface(Typeface.SANS_SERIF);
        pj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(pj6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        tj9 tj9Var = this.a;
        tj9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            tj9Var.h(this.e, str);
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
