package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class hv8 extends View {
    public final byte a;
    public final Object b;

    public hv8(Context context, ysb ysbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, ysbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ctb.Yl, ctb.z5, ctb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(gl.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                ugb ugbVar = (ugb) this.b;
                canvas.translate(ugbVar.d1.getX() + ugbVar.m0.getX(), ugbVar.d1.getY() + ugbVar.m0.getY());
                kgb kgbVar = ugbVar.d1;
                kgbVar.k(canvas, kgbVar.getBounds(), ugbVar.d1.getOver2Alpha());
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
            case 5:
                super.draw(canvas);
                ija ijaVar = (ija) this.b;
                cm0 cm0Var = ijaVar.M2;
                cm0Var.setBounds(0, (getMeasuredHeight() - ijaVar.x2.d) - gl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                cm0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 9:
                super.invalidate();
                ((vra) this.b).S();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 2:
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
            case 2:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                w4a w4aVar = (w4a) this.b;
                int[] iArr = w4aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = w4aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                gl.X1(w4aVar.c, rect, w4aVar.J, w4aVar.e);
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
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(24.0f));
                return;
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 13:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((fja) obj).L.A1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((wpa) obj).getMeasuredHeight());
                return;
            case 10:
                l4b l4bVar = (l4b) obj;
                if (l4bVar.I) {
                    i3 = (l4bVar.o0().getMeasuredHeight() + l4bVar.J) - gl.M(16.0f);
                } else {
                    int M = gl.M(140.0f) + l4bVar.J;
                    if (gl.M(24.0f) + l4bVar.E.getMeasuredHeight() > M) {
                        i3 = gl.M(24.0f) + l4bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                l7b l7bVar = (l7b) obj;
                t7b t7bVar = l7bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - gl.M(4.0f);
                int i6 = t7bVar.o3;
                if (i6 > 0) {
                    i4 = gl.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(gl.M(4.0f) + ((l7bVar.b() - 1) * size2), t7bVar.f3 * size2)));
                t7bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), 1073741824));
                return;
            case 14:
                vmb vmbVar = (vmb) obj;
                if (vmbVar.I) {
                    i5 = (vmbVar.o0().getMeasuredHeight() + vmbVar.J) - gl.M(16.0f);
                } else {
                    int M2 = gl.M(140.0f) + vmbVar.J;
                    if (gl.M(24.0f) + vmbVar.E.getMeasuredHeight() > M2) {
                        i5 = gl.M(24.0f) + vmbVar.E.getMeasuredHeight();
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
                View view2 = ((w4c) obj).fragmentView;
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
            case 7:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public hv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
