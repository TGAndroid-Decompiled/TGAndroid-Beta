package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class un9 extends View {
    public final ws9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final gi7 e;
    public final xn9 f;

    public un9(xn9 xn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = xn9Var;
        this.b = i;
        int i2 = xn9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        rxb rxbVar = xn9Var.r;
        f49 f49Var = new f49(this, (byte) 21);
        zt9 zt9Var = new zt9(i2, d, rxbVar);
        SpannableStringBuilder l = zt9Var.l(pageButton.text, zt9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ws9 ws9Var = new ws9(zt9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, f49Var);
        this.a = ws9Var;
        this.e = new gi7(this, i, (byte) 18);
        ws9Var.e = ws9Var.i();
        setContentDescription(ev9.l(pageButton.text));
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
        ws9 ws9Var = this.a;
        canvas.translate(0.0f, (height - ws9Var.d()) / 2.0f);
        ws9Var.b(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ws9 ws9Var = this.a;
        setMeasuredDimension(ws9Var.e, bm.M(8.0f) + ws9Var.d());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
