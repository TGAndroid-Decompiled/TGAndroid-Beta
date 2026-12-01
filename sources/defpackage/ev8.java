package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class ev8 extends View {
    public final byte a;
    public final Object b;

    public ev8(Context context, vsb vsbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, vsbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(zsb.Yl, zsb.z5, zsb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(gl.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                rgb rgbVar = (rgb) this.b;
                canvas.translate(rgbVar.d1.getX() + rgbVar.m0.getX(), rgbVar.d1.getY() + rgbVar.m0.getY());
                hgb hgbVar = rgbVar.d1;
                hgbVar.k(canvas, hgbVar.getBounds(), rgbVar.d1.getOver2Alpha());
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
                fja fjaVar = (fja) this.b;
                cm0 cm0Var = fjaVar.M2;
                cm0Var.setBounds(0, (getMeasuredHeight() - fjaVar.x2.d) - gl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
                ((sra) this.b).S();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                t4a t4aVar = (t4a) this.b;
                int[] iArr = t4aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = t4aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                gl.X1(t4aVar.c, rect, t4aVar.J, t4aVar.e);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((cja) obj).L.A1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((tpa) obj).getMeasuredHeight());
                return;
            case 10:
                i4b i4bVar = (i4b) obj;
                if (i4bVar.I) {
                    i3 = (i4bVar.o0().getMeasuredHeight() + i4bVar.J) - gl.M(16.0f);
                } else {
                    int M = gl.M(140.0f) + i4bVar.J;
                    if (gl.M(24.0f) + i4bVar.E.getMeasuredHeight() > M) {
                        i3 = gl.M(24.0f) + i4bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                i7b i7bVar = (i7b) obj;
                q7b q7bVar = i7bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - gl.M(4.0f);
                int i6 = q7bVar.o3;
                if (i6 > 0) {
                    i4 = gl.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(gl.M(4.0f) + ((i7bVar.b() - 1) * size2), q7bVar.f3 * size2)));
                q7bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), 1073741824));
                return;
            case 14:
                smb smbVar = (smb) obj;
                if (smbVar.I) {
                    i5 = (smbVar.o0().getMeasuredHeight() + smbVar.J) - gl.M(16.0f);
                } else {
                    int M2 = gl.M(140.0f) + smbVar.J;
                    if (gl.M(24.0f) + smbVar.E.getMeasuredHeight() > M2) {
                        i5 = gl.M(24.0f) + smbVar.E.getMeasuredHeight();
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
                View view2 = ((t4c) obj).fragmentView;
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

    public ev8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
