package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pv9 extends View {
    public final p0a a;
    public final int b;
    public boolean c;
    public boolean d;
    public final pr7 e;
    public final sv9 f;

    public pv9(sv9 sv9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = sv9Var;
        this.b = i;
        int i2 = sv9Var.n;
        int d = y50.d(32.0f, cn.q.x, cn.M(240.0f));
        z6c z6cVar = sv9Var.r;
        ov9 ov9Var = new ov9(this, (byte) 0);
        s1a s1aVar = new s1a(i2, d, z6cVar);
        SpannableStringBuilder l = s1aVar.l(pageButton.text, s1a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        p0a p0aVar = new p0a(s1aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ov9Var);
        this.a = p0aVar;
        this.e = new pr7(this, i, (byte) 18);
        p0aVar.e = p0aVar.h();
        setContentDescription(x2a.l(pageButton.text));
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
        p0a p0aVar = this.a;
        canvas.translate(0.0f, (height - p0aVar.c()) / 2.0f);
        p0aVar.a(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p0a p0aVar = this.a;
        setMeasuredDimension(p0aVar.e, cn.M(8.0f) + p0aVar.c());
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv9.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
