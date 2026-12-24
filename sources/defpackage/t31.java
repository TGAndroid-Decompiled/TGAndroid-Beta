package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class t31 extends w21 {
    public final ImageView a;
    public final ud6 b;

    public t31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i = p0c.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n6f.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setDisablePaddingsOffsetY(true);
        ud6Var.setSingleLine();
        r1c.X(ud6Var, i, k0cVar);
        ud6Var.setTypeface(Typeface.SANS_SERIF);
        ud6Var.setTextSize(1, 15.0f);
        addView(ud6Var, n6f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
