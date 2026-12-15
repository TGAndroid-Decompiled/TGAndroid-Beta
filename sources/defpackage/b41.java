package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final hb9 a;
    public final gd6 b;
    public final gd6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, ayb aybVar) {
        super(context, aybVar);
        int i = eyb.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(eyb.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, j3f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = eyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.X(gd6Var, i, aybVar);
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setTypeface(bm.o());
        linearLayout.addView(gd6Var);
        gd6 gd6Var2 = new gd6(context, null);
        this.c = gd6Var2;
        gd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.X(gd6Var2, i, aybVar);
        gzb.G(gd6Var2, i2, aybVar);
        gd6Var2.setTypeface(Typeface.SANS_SERIF);
        gd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(gd6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        hb9 hb9Var = this.a;
        hb9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            hb9Var.h(this.e, str);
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
