package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class m41 extends j31 {
    public final ie0 a;
    public final kd6 b;
    public final kd6 c;
    public final LinearLayout d;

    public m41(wie wieVar, Context context, boolean z) {
        super(context, wieVar);
        ik ikVar;
        ie0 ie0Var = new ie0(context, false);
        this.a = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(18.0f));
        addView(ie0Var, nqh.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            ikVar = new ik(context, null, (byte) 3);
            this.b = ikVar;
            yv7.i(ikVar);
            ikVar.setTypeface(Typeface.SANS_SERIF);
            ikVar.setTextSize(1, 15.0f);
            ikVar.setEllipsize(TextUtils.TruncateAt.END);
            ikVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            ikVar.setGravity(ki6.a0 ? 5 : 3);
            addView(ikVar, nqh.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, nqh.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            ik ikVar2 = new ik(context, null, (byte) 4);
            this.b = ikVar2;
            yv7.i(ikVar2);
            Typeface typeface = Typeface.SANS_SERIF;
            ikVar2.setTypeface(typeface);
            ikVar2.setTextSize(1, 14.0f);
            ikVar2.setTypeface(nm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            ikVar2.setEllipsize(truncateAt);
            ikVar2.setMaxLines(1);
            linearLayout.addView(ikVar2);
            kd6 kd6Var = new kd6(context, null);
            this.c = kd6Var;
            kd6Var.setTypeface(typeface);
            kd6Var.setTextSize(1, 12.0f);
            kd6Var.setEllipsize(truncateAt);
            kd6Var.setSingleLine(false);
            kd6Var.setMaxLines(3);
            cke.G(kd6Var, aje.pj, wieVar);
            linearLayout.addView(kd6Var, nqh.t(-2, -2, 0, 0, 0, 0, 0));
            ikVar = ikVar2;
        }
        cke.G(ikVar, aje.pj, wieVar);
        setTextColor(getThemedColor(aje.qj));
        setBackground(getThemedColor(aje.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        kd6 kd6Var = this.c;
        if (kd6Var != null) {
            kd6Var.setTextColor(i);
        }
    }
}
