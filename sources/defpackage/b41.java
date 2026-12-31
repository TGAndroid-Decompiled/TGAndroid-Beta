package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class b41 extends y21 {
    public final de0 a;
    public final aa6 b;
    public final aa6 c;
    public final LinearLayout d;

    public b41(wue wueVar, Context context, boolean z) {
        super(context, wueVar);
        kk kkVar;
        de0 de0Var = new de0(context, false);
        this.a = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(pm.M(18.0f));
        addView(de0Var, g2i.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            kkVar = new kk(context, null, (byte) 3);
            this.b = kkVar;
            ws7.i(kkVar);
            kkVar.setTypeface(Typeface.SANS_SERIF);
            kkVar.setTextSize(1, 15.0f);
            kkVar.setEllipsize(TextUtils.TruncateAt.END);
            kkVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            kkVar.setGravity(rf6.a0 ? 5 : 3);
            addView(kkVar, g2i.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, g2i.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            kk kkVar2 = new kk(context, null, (byte) 4);
            this.b = kkVar2;
            ws7.i(kkVar2);
            Typeface typeface = Typeface.SANS_SERIF;
            kkVar2.setTypeface(typeface);
            kkVar2.setTextSize(1, 14.0f);
            kkVar2.setTypeface(pm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            kkVar2.setEllipsize(truncateAt);
            kkVar2.setMaxLines(1);
            linearLayout.addView(kkVar2);
            aa6 aa6Var = new aa6(context, null);
            this.c = aa6Var;
            aa6Var.setTypeface(typeface);
            aa6Var.setTextSize(1, 12.0f);
            aa6Var.setEllipsize(truncateAt);
            aa6Var.setSingleLine(false);
            aa6Var.setMaxLines(3);
            bwe.G(aa6Var, ave.pj, wueVar);
            linearLayout.addView(aa6Var, g2i.t(-2, -2, 0, 0, 0, 0, 0));
            kkVar = kkVar2;
        }
        bwe.G(kkVar, ave.pj, wueVar);
        setTextColor(getThemedColor(ave.qj));
        setBackground(getThemedColor(ave.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        aa6 aa6Var = this.c;
        if (aa6Var != null) {
            aa6Var.setTextColor(i);
        }
    }
}
