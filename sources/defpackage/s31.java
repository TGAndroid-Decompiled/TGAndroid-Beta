package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class s31 extends q21 {
    public final t49 a;
    public final n86 b;
    public final n86 c;
    public final LinearLayout d;
    public final int e;

    public s31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i = brb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(brb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, dve.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = brb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.X(n86Var, i, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setTypeface(hm.o());
        linearLayout.addView(n86Var);
        n86 n86Var2 = new n86(context, null);
        this.c = n86Var2;
        n86Var2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        asb.X(n86Var2, i, wqbVar);
        asb.G(n86Var2, i2, wqbVar);
        n86Var2.setTypeface(Typeface.SANS_SERIF);
        n86Var2.setTextSize(1, 13.0f);
        linearLayout.addView(n86Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        t49 t49Var = this.a;
        t49Var.f(i, i2, i3, null);
        for (String str : strArr) {
            t49Var.h(this.e, str);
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
