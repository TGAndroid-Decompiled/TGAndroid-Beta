package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class l31 extends o21 {
    public final ImageView a;
    public final ma6 b;

    public l31(Context context, rtb rtbVar) {
        super(context, rtbVar);
        int i = wtb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        uub.s(imageView, i, rtbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setDisablePaddingsOffsetY(true);
        ma6Var.setSingleLine();
        uub.X(ma6Var, i, rtbVar);
        ma6Var.setTypeface(Typeface.SANS_SERIF);
        ma6Var.setTextSize(1, 15.0f);
        addView(ma6Var, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
