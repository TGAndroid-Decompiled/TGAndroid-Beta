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
public final class oq0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final f6c c;
    public final xpa d;
    public final y2c e;
    public final y2c f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public oq0(Context context, int i, f6c f6cVar, xpa xpaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = f6cVar;
        this.d = xpaVar;
        y2c y2cVar = new y2c(on6.M0(2131753055, null), 14.0f, cm.o());
        this.e = y2cVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        y2cVar.a();
        y2c y2cVar2 = new y2c("", 13.0f, null);
        this.f = y2cVar2;
        y2cVar2.l(4);
        y2cVar2.a();
        this.g = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = y40.e(context, 2131230874);
        this.h = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        f6c f6cVar = this.c;
        if (j6c.g1(f6cVar)) {
            int u0 = j6c.u0(j6c.za, f6cVar);
            i = j6c.u0(j6c.Aa, f6cVar);
            i2 = u0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.l;
        Drawable drawable = this.h;
        Drawable drawable2 = this.g;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.l = i;
            int i4 = this.l;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.l, mode));
        }
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + cm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), cm.M(35.0f), cm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - cm.M(20.0f));
        int M = cm.M(15.0f);
        drawable2.setBounds(centerX, M, cm.M(40.0f) + centerX, cm.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, cm.M(70.0f));
        canvas.translate(0.0f, cm.M(14.0f));
        float centerX2 = rectF.centerX();
        y2c y2cVar = this.e;
        this.e.c(centerX2 - (y2cVar.j() / 2.0f), y2cVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, y2cVar.h());
        canvas.translate(0.0f, cm.M(4.0f));
        float centerX3 = rectF.centerX();
        y2c y2cVar2 = this.f;
        this.f.c(centerX3 - (y2cVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, y2cVar2.h());
        canvas.translate(0.0f, cm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - cm.M(10.0f)), 0, (int) (rectF.centerX() + cm.M(10.0f)), cm.M(20.0f));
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
