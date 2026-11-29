package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uh9 extends View {
    public final wm9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final rg7 e;
    public final xh9 f;

    public uh9(xh9 xh9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = xh9Var;
        this.b = i;
        int i2 = xh9Var.n;
        int d = b10.d(32.0f, hm.q.x, hm.L(240.0f));
        wqb wqbVar = xh9Var.r;
        j89 j89Var = new j89(this, (byte) 7);
        zn9 zn9Var = new zn9(i2, d, wqbVar);
        SpannableStringBuilder l = zn9Var.l(pageButton.text, zn9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        wm9 wm9Var = new wm9(zn9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j89Var);
        this.a = wm9Var;
        this.e = new rg7(this, i, (byte) 14);
        wm9Var.e = wm9Var.i();
        setContentDescription(ep9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        hm.r(this.e);
        this.a.a.f(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        wm9 wm9Var = this.a;
        canvas.translate(0.0f, (height - wm9Var.d()) / 2.0f);
        wm9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wm9 wm9Var = this.a;
        setMeasuredDimension(wm9Var.e, hm.L(8.0f) + wm9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
