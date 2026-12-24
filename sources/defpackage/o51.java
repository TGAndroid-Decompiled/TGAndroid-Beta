package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.widget.ImageView;
public class o51 extends r41 {
    public final ImageView a;
    public final vj6 b;

    public o51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i = l8c.qj;
        getThemedColor(i);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.i(24.0f, 24.0f, 8388627, 16.0f, 12.0f, 16.0f, 12.0f));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setDisablePaddingsOffsetY(true);
        vj6Var.setSingleLine();
        n9c.X(vj6Var, i, h8cVar);
        vj6Var.setTypeface(Typeface.SANS_SERIF);
        vj6Var.setTextSize(1, 15.0f);
        addView(vj6Var, mgf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
