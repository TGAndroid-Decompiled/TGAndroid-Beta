package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class ng9 extends TextView {
    public final gn2 a;
    public final int b;
    public final boolean c;

    public ng9(trb trbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            vsb.X(this, xrb.G6, trbVar);
            setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = hl.M(40.0f);
        } else {
            int i = xrb.y8;
            int v0 = xrb.v0(i, trbVar);
            vsb.X(this, i, trbVar);
            hf0 Z = xrb.Z(xrb.p1(0.08f, v0), xrb.p1(0.15f, v0), hl.M(13.0f), hl.M(13.0f));
            rsb K = vsb.K(0.08f, i);
            rsb K2 = vsb.K(0.15f, i);
            setBackground(Z);
            vsb.j(this, Z, K, K2, trbVar);
            setPadding(hl.M(11.0f), 0, hl.M(11.0f), 0);
            this.b = hl.M(26.0f);
        }
        setGravity(17);
        setTypeface(hl.o());
        if (!z) {
            c3f.a(this);
        }
        gn2 gn2Var = new gn2(2131230876, 0);
        this.a = gn2Var;
        gn2Var.H = 0.8f;
        gn2Var.r = 0.0f;
        gn2Var.s = hl.M(1.0f);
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

    public void setSorting(defpackage.ug9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng9.setSorting(ug9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
