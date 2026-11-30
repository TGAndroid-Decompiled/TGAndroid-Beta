package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
public final class f8a extends View {
    public final byte a = 0;
    public final Paint b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f8a(Activity activity, trb trbVar) {
        super(activity);
        this.c = new fm0(380L, this, v43.h);
        this.b = new Paint(1);
        this.d = trbVar;
        ybc ybcVar = new ybc(true);
        this.e = ybcVar;
        ybcVar.setCallback(this);
        ybcVar.b(-1);
        ybcVar.i = true;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                ((ybc) this.e).d();
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                ((ybc) this.e).e();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        View[] viewPages;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                super.onDraw(canvas);
                int v0 = xrb.v0(xrb.Pe, (trb) obj);
                Paint paint = this.b;
                paint.setColor(v0);
                canvas.drawCircle(width, height, hl.M(19.0f), paint);
                float f = ((fm0) obj2).e;
                float f2 = 1.0f - f;
                if (f2 > 0.0f) {
                    or3.b(canvas, (ybc) obj3, f2 * 1.35f);
                    invalidate();
                }
                if (f > 0.0f) {
                    float M = hl.M(6.666f) * f;
                    float M2 = hl.M(2.666f) * f;
                    canvas.drawRoundRect(width - M, height - M, width + M, height + M, M2, M2, xrb.l0(-1));
                    return;
                }
                return;
            default:
                buc bucVar = (buc) obj3;
                int Z0 = bucVar.Z0();
                Paint paint2 = this.b;
                paint2.setColor(Z0);
                ViewGroup viewGroup = bucVar.W1;
                int[] iArr = (int[]) obj2;
                viewGroup.getLocationInWindow(iArr);
                int[] iArr2 = (int[]) obj;
                getLocationInWindow(iArr2);
                float f3 = iArr[0] - iArr2[0];
                View view = ((umc) viewGroup).getViewPages()[0];
                if (view != null) {
                    i2 = view.getPaddingLeft();
                    i = view.getPaddingRight();
                } else {
                    i = 0;
                    i2 = 0;
                }
                canvas.save();
                canvas.clipRect(i2 + f3, 0.0f, (f3 + viewGroup.getWidth()) - i, getHeight());
                for (View view2 : ((umc) viewGroup).getViewPages()) {
                    if (view2 != null && view2.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(view2.getLeft() + (iArr[0] - iArr2[0]), view2.getTop() + (iArr[1] - iArr2[1]));
                        canvas.concat(view2.getMatrix());
                        canvas.drawRect(view2.getPaddingLeft(), 0.0f, view2.getWidth() - view2.getPaddingRight(), hl.M(100.0f) + view2.getHeight(), paint2);
                        canvas.restore();
                    }
                }
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                or3.d((ybc) this.e, i / 2.0f, i2 / 2.0f, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                if (!super.verifyDrawable(drawable) && (drawable != ((ybc) this.e) || ((fm0) this.c).f)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public f8a(buc bucVar, Context context) {
        super(context);
        this.e = bucVar;
        this.b = new Paint(1);
        this.c = new int[2];
        this.d = new int[2];
    }
}
