package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class pp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final wqb c;
    public final qnb d;
    public final qnb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public pp0(int i, wqb wqbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = wqbVar;
        qnb qnbVar = new qnb(nd6.M0(2131753029, null), 14.0f, hm.o());
        this.d = qnbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar.a();
        qnb qnbVar2 = new qnb("", 13.0f, null);
        this.e = qnbVar2;
        qnbVar2.l(4);
        qnbVar2.a();
        this.f = context.getResources().getDrawable(2131231180).mutate();
        Drawable e = b10.e(context, 2131230872);
        this.g = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        boolean b1;
        wqb wqbVar = this.c;
        if (brb.g1(wqbVar)) {
            int v0 = brb.v0(brb.Fa, wqbVar);
            i = brb.v0(brb.Ga, wqbVar);
            i2 = v0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.k;
        Drawable drawable = this.g;
        Drawable drawable2 = this.f;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.k = i;
            int i4 = this.k;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.k, mode));
        }
        Paint U0 = brb.U0("paintChatActionBackground", wqbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), U0);
        if (wqbVar != null) {
            b1 = wqbVar.g();
        } else {
            b1 = brb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), brb.U0("paintChatActionBackgroundDarken", wqbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + hm.L(17.0f));
        canvas.drawCircle(rectF.centerX(), hm.L(35.0f), hm.L(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - hm.L(20.0f));
        int L = hm.L(15.0f);
        drawable2.setBounds(centerX, L, hm.L(40.0f) + centerX, hm.L(40.0f) + L);
        drawable2.draw(canvas);
        canvas.translate(0.0f, hm.L(70.0f));
        canvas.translate(0.0f, hm.L(14.0f));
        float centerX2 = rectF.centerX();
        qnb qnbVar = this.d;
        this.d.c(centerX2 - (qnbVar.j() / 2.0f), qnbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, qnbVar.h());
        canvas.translate(0.0f, hm.L(4.0f));
        float centerX3 = rectF.centerX();
        qnb qnbVar2 = this.e;
        this.e.c(centerX3 - (qnbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, qnbVar2.h());
        canvas.translate(0.0f, hm.L(2.0f));
        drawable.setBounds((int) (rectF.centerX() - hm.L(10.0f)), 0, (int) (rectF.centerX() + hm.L(10.0f)), hm.L(20.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.set(rect);
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
