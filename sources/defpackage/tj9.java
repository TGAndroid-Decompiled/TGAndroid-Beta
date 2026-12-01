package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class tj9 extends View {
    public final to9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yh7 e;
    public final wj9 f;

    public tj9(wj9 wj9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = wj9Var;
        this.b = i;
        int i2 = wj9Var.n;
        int d = m00.d(32.0f, gl.q.x, gl.M(240.0f));
        vsb vsbVar = wj9Var.r;
        r89 r89Var = new r89(this, (byte) 10);
        wp9 wp9Var = new wp9(i2, d, vsbVar);
        SpannableStringBuilder l = wp9Var.l(pageButton.text, wp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        to9 to9Var = new to9(wp9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, r89Var);
        this.a = to9Var;
        this.e = new yh7(this, i, (byte) 14);
        to9Var.e = to9Var.i();
        setContentDescription(cr9.l(pageButton.text));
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
        gl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        to9 to9Var = this.a;
        canvas.translate(0.0f, (height - to9Var.d()) / 2.0f);
        to9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        to9 to9Var = this.a;
        setMeasuredDimension(to9Var.e, gl.M(8.0f) + to9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
