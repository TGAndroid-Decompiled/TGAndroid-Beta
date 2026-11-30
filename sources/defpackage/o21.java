package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class o21 extends r11 {
    public final ImageView a;
    public final s76 b;

    public o21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i = pqb.yj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        nrb.s(imageView, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setDisablePaddingsOffsetY(true);
        s76Var.setSingleLine();
        nrb.X(s76Var, i, kqbVar);
        s76Var.setTypeface(Typeface.SANS_SERIF);
        s76Var.setTextSize(1, 15.0f);
        addView(s76Var, que.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
