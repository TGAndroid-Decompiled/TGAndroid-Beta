package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class k41 extends j31 {
    public final sa9 a;
    public final kd6 b;
    public final kd6 c;
    public final LinearLayout d;
    public final int e;

    public k41(Context context, wie wieVar) {
        super(context, wieVar);
        int i = aje.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(aje.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, nqh.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = aje.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.X(kd6Var, i, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setTypeface(nm.o());
        linearLayout.addView(kd6Var);
        kd6 kd6Var2 = new kd6(context, null);
        this.c = kd6Var2;
        kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        cke.X(kd6Var2, i, wieVar);
        cke.G(kd6Var2, i2, wieVar);
        kd6Var2.setTypeface(Typeface.SANS_SERIF);
        kd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(kd6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        sa9 sa9Var = this.a;
        sa9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            sa9Var.h(this.e, str);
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
