package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class ft9 extends TextView {
    public final nr2 a;

    public ft9(Context context, z6c z6cVar) {
        super(context);
        int i = d7c.s8;
        int u0 = d7c.u0(i, z6cVar);
        f8c.X(this, i, z6cVar);
        k3a X = d7c.X(d7c.q1(0.08f, u0), d7c.q1(0.15f, u0), cn.M(13.0f), cn.M(13.0f));
        b8c K = f8c.K(0.08f, i);
        b8c K2 = f8c.K(0.15f, i);
        setBackground(X);
        f8c.j(this, X, K, K2, z6cVar);
        setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
        setGravity(17);
        setTypeface(cn.o());
        slf.a(this);
        nr2 nr2Var = new nr2(2131230877, 0);
        this.a = nr2Var;
        nr2Var.K = 0.8f;
        nr2Var.r = 0.0f;
        nr2Var.s = cn.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.nt9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft9.setSorting(nt9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
