package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class oh9 extends TextView {
    public final zn2 a;
    public final int b;
    public final boolean c;

    public oh9(vsb vsbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            xtb.X(this, zsb.G6, vsbVar);
            setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = gl.M(40.0f);
        } else {
            int i = zsb.y8;
            int v0 = zsb.v0(i, vsbVar);
            xtb.X(this, i, vsbVar);
            rf0 Z = zsb.Z(zsb.p1(0.08f, v0), zsb.p1(0.15f, v0), gl.M(13.0f), gl.M(13.0f));
            ttb K = xtb.K(0.08f, i);
            ttb K2 = xtb.K(0.15f, i);
            setBackground(Z);
            xtb.j(this, Z, K, K2, vsbVar);
            setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
            this.b = gl.M(26.0f);
        }
        setGravity(17);
        setTypeface(gl.o());
        if (!z) {
            c4f.a(this);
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

    public void setSorting(defpackage.vh9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh9.setSorting(vh9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
