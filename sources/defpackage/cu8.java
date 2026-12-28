package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.y;
public final class cu8 extends View {
    public final byte a;
    public final Object b;

    public cu8(Context context, wie wieVar) {
        super(context);
        this.a = (byte) 4;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wieVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(aje.Ql, aje.t5, aje.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(nm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 14:
                canvas.save();
                xjb xjbVar = (xjb) this.b;
                canvas.translate(xjbVar.g1.getX() + xjbVar.p0.getX(), xjbVar.g1.getY() + xjbVar.p0.getY());
                njb njbVar = xjbVar.g1;
                njbVar.k(canvas, njbVar.getBounds(), xjbVar.g1.getOver2Alpha());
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
            case 7:
                super.draw(canvas);
                rma rmaVar = (rma) this.b;
                rn0 rn0Var = rmaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - rmaVar.A2.d) - nm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rn0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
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
            case 4:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                l8a l8aVar = (l8a) this.b;
                int[] iArr = l8aVar.K;
                getLocationOnScreen(iArr);
                Rect rect = l8aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                nm.a2(l8aVar.c, rect, l8aVar.M, l8aVar.e);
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
        byte b = this.a;
        int i5 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M = nm.M(64.0f);
                    if (nm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M) {
                        M = premiumPreviewFragment.Y.getMeasuredHeight() + nm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, 1073741824));
                return;
            case 4:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(24.0f));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((oma) obj).O.D1.R, 1073741824));
                return;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((msa) obj).getMeasuredHeight());
                return;
            case 11:
                s7b s7bVar = (s7b) obj;
                if (s7bVar.L) {
                    i3 = (s7bVar.x0().getMeasuredHeight() + s7bVar.M) - nm.M(16.0f);
                } else {
                    int M2 = nm.M(140.0f) + s7bVar.M;
                    if (nm.M(24.0f) + s7bVar.H.getMeasuredHeight() > M2) {
                        i3 = nm.M(24.0f) + s7bVar.H.getMeasuredHeight();
                    } else {
                        i3 = M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 12:
                lab labVar = (lab) obj;
                tab tabVar = labVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - nm.M(4.0f);
                int i6 = tabVar.r3;
                if (i6 > 0) {
                    i5 = nm.M(4.0f) + i6;
                }
                int max = Math.max(i5, (int) (size - Math.min(nm.M(4.0f) + ((labVar.b() - 1) * size2), tabVar.i3 * size2)));
                tabVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), 1073741824));
                return;
            case 15:
                ade adeVar = (ade) obj;
                if (adeVar.L) {
                    i4 = (adeVar.x0().getMeasuredHeight() + adeVar.M) - nm.M(16.0f);
                } else {
                    int M3 = nm.M(140.0f) + adeVar.M;
                    if (nm.M(24.0f) + adeVar.H.getMeasuredHeight() > M3) {
                        i4 = nm.M(24.0f) + adeVar.H.getMeasuredHeight();
                    } else {
                        i4 = M3;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i4 - 0.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                super.setAlpha(f);
                View view2 = ((uue) obj).fragmentView;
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
            case 9:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public cu8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
