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
public final class mp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final rtb c;
    public final mqb d;
    public final mqb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public mp0(int i, rtb rtbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = rtbVar;
        mqb mqbVar = new mqb(of6.M0(2131753053, null), 14.0f, ol.o());
        this.d = mqbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mqbVar.a();
        mqb mqbVar2 = new mqb("", 13.0f, null);
        this.e = mqbVar2;
        mqbVar2.l(4);
        mqbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = z00.e(context, 2131230874);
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
        rtb rtbVar = this.c;
        if (wtb.g1(rtbVar)) {
            int v0 = wtb.v0(wtb.Fa, rtbVar);
            i = wtb.v0(wtb.Ga, rtbVar);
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
        Paint U0 = wtb.U0("paintChatActionBackground", rtbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), U0);
        if (rtbVar != null) {
            b1 = rtbVar.h();
        } else {
            b1 = wtb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), wtb.U0("paintChatActionBackgroundDarken", rtbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + ol.M(17.0f));
        canvas.drawCircle(rectF.centerX(), ol.M(35.0f), ol.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - ol.M(20.0f));
        int M = ol.M(15.0f);
        drawable2.setBounds(centerX, M, ol.M(40.0f) + centerX, ol.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, ol.M(70.0f));
        canvas.translate(0.0f, ol.M(14.0f));
        float centerX2 = rectF.centerX();
        mqb mqbVar = this.d;
        this.d.c(centerX2 - (mqbVar.j() / 2.0f), mqbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, mqbVar.h());
        canvas.translate(0.0f, ol.M(4.0f));
        float centerX3 = rectF.centerX();
        mqb mqbVar2 = this.e;
        this.e.c(centerX3 - (mqbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, mqbVar2.h());
        canvas.translate(0.0f, ol.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - ol.M(10.0f)), 0, (int) (rectF.centerX() + ol.M(10.0f)), ol.M(20.0f));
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
