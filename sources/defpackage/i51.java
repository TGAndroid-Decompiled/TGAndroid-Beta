package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class i51 extends l41 {
    public final ImageView a;
    public final pj6 b;

    public i51(Context context, krd krdVar) {
        super(context, krdVar);
        int i = ord.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setDisablePaddingsOffsetY(true);
        pj6Var.setSingleLine();
        qsd.X(pj6Var, i, krdVar);
        pj6Var.setTypeface(Typeface.SANS_SERIF);
        pj6Var.setTextSize(1, 15.0f);
        addView(pj6Var, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
