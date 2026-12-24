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
import org.telegram.ui.Components.s;
public final class ud extends Drawable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ud(int i, h8c h8cVar, Context context, boolean z) {
        String str;
        this.a = (byte) 4;
        if (z) {
            str = "BoostLevelPlus";
        } else {
            str = "BoostLevel";
        }
        this.c = new z4c(xo6.G(i, str, new Object[0]), 12.0f, cn.o());
        Drawable e = y50.e(context, 2131231990);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.d = new c29(l8c.uk, l8c.vk, -1, -1, h8cVar);
    }

    public final void a() {
        ((io) this.d).f(true, 0.0f);
        invalidateSelf();
    }

    public final void d(int i) {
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
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                Drawable drawable = (Drawable) obj2;
                drawable.setBounds(getBounds());
                drawable.draw(canvas);
                float f2 = ((io) obj3).f(false, 1.0f);
                float width = (bounds.width() * 0.352f) + bounds.left;
                float height = (bounds.height() * 0.248f) + bounds.top;
                float width2 = bounds.width() * 0.105f * ((float) (1.0d - Math.sin(cn.s(f2, 0.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                float width3 = (bounds.width() * 0.215f) + bounds.left;
                float height2 = (bounds.height() * 0.43f) + bounds.top;
                float width4 = bounds.width() * 0.09f * ((float) (1.0d - Math.sin(cn.s(f2, 1.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
                drawable2.draw(canvas);
                drawable2.setBounds((int) (width3 - width4), (int) (height2 - width4), (int) (width3 + width4), (int) (height2 + width4));
                drawable2.draw(canvas);
                return;
            case 1:
                Paint paint = (Paint) obj2;
                Rect rect = (Rect) obj3;
                if (!rect.isEmpty() && paint.getAlpha() != 0 && !cn.n0) {
                    canvas.drawRect(rect, paint);
                    return;
                }
                return;
            case 2:
                Paint paint2 = (Paint) obj3;
                eg2 eg2Var = (eg2) obj2;
                int s = l8c.s(l8c.u0(l8c.la, eg2Var.pc), l8c.q1(0.5f, l8c.u0(l8c.s6, eg2Var.pc)));
                int[] iArr = (int[]) obj;
                if (s != iArr[0]) {
                    int alpha = paint2.getAlpha();
                    iArr[0] = s;
                    paint2.setColor(s);
                    paint2.setAlpha(alpha);
                }
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint2);
                return;
            case 3:
                Rect rect2 = (Rect) obj;
                s sVar = (s) obj3;
                Paint paint3 = sVar.G2;
                lt4 lt4Var = sVar.M;
                if (sVar.w2 > 0.001f) {
                    paint3.setColor(-419441142);
                    h8c h8cVar = sVar.h;
                    if (h8cVar == null || !h8cVar.a()) {
                        f = sVar.I2.getAlpha();
                    }
                    paint3.setAlpha((int) ((1.0f - f) * sVar.w2 * 230.0f));
                    canvas.drawCircle(lt4Var.getWidth() / 2.0f, lt4Var.getHeight() / 2.0f, cn.O(0.5f) + ((Math.min(lt4Var.getWidth(), lt4Var.getHeight()) / 2.0f) - cn.O(3.0f)), paint3);
                    Drawable drawable3 = lt4Var.getDrawable();
                    if (drawable3 != null) {
                        int intrinsicWidth = drawable3.getIntrinsicWidth();
                        int intrinsicHeight = drawable3.getIntrinsicHeight();
                        rect2.set(drawable3.getBounds());
                        drawable3.setBounds((lt4Var.getWidth() - intrinsicWidth) / 2, (lt4Var.getHeight() - intrinsicHeight) / 2, (lt4Var.getWidth() + intrinsicWidth) / 2, (lt4Var.getHeight() + intrinsicHeight) / 2);
                        drawable3.setColorFilter((PorterDuffColorFilter) obj2);
                        drawable3.setAlpha((int) (sVar.w2 * 255.0f));
                        drawable3.draw(canvas);
                        drawable3.setAlpha(255);
                        drawable3.setColorFilter(lt4Var.getColorFilter());
                        drawable3.setBounds(rect2);
                        return;
                    }
                    return;
                }
                return;
            default:
                int i = getBounds().left;
                int centerY = getBounds().centerY();
                RectF rectF = cn.P;
                float f3 = centerY;
                rectF.set(i, f3 - (cn.M(18.33f) / 2.0f), getIntrinsicWidth() + i, (cn.M(18.33f) / 2.0f) + f3);
                c29 c29Var = (c29) obj3;
                c29Var.e(rectF);
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), c29Var.f);
                Drawable drawable4 = (Drawable) obj2;
                drawable4.setBounds(cn.M(3.33f) + i, (int) (f3 - ((drawable4.getIntrinsicHeight() * 0.875f) / 2.0f)), (int) ((drawable4.getIntrinsicWidth() * 0.875f) + cn.M(3.33f) + i), (int) yz6.b(drawable4.getIntrinsicHeight(), 0.875f, 2.0f, f3));
                drawable4.draw(canvas);
                ((z4c) obj).c(cn.M(3.66f) + i + (drawable4.getIntrinsicWidth() * 0.875f), f3, 1.0f, -1, canvas);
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
            case 4:
                return cn.M(18.33f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return ((Drawable) this.b).getIntrinsicWidth();
            case 4:
                float intrinsicWidth = ((Drawable) this.b).getIntrinsicWidth() * 0.875f;
                return (int) (((z4c) this.c).j() + intrinsicWidth + cn.M(9.66f));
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
            case 3:
                return -3;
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
                ((Paint) this.d).setAlpha(l8c.q1(i / 255.0f, ((int[]) obj2)[0]));
                return;
            case 3:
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
            case 3:
            default:
                return;
        }
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void e(ColorFilter colorFilter) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    public ud() {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Rect();
        this.d = new Rect();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(-16777216);
    }

    public ud(eg2 eg2Var, int[] iArr, Paint paint) {
        this.a = (byte) 2;
        this.b = eg2Var;
        this.c = iArr;
        this.d = paint;
    }

    public ud(Context context) {
        this.a = (byte) 0;
        this.d = new io(new td(this, (byte) 0), 1200L, m93.h, 0);
        this.b = y50.e(context, 2131231502);
        this.c = y50.e(context, 2131231503);
    }

    public ud(s sVar) {
        this.a = (byte) 3;
        this.d = sVar;
        this.b = new PorterDuffColorFilter(-14013910, PorterDuff.Mode.SRC_IN);
        this.c = new Rect();
    }
}
