package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class mk9 extends View {
    public final np9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final mi7 e;
    public final pk9 f;

    public mk9(pk9 pk9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = pk9Var;
        this.b = i;
        int i2 = pk9Var.n;
        int d = z00.d(32.0f, ol.q.x, ol.M(240.0f));
        rtb rtbVar = pk9Var.r;
        ta9 ta9Var = new ta9(this, (byte) 9);
        qq9 qq9Var = new qq9(i2, d, rtbVar);
        SpannableStringBuilder l = qq9Var.l(pageButton.text, qq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        np9 np9Var = new np9(qq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ta9Var);
        this.a = np9Var;
        this.e = new mi7(this, i, (byte) 15);
        np9Var.e = np9Var.h();
        setContentDescription(vr9.l(pageButton.text));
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
        ol.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        np9 np9Var = this.a;
        canvas.translate(0.0f, (height - np9Var.c()) / 2.0f);
        np9Var.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        np9 np9Var = this.a;
        setMeasuredDimension(np9Var.e, ol.M(8.0f) + np9Var.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
