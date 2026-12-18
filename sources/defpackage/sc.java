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
public final class sc extends Drawable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sc(int i, f6c f6cVar, Context context, boolean z) {
        String str;
        this.a = (byte) 4;
        if (z) {
            str = "BoostLevelPlus";
        } else {
            str = "BoostLevel";
        }
        this.c = new y2c(on6.G(i, str, new Object[0]), 12.0f, cm.o());
        Drawable e = y40.e(context, 2131231989);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.d = new p09(j6c.uk, j6c.vk, -1, -1, f6cVar);
    }

    public final void a() {
        ((hn) this.d).e(true, 0.0f);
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
                float e = ((hn) obj3).e(false, 1.0f);
                float width = (bounds.width() * 0.352f) + bounds.left;
                float height = (bounds.height() * 0.248f) + bounds.top;
                float width2 = bounds.width() * 0.105f * ((float) (1.0d - Math.sin(cm.s(e, 0.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                float width3 = (bounds.width() * 0.215f) + bounds.left;
                float height2 = (bounds.height() * 0.43f) + bounds.top;
                float width4 = bounds.width() * 0.09f * ((float) (1.0d - Math.sin(cm.s(e, 1.0f, 2.0f, 1.5f) * 3.141592653589793d)));
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds((int) (width - width2), (int) (height - width2), (int) (width + width2), (int) (height + width2));
                drawable2.draw(canvas);
                drawable2.setBounds((int) (width3 - width4), (int) (height2 - width4), (int) (width3 + width4), (int) (height2 + width4));
                drawable2.draw(canvas);
                return;
            case 1:
                Paint paint = (Paint) obj2;
                Rect rect = (Rect) obj3;
                if (!rect.isEmpty() && paint.getAlpha() != 0 && !cm.n0) {
                    canvas.drawRect(rect, paint);
                    return;
                }
                return;
            case 2:
                Paint paint2 = (Paint) obj3;
                bf2 bf2Var = (bf2) obj2;
                int s = j6c.s(j6c.u0(j6c.la, bf2Var.pc), j6c.p1(0.5f, j6c.u0(j6c.s6, bf2Var.pc)));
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
                fs4 fs4Var = sVar.M;
                if (sVar.w2 > 0.001f) {
                    paint3.setColor(-419441142);
                    f6c f6cVar = sVar.h;
                    if (f6cVar == null || !f6cVar.a()) {
                        f = sVar.I2.getAlpha();
                    }
                    paint3.setAlpha((int) ((1.0f - f) * sVar.w2 * 230.0f));
                    canvas.drawCircle(fs4Var.getWidth() / 2.0f, fs4Var.getHeight() / 2.0f, cm.O(0.5f) + ((Math.min(fs4Var.getWidth(), fs4Var.getHeight()) / 2.0f) - cm.O(3.0f)), paint3);
                    Drawable drawable3 = fs4Var.getDrawable();
                    if (drawable3 != null) {
                        int intrinsicWidth = drawable3.getIntrinsicWidth();
                        int intrinsicHeight = drawable3.getIntrinsicHeight();
                        rect2.set(drawable3.getBounds());
                        drawable3.setBounds((fs4Var.getWidth() - intrinsicWidth) / 2, (fs4Var.getHeight() - intrinsicHeight) / 2, (fs4Var.getWidth() + intrinsicWidth) / 2, (fs4Var.getHeight() + intrinsicHeight) / 2);
                        drawable3.setColorFilter((PorterDuffColorFilter) obj2);
                        drawable3.setAlpha((int) (sVar.w2 * 255.0f));
                        drawable3.draw(canvas);
                        drawable3.setAlpha(255);
                        drawable3.setColorFilter(fs4Var.getColorFilter());
                        drawable3.setBounds(rect2);
                        return;
                    }
                    return;
                }
                return;
            default:
                int i = getBounds().left;
                int centerY = getBounds().centerY();
                RectF rectF = cm.P;
                float f2 = centerY;
                rectF.set(i, f2 - (cm.M(18.33f) / 2.0f), getIntrinsicWidth() + i, (cm.M(18.33f) / 2.0f) + f2);
                p09 p09Var = (p09) obj3;
                p09Var.e(rectF);
                canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), p09Var.f);
                Drawable drawable4 = (Drawable) obj2;
                drawable4.setBounds(cm.M(3.33f) + i, (int) (f2 - ((drawable4.getIntrinsicHeight() * 0.875f) / 2.0f)), (int) ((drawable4.getIntrinsicWidth() * 0.875f) + cm.M(3.33f) + i), (int) ny6.b(drawable4.getIntrinsicHeight(), 0.875f, 2.0f, f2));
                drawable4.draw(canvas);
                ((y2c) obj).c(cm.M(3.66f) + i + (drawable4.getIntrinsicWidth() * 0.875f), f2, 1.0f, -1, canvas);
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
                return cm.M(18.33f);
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
                return (int) (((y2c) this.c).j() + intrinsicWidth + cm.M(9.66f));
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
                ((Paint) this.d).setAlpha(j6c.p1(i / 255.0f, ((int[]) obj2)[0]));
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

    public sc() {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Rect();
        this.d = new Rect();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setColor(-16777216);
    }

    public sc(bf2 bf2Var, int[] iArr, Paint paint) {
        this.a = (byte) 2;
        this.b = bf2Var;
        this.c = iArr;
        this.d = paint;
    }

    public sc(Context context) {
        this.a = (byte) 0;
        this.d = new hn(new rc(this, (byte) 0), 1200L, i83.h, 0);
        this.b = y40.e(context, 2131231501);
        this.c = y40.e(context, 2131231502);
    }

    public sc(s sVar) {
        this.a = (byte) 3;
        this.d = sVar;
        this.b = new PorterDuffColorFilter(-14013910, PorterDuff.Mode.SRC_IN);
        this.c = new Rect();
    }
}
