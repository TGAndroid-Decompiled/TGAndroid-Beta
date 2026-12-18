package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class ps9 extends TextView {
    public final mq2 a;

    public ps9(Context context, f6c f6cVar) {
        super(context);
        int i = j6c.s8;
        int u0 = j6c.u0(i, f6cVar);
        m7c.X(this, i, f6cVar);
        w2a W = j6c.W(j6c.p1(0.08f, u0), j6c.p1(0.15f, u0), cm.M(13.0f), cm.M(13.0f));
        i7c K = m7c.K(0.08f, i);
        i7c K2 = m7c.K(0.15f, i);
        setBackground(W);
        m7c.j(this, W, K, K2, f6cVar);
        setPadding(cm.M(11.0f), 0, cm.M(11.0f), 0);
        setGravity(17);
        setTypeface(cm.o());
        nkf.a(this);
        mq2 mq2Var = new mq2(2131230876, 0);
        this.a = mq2Var;
        mq2Var.K = 0.8f;
        mq2Var.r = 0.0f;
        mq2Var.s = cm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.xs9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps9.setSorting(xs9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
