package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pw9 extends View {
    public final q1a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ds7 e;
    public final sw9 f;

    public pw9(sw9 sw9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sw9Var;
        this.b = i;
        int i2 = sw9Var.n;
        int d = y50.d(32.0f, cn.q.x, cn.M(240.0f));
        h8c h8cVar = sw9Var.r;
        h99 h99Var = new h99(this, (byte) 28);
        t2a t2aVar = new t2a(i2, d, h8cVar);
        SpannableStringBuilder l = t2aVar.l(pageButton.text, t2a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        q1a q1aVar = new q1a(t2aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, h99Var);
        this.a = q1aVar;
        this.e = new ds7(this, i, (byte) 18);
        q1aVar.e = q1aVar.h();
        setContentDescription(y3a.l(pageButton.text));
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
        cn.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        q1a q1aVar = this.a;
        canvas.translate(0.0f, (height - q1aVar.c()) / 2.0f);
        q1aVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        q1a q1aVar = this.a;
        setMeasuredDimension(q1aVar.e, cn.M(8.0f) + q1aVar.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
