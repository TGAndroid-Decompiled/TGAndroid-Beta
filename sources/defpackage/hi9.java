package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class hi9 extends TextView {
    public final no2 a;
    public final int b;
    public final boolean c;

    public hi9(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            uub.X(this, wtb.G6, stbVar);
            setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = pl.M(40.0f);
        } else {
            int i = wtb.y8;
            int v0 = wtb.v0(i, stbVar);
            uub.X(this, i, stbVar);
            fg0 Z = wtb.Z(wtb.p1(0.08f, v0), wtb.p1(0.15f, v0), pl.M(13.0f), pl.M(13.0f));
            qub K = uub.K(0.08f, i);
            qub K2 = uub.K(0.15f, i);
            setBackground(Z);
            uub.j(this, Z, K, K2, stbVar);
            setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
            this.b = pl.M(26.0f);
        }
        setGravity(17);
        setTypeface(pl.o());
        if (!z) {
            d5f.a(this);
        }
        no2 no2Var = new no2(2131230876, 0);
        this.a = no2Var;
        no2Var.H = 0.8f;
        no2Var.r = 0.0f;
        no2Var.s = pl.M(1.0f);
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
