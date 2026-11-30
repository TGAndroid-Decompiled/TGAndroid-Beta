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
public final class po0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final trb c;
    public final mob d;
    public final mob e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public po0(int i, trb trbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = trbVar;
        mob mobVar = new mob(xd6.M0(2131753053, null), 14.0f, hl.o());
        this.d = mobVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar.a();
        mob mobVar2 = new mob("", 13.0f, null);
        this.e = mobVar2;
        mobVar2.l(4);
        mobVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = b00.e(context, 2131230874);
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
        trb trbVar = this.c;
        if (xrb.g1(trbVar)) {
            int v0 = xrb.v0(xrb.Fa, trbVar);
            i = xrb.v0(xrb.Ga, trbVar);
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
        Paint U0 = xrb.U0("paintChatActionBackground", trbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), U0);
        if (trbVar != null) {
            b1 = trbVar.g();
        } else {
            b1 = xrb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.U0("paintChatActionBackgroundDarken", trbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + hl.M(17.0f));
        canvas.drawCircle(rectF.centerX(), hl.M(35.0f), hl.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - hl.M(20.0f));
        int M = hl.M(15.0f);
        drawable2.setBounds(centerX, M, hl.M(40.0f) + centerX, hl.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, hl.M(70.0f));
        canvas.translate(0.0f, hl.M(14.0f));
        float centerX2 = rectF.centerX();
        mob mobVar = this.d;
        this.d.c(centerX2 - (mobVar.j() / 2.0f), mobVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, mobVar.h());
        canvas.translate(0.0f, hl.M(4.0f));
        float centerX3 = rectF.centerX();
        mob mobVar2 = this.e;
        this.e.c(centerX3 - (mobVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, mobVar2.h());
        canvas.translate(0.0f, hl.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - hl.M(10.0f)), 0, (int) (rectF.centerX() + hl.M(10.0f)), hl.M(20.0f));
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
