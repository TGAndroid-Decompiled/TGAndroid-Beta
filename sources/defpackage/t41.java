package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t41 extends r31 {
    public final ei9 a;
    public final mi6 b;
    public final mi6 c;
    public final LinearLayout d;
    public final int e;

    public t41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        int i = j6c.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(j6c.oj));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, zdf.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = j6c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.X(mi6Var, i, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setTypeface(cm.o());
        linearLayout.addView(mi6Var);
        mi6 mi6Var2 = new mi6(context, null);
        this.c = mi6Var2;
        mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.X(mi6Var2, i, f6cVar);
        m7c.G(mi6Var2, i2, f6cVar);
        mi6Var2.setTypeface(Typeface.SANS_SERIF);
        mi6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(mi6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ei9 ei9Var = this.a;
        ei9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ei9Var.h(this.e, str);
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
