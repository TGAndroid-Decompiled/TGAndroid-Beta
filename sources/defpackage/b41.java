package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final ca9 a;
    public final hc6 b;
    public final hc6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i = jwb.wj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(jwb.uj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, b1f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = jwb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.X(hc6Var, i, ewbVar);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setTypeface(am.o());
        linearLayout.addView(hc6Var);
        hc6 hc6Var2 = new hc6(context, null);
        this.c = hc6Var2;
        hc6Var2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.X(hc6Var2, i, ewbVar);
        hxb.G(hc6Var2, i2, ewbVar);
        hc6Var2.setTypeface(Typeface.SANS_SERIF);
        hc6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(hc6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ca9 ca9Var = this.a;
        ca9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ca9Var.h(this.e, str);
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
