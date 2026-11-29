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
public final class li2 extends Drawable {
    public final wqb a;
    public final Paint b = new Paint(1);
    public final Paint c;
    public final Drawable d;
    public final RectF e;
    public final io f;
    public final io g;
    public final Paint h;
    private final Path i;
    public final Drawable j;
    public int k;
    public boolean l;
    public final mn m;

    public li2(ContextThemeWrapper contextThemeWrapper, int i, wqb wqbVar) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new RectF();
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        io ioVar2 = new io(false, false, false);
        this.g = ioVar2;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Path path = new Path();
        this.i = path;
        this.m = new mn(new rd2(this, (byte) 6), 320L, r53.h, 0);
        ko koVar = new ko(this, (byte) 2);
        this.a = wqbVar;
        this.d = contextThemeWrapper.getResources().getDrawable(i).mutate();
        this.j = contextThemeWrapper.getResources().getDrawable(2131231941).mutate();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.u(-16777216);
        ioVar.w(hm.L(7.0f));
        ioVar.setCallback(koVar);
        ioVar.b = 17;
        Point point = hm.q;
        ioVar.N = point.x;
        ioVar2.x(hm.n1("fonts/num.otf"));
        ioVar2.u(-16777216);
        ioVar2.w(hm.L(7.0f));
        ioVar2.setCallback(koVar);
        ioVar2.b = 17;
        ioVar2.N = point.x;
        RectF rectF = hm.P;
        rectF.set(hm.L(0.66f), hm.L(4.0f), hm.L(13.0f), hm.L(13.33f));
        path.addRoundRect(rectF, hm.L(2.66f), hm.L(2.66f), Path.Direction.CW);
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
        float d = this.m.d(this.l);
        io ioVar = this.f;
        float c = ioVar.c() + (ioVar.i() * hm.L(5.0f));
        io ioVar2 = this.g;
        float c2 = ioVar2.c() + (ioVar2.i() * hm.L(5.0f));
        int saveCount = canvas.getSaveCount();
        Rect bounds = getBounds();
        int i2 = (c > 0.0f ? 1 : (c == 0.0f ? 0 : -1));
        if (i2 <= 0 && c2 <= 0.0f && d <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        }
        Rect rect = hm.Q;
        rect.set(hm.L(6.0f), hm.L(6.0f), (bounds.width() + hm.L(6.0f)) - hm.L(12.0f), (bounds.height() + hm.L(6.0f)) - hm.L(12.0f));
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
        float L = hm.L(10.0f);
        Paint paint2 = this.c;
        RectF rectF = this.e;
        if (i2 > 0) {
            f = L;
            float f5 = f / 2.0f;
            f2 = height;
            f3 = height2;
            rectF.set(width - c, f2 - f5, width, f2 + f5);
            canvas2.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint2);
        } else {
            f = L;
            f2 = height;
            f3 = height2;
        }
        int i3 = (c2 > 0.0f ? 1 : (c2 == 0.0f ? 0 : -1));
        if (i3 > 0) {
            float f6 = f / 2.0f;
            i = i3;
            rectF.set(width - c2, f3 - f6, width, f3 + f6);
            canvas2.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint2);
        } else {
            i = i3;
        }
        float f7 = 1.0f - d;
        if (c * f7 > 0.0f) {
            paint.setAlpha((int) (ioVar.i() * 255.0f * f7));
            ioVar.C = (int) (ioVar.i() * 255.0f * f7);
            float f8 = f / 2.0f;
            rectF.set(width - c, f2 - f8, width, f2 + f8);
            rectF.inset(hm.L(1.0f), hm.L(1.0f));
            canvas2.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint);
            rectF.inset(-hm.L(1.0f), -hm.L(1.0f));
            ioVar.p(rectF);
            ioVar.draw(canvas2);
        }
        if (d > 0.0f) {
            canvas2.save();
            int v0 = brb.v0(brb.Fi, this.a);
            int i4 = this.k;
            Drawable drawable2 = this.j;
            if (i4 != v0) {
                this.k = v0;
                drawable2.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            f4 = 255.0f;
            drawable2.setBounds((bounds.right - drawable2.getIntrinsicWidth()) - hm.L(3.0f), hm.L(0.66f) + bounds.top, bounds.right - hm.L(3.0f), drawable2.getIntrinsicHeight() + hm.L(0.66f) + bounds.top);
            drawable2.setAlpha((int) (d * 255.0f));
            float R1 = hm.R1(0.8f, 1.0f, d);
            canvas2.scale(R1, R1, drawable2.getBounds().centerX(), drawable2.getBounds().centerY());
            if (d > 0.5f) {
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
            paint.setAlpha((int) (ioVar2.i() * f4));
            ioVar2.C = (int) (ioVar2.i() * f4);
            float f9 = f / 2.0f;
            rectF.set(width - c2, f3 - f9, width, f3 + f9);
            rectF.inset(hm.L(1.0f), hm.L(1.0f));
            canvas2.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), paint);
            rectF.inset(-hm.L(1.0f), -hm.L(1.0f));
            ioVar2.p(rectF);
            ioVar2.draw(canvas2);
        }
        canvas2.restoreToCount(saveCount);
    }

    @Override
    public final int getIntrinsicHeight() {
        return hm.L(12.0f) + this.d.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return hm.L(12.0f) + this.d.getIntrinsicWidth();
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
