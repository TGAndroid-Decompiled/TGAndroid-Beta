package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t51 extends r41 {
    public final yj9 a;
    public final vj6 b;
    public final vj6 c;
    public final LinearLayout d;
    public final int e;

    public t51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i = l8c.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(l8c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, mgf.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = l8c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.X(vj6Var, i, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setTypeface(cn.o());
        linearLayout.addView(vj6Var);
        vj6 vj6Var2 = new vj6(context, null);
        this.c = vj6Var2;
        vj6Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        n9c.X(vj6Var2, i, h8cVar);
        n9c.G(vj6Var2, i2, h8cVar);
        vj6Var2.setTypeface(Typeface.SANS_SERIF);
        vj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(vj6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        yj9 yj9Var = this.a;
        yj9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            yj9Var.h(this.e, str);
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
