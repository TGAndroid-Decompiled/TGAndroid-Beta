package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class hi9 extends TextView {
    public final mo2 a;
    public final int b;
    public final boolean c;

    public hi9(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            vub.X(this, xtb.G6, stbVar);
            setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = ol.M(40.0f);
        } else {
            int i = xtb.y8;
            int v0 = xtb.v0(i, stbVar);
            vub.X(this, i, stbVar);
            eg0 Z = xtb.Z(xtb.p1(0.08f, v0), xtb.p1(0.15f, v0), ol.M(13.0f), ol.M(13.0f));
            rub K = vub.K(0.08f, i);
            rub K2 = vub.K(0.15f, i);
            setBackground(Z);
            vub.j(this, Z, K, K2, stbVar);
            setPadding(ol.M(11.0f), 0, ol.M(11.0f), 0);
            this.b = ol.M(26.0f);
        }
        setGravity(17);
        setTypeface(ol.o());
        if (!z) {
            e5f.a(this);
        }
        mo2 mo2Var = new mo2(2131230876, 0);
        this.a = mo2Var;
        mo2Var.H = 0.8f;
        mo2Var.r = 0.0f;
        mo2Var.s = ol.M(1.0f);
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

    public void setSorting(defpackage.oi9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi9.setSorting(oi9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
