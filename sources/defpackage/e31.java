package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class e31 extends c21 {
    public final u69 a;
    public final t96 b;
    public final t96 c;
    public final LinearLayout d;
    public final int e;

    public e31(Context context, ysb ysbVar) {
        super(context, ysbVar);
        int i = ctb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(ctb.wj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, uxe.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = ctb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        aub.X(t96Var, i, ysbVar);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTypeface(gl.o());
        linearLayout.addView(t96Var);
        t96 t96Var2 = new t96(context, null);
        this.c = t96Var2;
        t96Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        aub.X(t96Var2, i, ysbVar);
        aub.G(t96Var2, i2, ysbVar);
        t96Var2.setTypeface(Typeface.SANS_SERIF);
        t96Var2.setTextSize(1, 13.0f);
        linearLayout.addView(t96Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        u69 u69Var = this.a;
        u69Var.f(i, i2, i3, null);
        for (String str : strArr) {
            u69Var.h(this.e, str);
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
