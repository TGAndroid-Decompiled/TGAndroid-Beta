package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class ql9 extends TextView {
    public final ip2 a;

    public ql9(Context context, ayb aybVar) {
        super(context);
        int i = eyb.s8;
        int u0 = eyb.u0(i, aybVar);
        gzb.X(this, i, aybVar);
        xv9 W = eyb.W(eyb.p1(0.08f, u0), eyb.p1(0.15f, u0), bm.M(13.0f), bm.M(13.0f));
        czb K = gzb.K(0.08f, i);
        czb K2 = gzb.K(0.15f, i);
        setBackground(W);
        gzb.j(this, W, K, K2, aybVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        t9f.a(this);
        ip2 ip2Var = new ip2(2131230876, 0);
        this.a = ip2Var;
        ip2Var.H = 0.8f;
        ip2Var.r = 0.0f;
        ip2Var.s = bm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.xl9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql9.setSorting(xl9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
