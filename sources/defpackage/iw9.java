package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class iw9 extends View {
    public final j1a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xr7 e;
    public final lw9 f;

    public iw9(lw9 lw9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = lw9Var;
        this.b = i;
        int i2 = lw9Var.n;
        int d = w50.d(32.0f, an.q.x, an.M(240.0f));
        krd krdVar = lw9Var.r;
        d99 d99Var = new d99(this, (byte) 28);
        m2a m2aVar = new m2a(i2, d, krdVar);
        SpannableStringBuilder l = m2aVar.l(pageButton.text, m2a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        j1a j1aVar = new j1a(m2aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, d99Var);
        this.a = j1aVar;
        this.e = new xr7(this, i, (byte) 18);
        j1aVar.e = j1aVar.h();
        setContentDescription(r3a.l(pageButton.text));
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
        an.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        j1a j1aVar = this.a;
        canvas.translate(0.0f, (height - j1aVar.c()) / 2.0f);
        j1aVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        j1a j1aVar = this.a;
        setMeasuredDimension(j1aVar.e, an.M(8.0f) + j1aVar.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
