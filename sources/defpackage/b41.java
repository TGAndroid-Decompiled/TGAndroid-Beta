package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final gb9 a;
    public final fd6 b;
    public final fd6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i = cyb.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(cyb.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, h3f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = cyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        ezb.X(fd6Var, i, yxbVar);
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setTypeface(bm.o());
        linearLayout.addView(fd6Var);
        fd6 fd6Var2 = new fd6(context, null);
        this.c = fd6Var2;
        fd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        ezb.X(fd6Var2, i, yxbVar);
        ezb.G(fd6Var2, i2, yxbVar);
        fd6Var2.setTypeface(Typeface.SANS_SERIF);
        fd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(fd6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        gb9 gb9Var = this.a;
        gb9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            gb9Var.h(this.e, str);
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
