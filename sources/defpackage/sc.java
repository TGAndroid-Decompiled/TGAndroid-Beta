package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class sc extends Drawable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sc(int i, k0c k0cVar, Context context, boolean z) {
        String str;
        this.a = (byte) 3;
        if (z) {
            str = "BoostLevelPlus";
        } else {
            str = "BoostLevel";
        }
        this.c = new dxb(wi6.G(i, str, new Object[0]), 12.0f, bm.o());
        Drawable e = o40.e(context, 2131231989);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.d = new ov8(p0c.uk, p0c.vk, -1, -1, k0cVar);
    }

    public final void a() {
        ((gn) this.d).f(true, 0.0f);
        invalidateSelf();
    }

    public final void c(int i) {
        Rect rect = (Rect) this.c;
        if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == i) {
            return;
        }
        rect.set(0, 0, 0, i);
        onBoundsChange(getBounds());
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                Drawable drawable = (Drawable) obj2;
                drawable.setBounds(getBounds());
                drawable.draw(canvas);
                float f = ((gn) obj3).f(false, 1.0f);
                float width = (bounds.width() * 0.352f) + bounds.left;
                float height = (bounds.height() * 0.248f) + bounds.top;
                float width2 = bounds.width() * 0.105f * ((float) (1.0d - Math.sin(bm.s(f, 0.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                float width3 = (bounds.width() * 0.215f) + bounds.left;
                float height2 = (bounds.height() * 0.43f) + bounds.top;
                float width4 = bounds.width() * 0.09f * ((float) (1.0d - Math.sin(bm.s(f, 1.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
                drawable2.draw(canvas);
                drawable2.setBounds((int) (width3 - width4), (int) (height2 - width4), (int) (width3 + width4), (int) (height2 + width4));
                drawable2.draw(canvas);
                return;
            case 1:
                Paint paint = (Paint) obj2;
                Rect rect = (Rect) obj3;
                if (!rect.isEmpty() && paint.getAlpha() != 0 && !bm.n0) {
                    canvas.drawRect(rect, paint);
                    return;
                }
                return;
            case 2:
                Paint paint2 = (Paint) obj3;
                yd2 yd2Var = (yd2) obj2;
                int s = p0c.s(p0c.u0(p0c.la, yd2Var.ic), p0c.p1(0.5f, p0c.u0(p0c.s6, yd2Var.ic)));
                int[] iArr = (int[]) obj;
                if (s != iArr[0]) {
                    int alpha = paint2.getAlpha();
                    iArr[0] = s;
                    paint2.setColor(s);
                    paint2.setAlpha(alpha);
                }
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint2);
                return;
            default:
                int i = getBounds().left;
                int centerY = getBounds().centerY();
                RectF rectF = bm.P;
                float f2 = centerY;
                rectF.set(i, f2 - (bm.M(18.33f) / 2.0f), getIntrinsicWidth() + i, (bm.M(18.33f) / 2.0f) + f2);
                ov8 ov8Var = (ov8) obj3;
                ov8Var.e(rectF);
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), ov8Var.f);
                Drawable drawable3 = (Drawable) obj2;
                drawable3.setBounds(bm.M(3.33f) + i, (int) (f2 - ((drawable3.getIntrinsicHeight() * 0.875f) / 2.0f)), (int) ((drawable3.getIntrinsicWidth() * 0.875f) + bm.M(3.33f) + i), (int) ho4.A(drawable3.getIntrinsicHeight(), 0.875f, 2.0f, f2));
                drawable3.draw(canvas);
                ((dxb) obj).c(bm.M(3.66f) + i + (drawable3.getIntrinsicWidth() * 0.875f), f2, 1.0f, -1, canvas);
                return;
        }
    }

    @Override
    public final int getAlpha() {
        switch (this.a) {
            case 1:
                return ((Paint) this.b).getAlpha();
            default:
                return super.getAlpha();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return ((Drawable) this.b).getIntrinsicHeight();
            case 3:
                return bm.M(18.33f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return ((Drawable) this.b).getIntrinsicWidth();
            case 3:
                float intrinsicWidth = ((Drawable) this.b).getIntrinsicWidth() * 0.875f;
                return (int) (((dxb) this.c).j() + intrinsicWidth + bm.M(9.66f));
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 2:
            default:
                return -2;
            case 1:
                return 0;
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 1:
                super.onBoundsChange(rect);
                Rect rect2 = (Rect) this.d;
                rect2.set(rect);
                int i = rect2.left;
                Rect rect3 = (Rect) this.c;
                rect2.left = Math.max(0, rect3.left) + i;
                rect2.top = Math.max(0, rect3.top) + rect2.top;
                rect2.right -= Math.max(0, rect3.right);
                rect2.bottom -= Math.max(0, rect3.bottom);
                return;
            default:
                super.onBoundsChange(rect);
                return;
        }
    }

    @Override
    public final void setAlpha(int i) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Drawable) obj).setAlpha(i);
                ((Drawable) obj2).setAlpha(i);
                return;
            case 1:
                ((Paint) obj).setAlpha(i);
                invalidateSelf();
                return;
            case 2:
                ((Paint) this.d).setAlpha(p0c.p1(i / 255.0f, ((int[]) obj2)[0]));
                return;
            default:
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((Drawable) obj).setColorFilter(colorFilter);
                ((Drawable) this.c).setColorFilter(colorFilter);
                return;
            case 1:
                ((Paint) obj).setColorFilter(colorFilter);
                return;
            case 2:
                ((Paint) this.d).setColorFilter(colorFilter);
                return;
            default:
                return;
        }
    }

    private final void b(int i) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    public sc() {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Rect();
        this.d = new Rect();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(-16777216);
    }

    public sc(yd2 yd2Var, int[] iArr, Paint paint) {
        this.a = (byte) 2;
        this.b = yd2Var;
        this.c = iArr;
        this.d = paint;
    }

    public sc(Context context) {
        this.a = (byte) 0;
        this.d = new gn(new rc(this, (byte) 0), 1200L, a73.h, 0);
        this.b = o40.e(context, 2131231501);
        this.c = o40.e(context, 2131231502);
    }
}
