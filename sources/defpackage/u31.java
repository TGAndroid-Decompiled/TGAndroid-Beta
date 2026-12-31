package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class u31 extends y21 {
    public final ImageView a;
    public final aa6 b;

    public u31(Context context, wue wueVar) {
        super(context, wueVar);
        int i = ave.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setDisablePaddingsOffsetY(true);
        aa6Var.setSingleLine();
        bwe.X(aa6Var, i, wueVar);
        aa6Var.setTypeface(Typeface.SANS_SERIF);
        aa6Var.setTextSize(1, 15.0f);
        addView(aa6Var, g2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
