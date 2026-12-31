package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kj9 extends View {
    public final co9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final uh7 e;
    public final nj9 f;

    public kj9(nj9 nj9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = nj9Var;
        this.b = i;
        int i2 = nj9Var.n;
        int d = c50.d(32.0f, pm.q.x, pm.M(240.0f));
        wue wueVar = nj9Var.r;
        jj9 jj9Var = new jj9(this, (byte) 0);
        fp9 fp9Var = new fp9(i2, d, wueVar);
        SpannableStringBuilder l = fp9Var.l(pageButton.text, fp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        co9 co9Var = new co9(fp9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, jj9Var);
        this.a = co9Var;
        this.e = new uh7(this, i, (byte) 18);
        co9Var.e = co9Var.h();
        setContentDescription(eq9.l(pageButton.text));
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
        pm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        co9 co9Var = this.a;
        canvas.translate(0.0f, (height - co9Var.c()) / 2.0f);
        co9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        co9 co9Var = this.a;
        setMeasuredDimension(co9Var.e, pm.M(8.0f) + co9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
