package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class g31 extends c21 {
    public final tc0 a;
    public final t96 b;
    public final t96 c;
    public final LinearLayout d;

    public g31(ysb ysbVar, Context context, boolean z) {
        super(context, ysbVar);
        n21 n21Var;
        tc0 tc0Var = new tc0(context, false);
        this.a = tc0Var;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(18.0f));
        addView(tc0Var, uxe.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            n21Var = new n21(context, null, (byte) 1);
            this.b = n21Var;
            nr7.i(n21Var);
            n21Var.setTypeface(Typeface.SANS_SERIF);
            n21Var.setTextSize(1, 15.0f);
            n21Var.setEllipsize(TextUtils.TruncateAt.END);
            n21Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            n21Var.setGravity(ve6.a0 ? 5 : 3);
            addView(n21Var, uxe.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, uxe.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            n21 n21Var2 = new n21(context, null, (byte) 2);
            this.b = n21Var2;
            nr7.i(n21Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            n21Var2.setTypeface(typeface);
            n21Var2.setTextSize(1, 14.0f);
            n21Var2.setTypeface(gl.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            n21Var2.setEllipsize(truncateAt);
            n21Var2.setMaxLines(1);
            linearLayout.addView(n21Var2);
            t96 t96Var = new t96(context, null);
            this.c = t96Var;
            t96Var.setTypeface(typeface);
            t96Var.setTextSize(1, 12.0f);
            t96Var.setEllipsize(truncateAt);
            t96Var.setSingleLine(false);
            t96Var.setMaxLines(3);
            aub.G(t96Var, ctb.xj, ysbVar);
            linearLayout.addView(t96Var, uxe.t(-2, -2, 0, 0, 0, 0, 0));
            n21Var = n21Var2;
        }
        aub.G(n21Var, ctb.xj, ysbVar);
        setTextColor(getThemedColor(ctb.yj));
        setBackground(getThemedColor(ctb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        t96 t96Var = this.c;
        if (t96Var != null) {
            t96Var.setTextColor(i);
        }
    }
}
