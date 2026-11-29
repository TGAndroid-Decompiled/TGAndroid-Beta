package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class qf9 extends TextView {
    public final do2 a;
    public final int b;
    public final boolean c;

    public qf9(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            asb.X(this, brb.G6, wqbVar);
            setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = hm.L(40.0f);
        } else {
            int i = brb.y8;
            int v0 = brb.v0(i, wqbVar);
            asb.X(this, i, wqbVar);
            hg0 Z = brb.Z(brb.p1(0.08f, v0), brb.p1(0.15f, v0), hm.L(13.0f), hm.L(13.0f));
            wrb K = asb.K(0.08f, i);
            wrb K2 = asb.K(0.15f, i);
            setBackground(Z);
            asb.j(this, Z, K, K2, wqbVar);
            setPadding(hm.L(11.0f), 0, hm.L(11.0f), 0);
            this.b = hm.L(26.0f);
        }
        setGravity(17);
        setTypeface(hm.o());
        if (!z) {
            s1f.a(this);
        }
        do2 do2Var = new do2(2131230874, 0);
        this.a = do2Var;
        do2Var.H = 0.8f;
        do2Var.r = 0.0f;
        do2Var.s = hm.L(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setSorting(defpackage.xf9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf9.setSorting(xf9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
