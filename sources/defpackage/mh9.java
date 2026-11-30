package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class mh9 extends View {
    public final mm9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final vf7 e;
    public final ph9 f;

    public mh9(ph9 ph9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ph9Var;
        this.b = i;
        int i2 = ph9Var.n;
        int d = b00.d(32.0f, gl.q.x, gl.M(240.0f));
        kqb kqbVar = ph9Var.r;
        d89 d89Var = new d89(this, (byte) 6);
        pn9 pn9Var = new pn9(i2, d, kqbVar);
        SpannableStringBuilder l = pn9Var.l(pageButton.text, pn9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        mm9 mm9Var = new mm9(pn9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, d89Var);
        this.a = mm9Var;
        this.e = new vf7(this, i, (byte) 15);
        mm9Var.e = mm9Var.h();
        setContentDescription(uo9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.i(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        gl.r(this.e);
        this.a.a.f(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        mm9 mm9Var = this.a;
        canvas.translate(0.0f, (height - mm9Var.c()) / 2.0f);
        mm9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mm9 mm9Var = this.a;
        setMeasuredDimension(mm9Var.e, gl.M(8.0f) + mm9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
