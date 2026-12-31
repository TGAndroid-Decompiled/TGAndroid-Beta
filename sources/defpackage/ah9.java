package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class ah9 extends TextView {
    public final fn2 a;

    public ah9(Context context, wue wueVar) {
        super(context);
        int i = ave.s8;
        int u0 = ave.u0(i, wueVar);
        bwe.X(this, i, wueVar);
        rq9 X = ave.X(ave.q1(0.08f, u0), ave.q1(0.15f, u0), pm.M(13.0f), pm.M(13.0f));
        xve K = bwe.K(0.08f, i);
        xve K2 = bwe.K(0.15f, i);
        setBackground(X);
        bwe.j(this, X, K, K2, wueVar);
        setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
        setGravity(17);
        setTypeface(pm.o());
        u8i.a(this);
        fn2 fn2Var = new fn2(2131230877, 0);
        this.a = fn2Var;
        fn2Var.K = 0.8f;
        fn2Var.r = 0.0f;
        fn2Var.s = pm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.jh9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah9.setSorting(jh9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
