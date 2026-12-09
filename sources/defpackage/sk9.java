package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class sk9 extends TextView {
    public final wo2 a;

    public sk9(Context context, iwb iwbVar) {
        super(context);
        int i = nwb.y8;
        int w0 = nwb.w0(i, iwbVar);
        lxb.X(this, i, iwbVar);
        pg0 Z = nwb.Z(nwb.r1(0.08f, w0), nwb.r1(0.15f, w0), bm.M(13.0f), bm.M(13.0f));
        hxb K = lxb.K(0.08f, i);
        hxb K2 = lxb.K(0.15f, i);
        setBackground(Z);
        lxb.j(this, Z, K, K2, iwbVar);
        setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
        setGravity(17);
        setTypeface(bm.o());
        w7f.a(this);
        wo2 wo2Var = new wo2(2131230876, 0);
        this.a = wo2Var;
        wo2Var.H = 0.8f;
        wo2Var.r = 0.0f;
        wo2Var.s = bm.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.zk9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk9.setSorting(zk9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
