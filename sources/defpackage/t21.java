package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t21 extends r11 {
    public final m49 a;
    public final s76 b;
    public final s76 c;
    public final LinearLayout d;
    public final int e;

    public t21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i = pqb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(pqb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, que.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = pqb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, que.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.X(s76Var, i, kqbVar);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setTypeface(gl.o());
        linearLayout.addView(s76Var);
        s76 s76Var2 = new s76(context, null);
        this.c = s76Var2;
        s76Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        nrb.X(s76Var2, i, kqbVar);
        nrb.G(s76Var2, i2, kqbVar);
        s76Var2.setTypeface(Typeface.SANS_SERIF);
        s76Var2.setTextSize(1, 13.0f);
        linearLayout.addView(s76Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        m49 m49Var = this.a;
        m49Var.f(i, i2, i3, null);
        for (String str : strArr) {
            m49Var.h(this.e, str);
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
