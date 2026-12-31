package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
public final class mh2 extends Drawable {
    public final wue a;
    public final Paint b = new Paint(1);
    public final Paint c;
    public final Drawable d;
    public final RectF e;
    public final wo f;
    public final wo g;
    public final Paint h;
    private final Path i;
    public final Drawable j;
    public int k;
    public boolean l;
    public final un m;

    public mh2(ContextThemeWrapper contextThemeWrapper, int i, wue wueVar) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new RectF();
        wo woVar = new wo(false, false, false);
        this.f = woVar;
        wo woVar2 = new wo(false, false, false);
        this.g = woVar2;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Path path = new Path();
        this.i = path;
        this.m = new un(new p92(this, (byte) 8), 320L, t43.h, 0);
        yo yoVar = new yo(this, (byte) 2);
        this.a = wueVar;
        this.d = contextThemeWrapper.getResources().getDrawable(i).mutate();
        this.j = contextThemeWrapper.getResources().getDrawable(2131231949).mutate();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.u(-16777216);
        woVar.w(pm.M(7.0f));
        woVar.setCallback(yoVar);
        woVar.b = 17;
        Point point = pm.q;
        woVar.N = point.x;
        woVar2.x(pm.r1("fonts/num.otf"));
        woVar2.u(-16777216);
        woVar2.w(pm.M(7.0f));
        woVar2.setCallback(yoVar);
        woVar2.b = 17;
        woVar2.N = point.x;
        RectF rectF = pm.P;
        rectF.set(pm.M(0.66f), pm.M(4.0f), pm.M(13.0f), pm.M(13.33f));
        path.addRoundRect(rectF, pm.M(2.66f), pm.M(2.66f), Path.Direction.CW);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float e = this.m.e(this.l);
        wo woVar = this.f;
        float c = woVar.c() + (woVar.i() * pm.M(5.0f));
        wo woVar2 = this.g;
        float c2 = woVar2.c() + (woVar2.i() * pm.M(5.0f));
        int saveCount = canvas.getSaveCount();
        Rect bounds = getBounds();
        int i2 = (c > 0.0f ? 1 : (c == 0.0f ? 0 : -1));
        if (i2 <= 0 && c2 <= 0.0f && e <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        }
        Rect rect = pm.Q;
        rect.set(pm.M(6.0f), pm.M(6.0f), (bounds.width() + pm.M(6.0f)) - pm.M(12.0f), (bounds.height() + pm.M(6.0f)) - pm.M(12.0f));
        rect.offset(bounds.left, bounds.top);
        Drawable drawable = this.d;
        drawable.setBounds(rect);
        canvas2.save();
        canvas2.rotate(-0.0f, bounds.centerX(), bounds.centerY());
        drawable.draw(canvas2);
        canvas2.restore();
        Paint paint = this.b;
        paint.setColor(-1);
        float width = (bounds.width() * 0.98f) + bounds.left;
        float height = (bounds.height() * 0.18f) + bounds.top;
        float height2 = (bounds.height() * 0.78f) + bounds.top;
        float M = pm.M(10.0f);
        Paint paint2 = this.c;
        RectF rectF = this.e;
        if (i2 > 0) {
            f = M;
            float f5 = f / 2.0f;
            f2 = height;
            f3 = height2;
            rectF.set(width - c, f2 - f5, width, f2 + f5);
            canvas2.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint2);
        } else {
            f = M;
            f2 = height;
            f3 = height2;
        }
        int i3 = (c2 > 0.0f ? 1 : (c2 == 0.0f ? 0 : -1));
        if (i3 > 0) {
            float f6 = f / 2.0f;
            i = i3;
            rectF.set(width - c2, f3 - f6, width, f3 + f6);
            canvas2.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint2);
        } else {
            i = i3;
        }
        float f7 = 1.0f - e;
        if (c * f7 > 0.0f) {
            paint.setAlpha((int) (woVar.i() * 255.0f * f7));
            woVar.C = (int) (woVar.i() * 255.0f * f7);
            float f8 = f / 2.0f;
            rectF.set(width - c, f2 - f8, width, f2 + f8);
            rectF.inset(pm.M(1.0f), pm.M(1.0f));
            canvas2.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint);
            rectF.inset(-pm.M(1.0f), -pm.M(1.0f));
            woVar.p(rectF);
            woVar.draw(canvas2);
        }
        if (e > 0.0f) {
            canvas2.save();
            int u0 = ave.u0(ave.xi, this.a);
            int i4 = this.k;
            Drawable drawable2 = this.j;
            if (i4 != u0) {
                this.k = u0;
                drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            f4 = 255.0f;
            drawable2.setBounds((bounds.right - drawable2.getIntrinsicWidth()) - pm.M(3.0f), pm.M(0.66f) + bounds.top, bounds.right - pm.M(3.0f), drawable2.getIntrinsicHeight() + pm.M(0.66f) + bounds.top);
            drawable2.setAlpha((int) (e * 255.0f));
            float V1 = pm.V1(0.8f, 1.0f, e);
            canvas2.scale(V1, V1, drawable2.getBounds().centerX(), drawable2.getBounds().centerY());
            if (e > 0.5f) {
                canvas2.save();
                canvas2.translate(drawable2.getBounds().left, drawable2.getBounds().top);
                canvas2.drawPath(this.i, this.h);
                canvas2.restore();
            }
            drawable2.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 255.0f;
        }
        if (i > 0) {
            paint.setAlpha((int) (woVar2.i() * f4));
            woVar2.C = (int) (woVar2.i() * f4);
            float f9 = f / 2.0f;
            rectF.set(width - c2, f3 - f9, width, f3 + f9);
            rectF.inset(pm.M(1.0f), pm.M(1.0f));
            canvas2.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), paint);
            rectF.inset(-pm.M(1.0f), -pm.M(1.0f));
            woVar2.p(rectF);
            woVar2.draw(canvas2);
        }
        canvas2.restoreToCount(saveCount);
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(12.0f) + this.d.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(12.0f) + this.d.getIntrinsicWidth();
    }

    @Override
    public final int getOpacity() {
        return this.d.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }
}
