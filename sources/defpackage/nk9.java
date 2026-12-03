package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nk9 extends View {
    public final op9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final oi7 e;
    public final qk9 f;

    public nk9(qk9 qk9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = qk9Var;
        this.b = i;
        int i2 = qk9Var.n;
        int d = a10.d(32.0f, pl.q.x, pl.M(240.0f));
        stb stbVar = qk9Var.r;
        n99 n99Var = new n99(this, (byte) 10);
        rq9 rq9Var = new rq9(i2, d, stbVar);
        SpannableStringBuilder l = rq9Var.l(pageButton.text, rq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        op9 op9Var = new op9(rq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, n99Var);
        this.a = op9Var;
        this.e = new oi7(this, i, (byte) 15);
        op9Var.e = op9Var.h();
        setContentDescription(wr9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.k(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        pl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        op9 op9Var = this.a;
        canvas.translate(0.0f, (height - op9Var.c()) / 2.0f);
        op9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        op9 op9Var = this.a;
        setMeasuredDimension(op9Var.e, pl.M(8.0f) + op9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
