package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dn9 extends View {
    public final cs9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final sk7 e;
    public final gn9 f;

    public dn9(gn9 gn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = gn9Var;
        this.b = i;
        int i2 = gn9Var.n;
        int d = h50.d(32.0f, nm.q.x, nm.M(240.0f));
        wie wieVar = gn9Var.r;
        vm9 vm9Var = new vm9(this, (byte) 1);
        ft9 ft9Var = new ft9(i2, d, wieVar);
        SpannableStringBuilder l = ft9Var.l(pageButton.text, ft9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        cs9 cs9Var = new cs9(ft9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, vm9Var);
        this.a = cs9Var;
        this.e = new sk7(this, i, (byte) 18);
        cs9Var.e = cs9Var.h();
        setContentDescription(ju9.l(pageButton.text));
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
        nm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        cs9 cs9Var = this.a;
        canvas.translate(0.0f, (height - cs9Var.c()) / 2.0f);
        cs9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cs9 cs9Var = this.a;
        setMeasuredDimension(cs9Var.e, nm.M(8.0f) + cs9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
