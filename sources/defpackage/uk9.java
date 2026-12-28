package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class uk9 extends TextView {
    public final so2 a;

    public uk9(Context context, wie wieVar) {
        super(context);
        int i = aje.s8;
        int u0 = aje.u0(i, wieVar);
        cke.X(this, i, wieVar);
        wu9 X = aje.X(aje.q1(0.08f, u0), aje.q1(0.15f, u0), nm.M(13.0f), nm.M(13.0f));
        yje K = cke.K(0.08f, i);
        yje K2 = cke.K(0.15f, i);
        setBackground(X);
        cke.j(this, X, K, K2, wieVar);
        setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
        setGravity(17);
        setTypeface(nm.o());
        cxh.a(this);
        so2 so2Var = new so2(2131230877, 0);
        this.a = so2Var;
        so2Var.K = 0.8f;
        so2Var.r = 0.0f;
        so2Var.s = nm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.cl9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk9.setSorting(cl9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
