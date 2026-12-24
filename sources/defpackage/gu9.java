package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class gu9 extends TextView {
    public final pr2 a;

    public gu9(Context context, h8c h8cVar) {
        super(context);
        int i = l8c.s8;
        int u0 = l8c.u0(i, h8cVar);
        n9c.X(this, i, h8cVar);
        l4a X = l8c.X(l8c.q1(0.08f, u0), l8c.q1(0.15f, u0), cn.M(13.0f), cn.M(13.0f));
        j9c K = n9c.K(0.08f, i);
        j9c K2 = n9c.K(0.15f, i);
        setBackground(X);
        n9c.j(this, X, K, K2, h8cVar);
        setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
        setGravity(17);
        setTypeface(cn.o());
        anf.a(this);
        pr2 pr2Var = new pr2(2131230877, 0);
        this.a = pr2Var;
        pr2Var.K = 0.8f;
        pr2Var.r = 0.0f;
        pr2Var.s = cn.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.ou9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu9.setSorting(ou9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
