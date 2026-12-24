package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class mn9 extends TextView {
    public final gp2 a;

    public mn9(Context context, k0c k0cVar) {
        super(context);
        int i = p0c.s8;
        int u0 = p0c.u0(i, k0cVar);
        r1c.X(this, i, k0cVar);
        tx9 X = p0c.X(p0c.p1(0.08f, u0), p0c.p1(0.15f, u0), bm.M(13.0f), bm.M(13.0f));
        n1c K = r1c.K(0.08f, i);
        n1c K2 = r1c.K(0.15f, i);
        setBackground(X);
        r1c.j(this, X, K, K2, k0cVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        cdf.a(this);
        gp2 gp2Var = new gp2(2131230876, 0);
        this.a = gp2Var;
        gp2Var.H = 0.8f;
        gp2Var.r = 0.0f;
        gp2Var.s = bm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.vn9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn9.setSorting(vn9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
