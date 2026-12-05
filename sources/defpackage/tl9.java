package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class tl9 extends View {
    public final sq9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yi7 e;
    public final wl9 f;

    public tl9(wl9 wl9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = wl9Var;
        this.b = i;
        int i2 = wl9Var.n;
        int d = a10.d(32.0f, pl.q.x, pl.M(240.0f));
        hvb hvbVar = wl9Var.r;
        l79 l79Var = new l79(this, (byte) 14);
        vr9 vr9Var = new vr9(i2, d, hvbVar);
        SpannableStringBuilder l = vr9Var.l(pageButton.text, vr9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        sq9 sq9Var = new sq9(vr9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, l79Var);
        this.a = sq9Var;
        this.e = new yi7(this, i, (byte) 17);
        sq9Var.e = sq9Var.h();
        setContentDescription(bt9.l(pageButton.text));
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
        sq9 sq9Var = this.a;
        canvas.translate(0.0f, (height - sq9Var.c()) / 2.0f);
        sq9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sq9 sq9Var = this.a;
        setMeasuredDimension(sq9Var.e, pl.M(8.0f) + sq9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
