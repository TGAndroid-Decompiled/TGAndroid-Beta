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
public final class ul2 extends Drawable {
    public final h8c a;
    public final Paint b = new Paint(1);
    public final Paint c;
    public final Drawable d;
    public final RectF e;
    public final jp f;
    public final jp g;
    public final Paint h;
    private final Path i;
    public final Drawable j;
    public int k;
    public boolean l;
    public final io m;

    public ul2(ContextThemeWrapper contextThemeWrapper, int i, h8c h8cVar) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new RectF();
        jp jpVar = new jp(false, false, false);
        this.f = jpVar;
        jp jpVar2 = new jp(false, false, false);
        this.g = jpVar2;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Path path = new Path();
        this.i = path;
        this.m = new io(new mg2(this, (byte) 7), 320L, m93.h, 0);
        lp lpVar = new lp(this, (byte) 2);
        this.a = h8cVar;
        this.d = contextThemeWrapper.getResources().getDrawable(i).mutate();
        this.j = contextThemeWrapper.getResources().getDrawable(2131231949).mutate();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.u(-16777216);
        jpVar.w(cn.M(7.0f));
        jpVar.setCallback(lpVar);
        jpVar.b = 17;
        Point point = cn.q;
        jpVar.N = point.x;
        jpVar2.x(cn.r1("fonts/num.otf"));
        jpVar2.u(-16777216);
        jpVar2.w(cn.M(7.0f));
        jpVar2.setCallback(lpVar);
        jpVar2.b = 17;
        jpVar2.N = point.x;
        RectF rectF = cn.P;
        rectF.set(cn.M(0.66f), cn.M(4.0f), cn.M(13.0f), cn.M(13.33f));
        path.addRoundRect(rectF, cn.M(2.66f), cn.M(2.66f), Path.Direction.CW);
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
        jp jpVar = this.f;
        float c = jpVar.c() + (jpVar.i() * cn.M(5.0f));
        jp jpVar2 = this.g;
        float c2 = jpVar2.c() + (jpVar2.i() * cn.M(5.0f));
        int saveCount = canvas.getSaveCount();
        Rect bounds = getBounds();
        int i2 = (c > 0.0f ? 1 : (c == 0.0f ? 0 : -1));
        if (i2 <= 0 && c2 <= 0.0f && e <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        }
        Rect rect = cn.Q;
        rect.set(cn.M(6.0f), cn.M(6.0f), (bounds.width() + cn.M(6.0f)) - cn.M(12.0f), (bounds.height() + cn.M(6.0f)) - cn.M(12.0f));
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
        float M = cn.M(10.0f);
        Paint paint2 = this.c;
        RectF rectF = this.e;
        if (i2 > 0) {
            f = M;
            float f5 = f / 2.0f;
            f2 = height;
            f3 = height2;
            rectF.set(width - c, f2 - f5, width, f2 + f5);
            canvas2.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint2);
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
            canvas2.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint2);
        } else {
            i = i3;
        }
        float f7 = 1.0f - e;
        if (c * f7 > 0.0f) {
            paint.setAlpha((int) (jpVar.i() * 255.0f * f7));
            jpVar.C = (int) (jpVar.i() * 255.0f * f7);
            float f8 = f / 2.0f;
            rectF.set(width - c, f2 - f8, width, f2 + f8);
            rectF.inset(cn.M(1.0f), cn.M(1.0f));
            canvas2.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint);
            rectF.inset(-cn.M(1.0f), -cn.M(1.0f));
            jpVar.p(rectF);
            jpVar.draw(canvas2);
        }
        if (e > 0.0f) {
            canvas2.save();
            int u0 = l8c.u0(l8c.xi, this.a);
            int i4 = this.k;
            Drawable drawable2 = this.j;
            if (i4 != u0) {
                this.k = u0;
                drawable2.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            f4 = 255.0f;
            drawable2.setBounds((bounds.right - drawable2.getIntrinsicWidth()) - cn.M(3.0f), cn.M(0.66f) + bounds.top, bounds.right - cn.M(3.0f), drawable2.getIntrinsicHeight() + cn.M(0.66f) + bounds.top);
            drawable2.setAlpha((int) (e * 255.0f));
            float V1 = cn.V1(0.8f, 1.0f, e);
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
            paint.setAlpha((int) (jpVar2.i() * f4));
            jpVar2.C = (int) (jpVar2.i() * f4);
            float f9 = f / 2.0f;
            rectF.set(width - c2, f3 - f9, width, f3 + f9);
            rectF.inset(cn.M(1.0f), cn.M(1.0f));
            canvas2.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), paint);
            rectF.inset(-cn.M(1.0f), -cn.M(1.0f));
            jpVar2.p(rectF);
            jpVar2.draw(canvas2);
        }
        canvas2.restoreToCount(saveCount);
    }

    @Override
    public final int getIntrinsicHeight() {
        return cn.M(12.0f) + this.d.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return cn.M(12.0f) + this.d.getIntrinsicWidth();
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
