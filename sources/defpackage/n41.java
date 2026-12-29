package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class n41 extends k31 {
    public final ie0 a;
    public final od6 b;
    public final od6 c;
    public final LinearLayout d;

    public n41(ule uleVar, Context context, boolean z) {
        super(context, uleVar);
        ik ikVar;
        ie0 ie0Var = new ie0(context, false);
        this.a = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(18.0f));
        addView(ie0Var, euh.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            ikVar = new ik(context, null, (byte) 3);
            this.b = ikVar;
            ex7.i(ikVar);
            ikVar.setTypeface(Typeface.SANS_SERIF);
            ikVar.setTextSize(1, 15.0f);
            ikVar.setEllipsize(TextUtils.TruncateAt.END);
            ikVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
            ikVar.setGravity(fj6.a0 ? 5 : 3);
            addView(ikVar, euh.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, euh.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            ik ikVar2 = new ik(context, null, (byte) 4);
            this.b = ikVar2;
            ex7.i(ikVar2);
            Typeface typeface = Typeface.SANS_SERIF;
            ikVar2.setTypeface(typeface);
            ikVar2.setTextSize(1, 14.0f);
            ikVar2.setTypeface(nm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            ikVar2.setEllipsize(truncateAt);
            ikVar2.setMaxLines(1);
            linearLayout.addView(ikVar2);
            od6 od6Var = new od6(context, null);
            this.c = od6Var;
            od6Var.setTypeface(typeface);
            od6Var.setTextSize(1, 12.0f);
            od6Var.setEllipsize(truncateAt);
            od6Var.setSingleLine(false);
            od6Var.setMaxLines(3);
            ane.G(od6Var, yle.pj, uleVar);
            linearLayout.addView(od6Var, euh.t(-2, -2, 0, 0, 0, 0, 0));
            ikVar = ikVar2;
        }
        ane.G(ikVar, yle.pj, uleVar);
        setTextColor(getThemedColor(yle.qj));
        setBackground(getThemedColor(yle.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        od6 od6Var = this.c;
        if (od6Var != null) {
            od6Var.setTextColor(i);
        }
    }
}
