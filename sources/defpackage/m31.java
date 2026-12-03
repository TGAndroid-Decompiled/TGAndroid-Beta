package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class m31 extends p21 {
    public final ImageView a;
    public final oa6 b;

    public m31(Context context, stb stbVar) {
        super(context, stbVar);
        int i = wtb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        uub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setDisablePaddingsOffsetY(true);
        oa6Var.setSingleLine();
        uub.X(oa6Var, i, stbVar);
        oa6Var.setTypeface(Typeface.SANS_SERIF);
        oa6Var.setTextSize(1, 15.0f);
        addView(oa6Var, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
