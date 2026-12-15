package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class b41 extends z21 {
    public final db9 a;
    public final dd6 b;
    public final dd6 c;
    public final LinearLayout d;
    public final int e;

    public b41(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i = vxb.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(vxb.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, x2f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = vxb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.X(dd6Var, i, rxbVar);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setTypeface(bm.o());
        linearLayout.addView(dd6Var);
        dd6 dd6Var2 = new dd6(context, null);
        this.c = dd6Var2;
        dd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.X(dd6Var2, i, rxbVar);
        xyb.G(dd6Var2, i2, rxbVar);
        dd6Var2.setTypeface(Typeface.SANS_SERIF);
        dd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(dd6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        db9 db9Var = this.a;
        db9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            db9Var.h(this.e, str);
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
