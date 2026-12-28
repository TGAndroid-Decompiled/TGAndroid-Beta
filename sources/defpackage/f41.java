package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class f41 extends j31 {
    public final ImageView a;
    public final kd6 b;

    public f41(Context context, wie wieVar) {
        super(context, wieVar);
        int i = aje.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, nqh.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setDisablePaddingsOffsetY(true);
        kd6Var.setSingleLine();
        cke.X(kd6Var, i, wieVar);
        kd6Var.setTypeface(Typeface.SANS_SERIF);
        kd6Var.setTextSize(1, 15.0f);
        addView(kd6Var, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
