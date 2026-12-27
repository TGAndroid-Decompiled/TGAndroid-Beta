package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import org.telegram.messenger.ImageReceiver;
public final class ms5 extends Drawable {
    public static Paint c;
    public final byte a;
    public Object b;

    public ms5(Context context) {
        this.a = (byte) 4;
        this.b = r0;
        Drawable e = w50.e(context, 2131232831);
        e.setColorFilter(new PorterDuffColorFilter(-9063442, PorterDuff.Mode.MULTIPLY));
        Drawable[] drawableArr = {e, context.getResources().getDrawable(2131232832).mutate()};
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                canvas.save();
                ns5 ns5Var = (ns5) this.b;
                canvas.drawPath(ns5Var.I0, ns5Var.f0);
                canvas.restore();
                return;
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.b;
                if (actionBarContainer.h) {
                    Drawable drawable = actionBarContainer.f;
                    if (drawable != null) {
                        drawable.draw(canvas);
                        return;
                    }
                    return;
                }
                Drawable drawable2 = actionBarContainer.d;
                if (drawable2 != null) {
                    drawable2.draw(canvas);
                }
                Drawable drawable3 = actionBarContainer.e;
                if (drawable3 != null && actionBarContainer.n) {
                    drawable3.draw(canvas);
                    return;
                }
                return;
            case 2:
                canvas.save();
                canvas.translate(0.0f, an.M(1.0f));
                nz0 nz0Var = (nz0) this.b;
                nz0Var.Q0.setBounds(getBounds());
                nz0Var.Q0.draw(canvas);
                canvas.restore();
                return;
            case 3:
                Rect bounds = getBounds();
                d65 d65Var = (d65) this.b;
                d65Var.t0.setBounds(bounds.left, bounds.top + d65Var.O1, bounds.right, bounds.bottom);
                d65Var.t0.draw(canvas);
                return;
            case 4:
                Drawable[] drawableArr = (Drawable[]) this.b;
                for (int i = 0; i < drawableArr.length; i++) {
                    drawableArr[i].setBounds(getBounds());
                    drawableArr[i].draw(canvas);
                }
                return;
            case 5:
                z19 z19Var = (z19) this.b;
                Rect bounds2 = getBounds();
                z19Var.d(bounds2.left, 0.0f, bounds2.top, bounds2.right, 0.0f, bounds2.bottom);
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, z19Var.f);
                return;
            case 6:
                canvas.save();
                l24 l24Var = (l24) this.b;
                if (l24Var.getBounds() != null) {
                    canvas.scale(0.8333333f, 0.8333333f, l24Var.getBounds().centerX(), l24Var.getBounds().centerY());
                }
                l24Var.draw(canvas);
                canvas.restore();
                return;
            case 7:
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                ((bvb) this.b).draw(canvas);
                canvas.restore();
                return;
            case 8:
                ImageReceiver imageReceiver = (ImageReceiver) this.b;
                imageReceiver.i0(getBounds());
                imageReceiver.g(canvas);
                return;
            case 9:
                Rect bounds3 = getBounds();
                canvas.drawCircle(bounds3.centerX(), bounds3.centerY(), Math.max(bounds3.width(), bounds3.height()) / 2, (Paint) this.b);
                return;
            default:
                ((eod) this.b).c(getBounds().centerX() - (((eod) this.b).c / 2.0f), getBounds().centerY(), 1.0f, ord.v0(null, ord.A6, false), canvas);
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return an.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicHeight();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicHeight();
            case 7:
                return ((bvb) this.b).getHeight();
            case 8:
                return an.M(30.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return an.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicWidth();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicWidth();
            case 7:
                return ((bvb) this.b).getWidth();
            case 8:
                return an.M(30.0f);
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -2;
            case 1:
                return 0;
            case 2:
                return -2;
            case 3:
                return -3;
            case 4:
            case 5:
                return -2;
            case 6:
                return ((l24) this.b).getOpacity();
            case 7:
            case 8:
            case 9:
            default:
                return -2;
        }
    }

    @Override
    public final void getOutline(Outline outline) {
        switch (this.a) {
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.b;
                if (actionBarContainer.h) {
                    if (actionBarContainer.f != null) {
                        actionBarContainer.d.getOutline(outline);
                        return;
                    }
                    return;
                }
                Drawable drawable = actionBarContainer.d;
                if (drawable != null) {
                    drawable.getOutline(outline);
                    return;
                }
                return;
            default:
                super.getOutline(outline);
                return;
        }
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                ((nz0) this.b).Q0.setAlpha(i);
                return;
            case 3:
                return;
            case 4:
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = (Drawable[]) this.b;
                    if (i2 < drawableArr.length) {
                        drawableArr[i2].setAlpha(i);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 5:
                return;
            case 6:
                ((l24) this.b).setAlpha(i);
                return;
            case 7:
                return;
            case 8:
                ((ImageReceiver) this.b).setAlpha(i / 255.0f);
                return;
            case 9:
            default:
                return;
        }
    }

    @Override
    public final void setBounds(Rect rect) {
        switch (this.a) {
            case 6:
                ((l24) this.b).setBounds(rect);
                return;
            default:
                super.setBounds(rect);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                ((nz0) this.b).Q0.setColorFilter(colorFilter);
                return;
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ((l24) this.b).setColorFilter(colorFilter);
                return;
            case 7:
                return;
            case 8:
                ((ImageReceiver) this.b).r1 = colorFilter;
                return;
            case 9:
            default:
                return;
        }
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                ((l24) this.b).setBounds(i, i2, i3, i4);
                return;
            default:
                super.setBounds(i, i2, i3, i4);
                return;
        }
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void g(int i) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(ColorFilter colorFilter) {
    }

    private final void j(ColorFilter colorFilter) {
    }

    private final void k(ColorFilter colorFilter) {
    }

    private final void l(ColorFilter colorFilter) {
    }

    private final void m(ColorFilter colorFilter) {
    }

    private final void n(ColorFilter colorFilter) {
    }

    private final void o(ColorFilter colorFilter) {
    }

    public ms5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ms5(ActionBarContainer actionBarContainer) {
        this.a = (byte) 1;
        this.b = actionBarContainer;
    }

    public ms5() {
        this.a = (byte) 9;
    }

    public ms5(String str) {
        this.a = (byte) 10;
        this.b = new eod(str.substring(0, !str.isEmpty()), 14.0f, an.o());
    }
}
