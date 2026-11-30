package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class v21 extends r11 {
    public final jc0 a;
    public final s76 b;
    public final s76 c;
    public final LinearLayout d;

    public v21(kqb kqbVar, Context context, boolean z) {
        super(context, kqbVar);
        c21 c21Var;
        jc0 jc0Var = new jc0(context, false);
        this.a = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(gl.M(18.0f));
        addView(jc0Var, que.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            c21Var = new c21(context, null, (byte) 1);
            this.b = c21Var;
            ep7.i(c21Var);
            c21Var.setTypeface(Typeface.SANS_SERIF);
            c21Var.setTextSize(1, 15.0f);
            c21Var.setEllipsize(TextUtils.TruncateAt.END);
            c21Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
            c21Var.setGravity(sc6.a0 ? 5 : 3);
            addView(c21Var, que.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, que.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            c21 c21Var2 = new c21(context, null, (byte) 2);
            this.b = c21Var2;
            ep7.i(c21Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            c21Var2.setTypeface(typeface);
            c21Var2.setTextSize(1, 14.0f);
            c21Var2.setTypeface(gl.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            c21Var2.setEllipsize(truncateAt);
            c21Var2.setMaxLines(1);
            linearLayout.addView(c21Var2);
            s76 s76Var = new s76(context, null);
            this.c = s76Var;
            s76Var.setTypeface(typeface);
            s76Var.setTextSize(1, 12.0f);
            s76Var.setEllipsize(truncateAt);
            s76Var.setSingleLine(false);
            s76Var.setMaxLines(3);
            nrb.G(s76Var, pqb.xj, kqbVar);
            linearLayout.addView(s76Var, que.t(-2, -2, 0, 0, 0, 0, 0));
            c21Var = c21Var2;
        }
        nrb.G(c21Var, pqb.xj, kqbVar);
        setTextColor(getThemedColor(pqb.yj));
        setBackground(getThemedColor(pqb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        s76 s76Var = this.c;
        if (s76Var != null) {
            s76Var.setTextColor(i);
        }
    }
}
