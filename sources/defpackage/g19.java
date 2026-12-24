package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class g19 extends View {
    public final byte a;
    public final Object b;

    public g19(Context context, k0c k0cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, k0cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(p0c.Ql, p0c.t5, p0c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(bm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                xnb xnbVar = (xnb) this.b;
                canvas.translate(xnbVar.d1.getX() + xnbVar.m0.getX(), xnbVar.d1.getY() + xnbVar.m0.getY());
                onb onbVar = xnbVar.d1;
                onbVar.k(canvas, onbVar.getBounds(), xnbVar.d1.getOver2Alpha());
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 6:
                super.draw(canvas);
                tpa tpaVar = (tpa) this.b;
                ym0 ym0Var = tpaVar.M2;
                ym0Var.setBounds(0, (getMeasuredHeight() - tpaVar.x2.d) - bm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ym0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                ((CheckBoxBase) this.b).l = true;
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g19.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                yaa yaaVar = (yaa) this.b;
                int[] iArr = yaaVar.H;
                getLocationOnScreen(iArr);
                Rect rect = yaaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                bm.a2(yaaVar.c, rect, yaaVar.J, yaaVar.e);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(24.0f));
                return;
            case 4:
            case 5:
            case 6:
            case 8:
            case 13:
            default:
                super.onMeasure(i, i2);
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((qpa) obj).L.A1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((bwa) obj).getMeasuredHeight());
                return;
            case 10:
                fbb fbbVar = (fbb) obj;
                if (fbbVar.I) {
                    i3 = (fbbVar.q0().getMeasuredHeight() + fbbVar.J) - bm.M(16.0f);
                } else {
                    int M = bm.M(140.0f) + fbbVar.J;
                    if (bm.M(24.0f) + fbbVar.E.getMeasuredHeight() > M) {
                        i3 = bm.M(24.0f) + fbbVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                feb febVar = (feb) obj;
                neb nebVar = febVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - bm.M(4.0f);
                int i6 = nebVar.o3;
                if (i6 > 0) {
                    i4 = bm.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(bm.M(4.0f) + ((febVar.b() - 1) * size2), nebVar.f3 * size2)));
                nebVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
                return;
            case 14:
                hub hubVar = (hub) obj;
                if (hubVar.I) {
                    i5 = (hubVar.q0().getMeasuredHeight() + hubVar.J) - bm.M(16.0f);
                } else {
                    int M2 = bm.M(140.0f) + hubVar.J;
                    if (bm.M(24.0f) + hubVar.E.getMeasuredHeight() > M2) {
                        i5 = bm.M(24.0f) + hubVar.E.getMeasuredHeight();
                    } else {
                        i5 = M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i5 - 0.0f), 1073741824));
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 15:
                super.setAlpha(f);
                View view2 = ((scc) obj).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public g19(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
