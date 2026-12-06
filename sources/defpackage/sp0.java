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
public final class sp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final nvb c;
    public final hsb d;
    public final hsb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public sp0(int i, nvb nvbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = nvbVar;
        hsb hsbVar = new hsb(fg6.M0(2131753054, null), 14.0f, ul.o());
        this.d = hsbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        hsb hsbVar2 = new hsb("", 13.0f, null);
        this.e = hsbVar2;
        hsbVar2.l(4);
        hsbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = f10.e(context, 2131230874);
        this.g = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        boolean d1;
        nvb nvbVar = this.c;
        if (svb.i1(nvbVar)) {
            int w0 = svb.w0(svb.Fa, nvbVar);
            i = svb.w0(svb.Ga, nvbVar);
            i2 = w0;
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
        Paint V0 = svb.V0("paintChatActionBackground", nvbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), V0);
        if (nvbVar != null) {
            d1 = nvbVar.h();
        } else {
            d1 = svb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), svb.V0("paintChatActionBackgroundDarken", nvbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + ul.M(17.0f));
        canvas.drawCircle(rectF.centerX(), ul.M(35.0f), ul.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - ul.M(20.0f));
        int M = ul.M(15.0f);
        drawable2.setBounds(centerX, M, ul.M(40.0f) + centerX, ul.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, ul.M(70.0f));
        canvas.translate(0.0f, ul.M(14.0f));
        float centerX2 = rectF.centerX();
        hsb hsbVar = this.d;
        this.d.c(centerX2 - (hsbVar.j() / 2.0f), hsbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, hsbVar.h());
        canvas.translate(0.0f, ul.M(4.0f));
        float centerX3 = rectF.centerX();
        hsb hsbVar2 = this.e;
        this.e.c(centerX3 - (hsbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, hsbVar2.h());
        canvas.translate(0.0f, ul.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - ul.M(10.0f)), 0, (int) (rectF.centerX() + ul.M(10.0f)), ul.M(20.0f));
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
