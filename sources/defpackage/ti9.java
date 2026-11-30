package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ti9 extends View {
    public final tn9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yg7 e;
    public final wi9 f;

    public ti9(wi9 wi9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = wi9Var;
        this.b = i;
        int i2 = wi9Var.n;
        int d = b00.d(32.0f, hl.q.x, hl.M(240.0f));
        trb trbVar = wi9Var.r;
        j99 j99Var = new j99(this, (byte) 6);
        wo9 wo9Var = new wo9(i2, d, trbVar);
        SpannableStringBuilder l = wo9Var.l(pageButton.text, wo9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        tn9 tn9Var = new tn9(wo9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j99Var);
        this.a = tn9Var;
        this.e = new yg7(this, i, (byte) 14);
        tn9Var.e = tn9Var.h();
        setContentDescription(cq9.l(pageButton.text));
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
        hl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        tn9 tn9Var = this.a;
        canvas.translate(0.0f, (height - tn9Var.c()) / 2.0f);
        tn9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tn9 tn9Var = this.a;
        setMeasuredDimension(tn9Var.e, hl.M(8.0f) + tn9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
