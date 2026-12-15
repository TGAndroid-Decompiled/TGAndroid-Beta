package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ao9 extends View {
    public final ct9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final mi7 e;
    public final do9 f;

    public ao9(do9 do9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = do9Var;
        this.b = i;
        int i2 = do9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        cyb cybVar = do9Var.r;
        j49 j49Var = new j49(this, (byte) 22);
        gu9 gu9Var = new gu9(i2, d, cybVar);
        SpannableStringBuilder l = gu9Var.l(pageButton.text, gu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ct9 ct9Var = new ct9(gu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j49Var);
        this.a = ct9Var;
        this.e = new mi7(this, i, (byte) 18);
        ct9Var.e = ct9Var.i();
        setContentDescription(lv9.l(pageButton.text));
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
        bm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        ct9 ct9Var = this.a;
        canvas.translate(0.0f, (height - ct9Var.d()) / 2.0f);
        ct9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ct9 ct9Var = this.a;
        setMeasuredDimension(ct9Var.e, bm.M(8.0f) + ct9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
