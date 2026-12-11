package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class ly8 extends View {
    public final byte a;
    public final Object b;

    public ly8(Context context, ewb ewbVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, ewbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(jwb.Wl, jwb.z5, jwb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(am.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                bkb bkbVar = (bkb) this.b;
                canvas.translate(bkbVar.d1.getX() + bkbVar.m0.getX(), bkbVar.d1.getY() + bkbVar.m0.getY());
                rjb rjbVar = bkbVar.d1;
                rjbVar.k(canvas, rjbVar.getBounds(), bkbVar.d1.getOver2Alpha());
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
                gma gmaVar = (gma) this.b;
                an0 an0Var = gmaVar.M2;
                an0Var.setBounds(0, (getMeasuredHeight() - gmaVar.x2.d) - am.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                an0Var.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                t7a t7aVar = (t7a) this.b;
                int[] iArr = t7aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = t7aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                am.Z1(t7aVar.c, rect, t7aVar.J, t7aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((dma) obj).L.A1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((vsa) obj).getMeasuredHeight());
                return;
            case 10:
                t7b t7bVar = (t7b) obj;
                if (t7bVar.I) {
                    i3 = (t7bVar.q0().getMeasuredHeight() + t7bVar.J) - am.M(16.0f);
                } else {
                    int M = am.M(140.0f) + t7bVar.J;
                    if (am.M(24.0f) + t7bVar.E.getMeasuredHeight() > M) {
                        i3 = am.M(24.0f) + t7bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                sab sabVar = (sab) obj;
                abb abbVar = sabVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - am.M(4.0f);
                int i6 = abbVar.p3;
                if (i6 > 0) {
                    i4 = am.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(am.M(4.0f) + ((sabVar.b() - 1) * size2), abbVar.g3 * size2)));
                abbVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(40.0f), 1073741824));
                return;
            case 14:
                cqb cqbVar = (cqb) obj;
                if (cqbVar.I) {
                    i5 = (cqbVar.q0().getMeasuredHeight() + cqbVar.J) - am.M(16.0f);
                } else {
                    int M2 = am.M(140.0f) + cqbVar.J;
                    if (am.M(24.0f) + cqbVar.E.getMeasuredHeight() > M2) {
                        i5 = am.M(24.0f) + cqbVar.E.getMeasuredHeight();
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
                View view2 = ((z7c) obj).fragmentView;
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

    public ly8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
