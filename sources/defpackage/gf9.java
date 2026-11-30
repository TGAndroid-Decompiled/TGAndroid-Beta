package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class gf9 extends TextView {
    public final fn2 a;
    public final int b;
    public final boolean c;

    public gf9(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            nrb.X(this, pqb.G6, kqbVar);
            setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = gl.M(40.0f);
        } else {
            int i = pqb.y8;
            int v0 = pqb.v0(i, kqbVar);
            nrb.X(this, i, kqbVar);
            hf0 Z = pqb.Z(pqb.p1(0.08f, v0), pqb.p1(0.15f, v0), gl.M(13.0f), gl.M(13.0f));
            jrb K = nrb.K(0.08f, i);
            jrb K2 = nrb.K(0.15f, i);
            setBackground(Z);
            nrb.j(this, Z, K, K2, kqbVar);
            setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
            this.b = gl.M(26.0f);
        }
        setGravity(17);
        setTypeface(gl.o());
        if (!z) {
            g1f.a(this);
        }
        fn2 fn2Var = new fn2(2131230876, 0);
        this.a = fn2Var;
        fn2Var.H = 0.8f;
        fn2Var.r = 0.0f;
        fn2Var.s = gl.M(1.0f);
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

    public void setSorting(defpackage.nf9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf9.setSorting(nf9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
