package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class q31 extends o21 {
    public final n79 a;
    public final ma6 b;
    public final ma6 c;
    public final LinearLayout d;
    public final int e;

    public q31(Context context, rtb rtbVar) {
        super(context, rtbVar);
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
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        uub.X(ma6Var, i, rtbVar);
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setTypeface(ol.o());
        linearLayout.addView(ma6Var);
        ma6 ma6Var2 = new ma6(context, null);
        this.c = ma6Var2;
        ma6Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        uub.X(ma6Var2, i, rtbVar);
        uub.G(ma6Var2, i2, rtbVar);
        ma6Var2.setTypeface(Typeface.SANS_SERIF);
        ma6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ma6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        n79 n79Var = this.a;
        n79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            n79Var.h(this.e, str);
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
