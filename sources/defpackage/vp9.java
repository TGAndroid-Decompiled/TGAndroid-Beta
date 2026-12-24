package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vp9 extends View {
    public final xu9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final cm7 e;
    public final yp9 f;

    public vp9(yp9 yp9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = yp9Var;
        this.b = i;
        int i2 = yp9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        k0c k0cVar = yp9Var.r;
        j69 j69Var = new j69(this, (byte) 21);
        aw9 aw9Var = new aw9(i2, d, k0cVar);
        SpannableStringBuilder l = aw9Var.l(pageButton.text, aw9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        xu9 xu9Var = new xu9(aw9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j69Var);
        this.a = xu9Var;
        this.e = new cm7(this, i, (byte) 18);
        xu9Var.e = xu9Var.h();
        setContentDescription(fx9.l(pageButton.text));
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
        bm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        xu9 xu9Var = this.a;
        canvas.translate(0.0f, (height - xu9Var.c()) / 2.0f);
        xu9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xu9 xu9Var = this.a;
        setMeasuredDimension(xu9Var.e, bm.M(8.0f) + xu9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
