package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import org.telegram.messenger.ImageReceiver;
public final class rm5 extends Drawable {
    public final byte a;
    public final Object b;

    public rm5(Context context) {
        this.a = (byte) 4;
        this.b = r0;
        Drawable e = o40.e(context, 2131232826);
        e.setColorFilter(new PorterDuffColorFilter(-9063442, PorterDuff.Mode.MULTIPLY));
        Drawable[] drawableArr = {e, context.getResources().getDrawable(2131232827).mutate()};
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                canvas.save();
                sm5 sm5Var = (sm5) obj;
                canvas.drawPath(sm5Var.F0, sm5Var.c0);
                canvas.restore();
                return;
            case 1:
                ActionBarContainer actionBarContainer = (ActionBarContainer) obj;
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
                canvas.translate(0.0f, bm.M(1.0f));
                fy0 fy0Var = (fy0) obj;
                fy0Var.N0.setBounds(getBounds());
                fy0Var.N0.draw(canvas);
                canvas.restore();
                return;
            case 3:
                Rect bounds = getBounds();
                w05 w05Var = (w05) obj;
                w05Var.q0.setBounds(bounds.left, bounds.top + w05Var.I1, bounds.right, bounds.bottom);
                w05Var.q0.draw(canvas);
                return;
            case 4:
                Drawable[] drawableArr = (Drawable[]) obj;
                for (int i = 0; i < drawableArr.length; i++) {
                    drawableArr[i].setBounds(getBounds());
                    drawableArr[i].draw(canvas);
                }
                return;
            case 5:
                rt8 rt8Var = (rt8) obj;
                Rect bounds2 = getBounds();
                rt8Var.d(bounds2.left, 0.0f, bounds2.top, bounds2.right, 0.0f, bounds2.bottom);
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, rt8Var.f);
                return;
            case 6:
                canvas.save();
                ky3 ky3Var = (ky3) obj;
                if (ky3Var.getBounds() != null) {
                    canvas.scale(0.8333333f, 0.8333333f, ky3Var.getBounds().centerX(), ky3Var.getBounds().centerY());
                }
                ky3Var.draw(canvas);
                canvas.restore();
                return;
            case 7:
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
                ((clb) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                imageReceiver.j0(getBounds());
                imageReceiver.h(canvas, null);
                return;
            default:
                ((mub) obj).c(getBounds().centerX() - (((mub) obj).c / 2.0f), getBounds().centerY(), 1.0f, vxb.v0(null, vxb.A6, false), canvas);
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return bm.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicHeight();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicHeight();
            case 7:
                return ((clb) this.b).getHeight();
            case 8:
                return bm.M(30.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return bm.M(20.0f);
            case 3:
            case 5:
            case 6:
            default:
                return super.getIntrinsicWidth();
            case 4:
                return ((Drawable[]) this.b)[0].getIntrinsicWidth();
            case 7:
                return ((clb) this.b).getWidth();
            case 8:
                return bm.M(30.0f);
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
                return ((ky3) this.b).getOpacity();
            case 7:
            case 8:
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
                return;
            case 2:
                ((fy0) obj).N0.setAlpha(i);
                return;
            case 3:
                return;
            case 4:
                int i2 = 0;
                while (true) {
                    Drawable[] drawableArr = (Drawable[]) obj;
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
                ((ky3) obj).setAlpha(i);
                return;
            case 7:
                return;
            case 8:
                ((ImageReceiver) obj).setAlpha(i / 255.0f);
                return;
            default:
                return;
        }
    }

    @Override
    public final void setBounds(Rect rect) {
        switch (this.a) {
            case 6:
                ((ky3) this.b).setBounds(rect);
                return;
            default:
                super.setBounds(rect);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
                return;
            case 2:
                ((fy0) obj).N0.setColorFilter(colorFilter);
                return;
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                ((ky3) obj).setColorFilter(colorFilter);
                return;
            case 7:
                return;
            case 8:
                ((ImageReceiver) obj).p1 = colorFilter;
                return;
            default:
                return;
        }
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                ((ky3) this.b).setBounds(i, i2, i3, i4);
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

    private final void g(ColorFilter colorFilter) {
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

    public rm5(ActionBarContainer actionBarContainer) {
        this.a = (byte) 1;
        this.b = actionBarContainer;
    }

    public rm5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public rm5(String str) {
        this.a = (byte) 9;
        this.b = new mub(str.substring(0, !str.isEmpty()), 14.0f, bm.o());
    }
}
