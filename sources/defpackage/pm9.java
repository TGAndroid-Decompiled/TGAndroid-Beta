package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pm9 extends View {
    public final rr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final jh7 e;
    public final sm9 f;

    public pm9(sm9 sm9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sm9Var;
        this.b = i;
        int i2 = sm9Var.n;
        int d = j10.d(32.0f, am.q.x, am.M(240.0f));
        ewb ewbVar = sm9Var.r;
        b59 b59Var = new b59(this, (byte) 18);
        us9 us9Var = new us9(i2, d, ewbVar);
        SpannableStringBuilder l = us9Var.l(pageButton.text, us9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        rr9 rr9Var = new rr9(us9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, b59Var);
        this.a = rr9Var;
        this.e = new jh7(this, i, (byte) 18);
        rr9Var.e = rr9Var.h();
        setContentDescription(zt9.l(pageButton.text));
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
        am.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        rr9 rr9Var = this.a;
        canvas.translate(0.0f, (height - rr9Var.c()) / 2.0f);
        rr9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rr9 rr9Var = this.a;
        setMeasuredDimension(rr9Var.e, am.M(8.0f) + rr9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
