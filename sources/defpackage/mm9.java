package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class mm9 extends TextView {
    public final to2 a;

    public mm9(Context context, ule uleVar) {
        super(context);
        int i = yle.s8;
        int u0 = yle.u0(i, uleVar);
        ane.X(this, i, uleVar);
        qw9 X = yle.X(yle.q1(0.08f, u0), yle.q1(0.15f, u0), nm.M(13.0f), nm.M(13.0f));
        wme K = ane.K(0.08f, i);
        wme K2 = ane.K(0.15f, i);
        setBackground(X);
        ane.j(this, X, K, K2, uleVar);
        setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
        setGravity(17);
        setTypeface(nm.o());
        u0i.a(this);
        to2 to2Var = new to2(2131230877, 0);
        this.a = to2Var;
        to2Var.K = 0.8f;
        to2Var.r = 0.0f;
        to2Var.s = nm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.wm9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm9.setSorting(wm9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
