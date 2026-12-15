package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class sl9 extends TextView {
    public final ip2 a;

    public sl9(Context context, cyb cybVar) {
        super(context);
        int i = gyb.s8;
        int u0 = gyb.u0(i, cybVar);
        izb.X(this, i, cybVar);
        zv9 W = gyb.W(gyb.p1(0.08f, u0), gyb.p1(0.15f, u0), bm.M(13.0f), bm.M(13.0f));
        ezb K = izb.K(0.08f, i);
        ezb K2 = izb.K(0.15f, i);
        setBackground(W);
        izb.j(this, W, K, K2, cybVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        v9f.a(this);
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

    public void setSorting(defpackage.zl9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl9.setSorting(zl9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
