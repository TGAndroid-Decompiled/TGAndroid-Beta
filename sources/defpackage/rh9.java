package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class rh9 extends TextView {
    public final zn2 a;
    public final int b;
    public final boolean c;

    public rh9(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            aub.X(this, ctb.G6, ysbVar);
            setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = gl.M(40.0f);
        } else {
            int i = ctb.y8;
            int v0 = ctb.v0(i, ysbVar);
            aub.X(this, i, ysbVar);
            rf0 Z = ctb.Z(ctb.p1(0.08f, v0), ctb.p1(0.15f, v0), gl.M(13.0f), gl.M(13.0f));
            wtb K = aub.K(0.08f, i);
            wtb K2 = aub.K(0.15f, i);
            setBackground(Z);
            aub.j(this, Z, K, K2, ysbVar);
            setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
            this.b = gl.M(26.0f);
        }
        setGravity(17);
        setTypeface(gl.o());
        if (!z) {
            f4f.a(this);
        }
        zn2 zn2Var = new zn2(2131230876, 0);
        this.a = zn2Var;
        zn2Var.H = 0.8f;
        zn2Var.r = 0.0f;
        zn2Var.s = gl.M(1.0f);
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

    public void setSorting(defpackage.yh9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh9.setSorting(yh9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
