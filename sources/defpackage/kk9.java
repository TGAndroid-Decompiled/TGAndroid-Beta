package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class kk9 extends TextView {
    public final wo2 a;

    public kk9(Context context, ewb ewbVar) {
        super(context);
        int i = jwb.y8;
        int w0 = jwb.w0(i, ewbVar);
        hxb.X(this, i, ewbVar);
        pg0 Z = jwb.Z(jwb.r1(0.08f, w0), jwb.r1(0.15f, w0), am.M(13.0f), am.M(13.0f));
        dxb K = hxb.K(0.08f, i);
        dxb K2 = hxb.K(0.15f, i);
        setBackground(Z);
        hxb.j(this, Z, K, K2, ewbVar);
        setPadding(am.M(11.0f), 0, am.M(11.0f), 0);
        setGravity(17);
        setTypeface(am.o());
        n7f.a(this);
        wo2 wo2Var = new wo2(2131230876, 0);
        this.a = wo2Var;
        wo2Var.H = 0.8f;
        wo2Var.r = 0.0f;
        wo2Var.s = am.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.rk9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk9.setSorting(rk9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
