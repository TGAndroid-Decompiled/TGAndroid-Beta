package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class em9 extends View {
    public final dr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ej7 e;
    public final hm9 f;

    public em9(hm9 hm9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = hm9Var;
        this.b = i;
        int i2 = hm9Var.n;
        int d = f10.d(32.0f, ul.q.x, ul.M(240.0f));
        nvb nvbVar = hm9Var.r;
        u79 u79Var = new u79(this, (byte) 14);
        gs9 gs9Var = new gs9(i2, d, nvbVar);
        SpannableStringBuilder l = gs9Var.l(pageButton.text, gs9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        dr9 dr9Var = new dr9(gs9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, u79Var);
        this.a = dr9Var;
        this.e = new ej7(this, i, (byte) 17);
        dr9Var.e = dr9Var.h();
        setContentDescription(mt9.l(pageButton.text));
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
        ul.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        dr9 dr9Var = this.a;
        canvas.translate(0.0f, (height - dr9Var.c()) / 2.0f);
        dr9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dr9 dr9Var = this.a;
        setMeasuredDimension(dr9Var.e, ul.M(8.0f) + dr9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
