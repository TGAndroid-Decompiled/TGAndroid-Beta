package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class ox8 extends View {
    public final byte a;
    public final Object b;

    public ox8(Context context, nvb nvbVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, nvbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(svb.Wl, svb.z5, svb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(ul.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                kjb kjbVar = (kjb) this.b;
                canvas.translate(kjbVar.d1.getX() + kjbVar.m0.getX(), kjbVar.d1.getY() + kjbVar.m0.getY());
                ajb ajbVar = kjbVar.d1;
                ajbVar.k(canvas, ajbVar.getBounds(), kjbVar.d1.getOver2Alpha());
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
                qla qlaVar = (qla) this.b;
                um0 um0Var = qlaVar.M2;
                um0Var.setBounds(0, (getMeasuredHeight() - qlaVar.x2.d) - ul.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                um0Var.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                g7a g7aVar = (g7a) this.b;
                int[] iArr = g7aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = g7aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                ul.Y1(g7aVar.c, rect, g7aVar.J, g7aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((nla) obj).L.A1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((gsa) obj).getMeasuredHeight());
                return;
            case 10:
                c7b c7bVar = (c7b) obj;
                if (c7bVar.I) {
                    i3 = (c7bVar.p0().getMeasuredHeight() + c7bVar.J) - ul.M(16.0f);
                } else {
                    int M = ul.M(140.0f) + c7bVar.J;
                    if (ul.M(24.0f) + c7bVar.E.getMeasuredHeight() > M) {
                        i3 = ul.M(24.0f) + c7bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                bab babVar = (bab) obj;
                jab jabVar = babVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - ul.M(4.0f);
                int i6 = jabVar.p3;
                if (i6 > 0) {
                    i4 = ul.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(ul.M(4.0f) + ((babVar.b() - 1) * size2), jabVar.g3 * size2)));
                jabVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(40.0f), 1073741824));
                return;
            case 14:
                kpb kpbVar = (kpb) obj;
                if (kpbVar.I) {
                    i5 = (kpbVar.p0().getMeasuredHeight() + kpbVar.J) - ul.M(16.0f);
                } else {
                    int M2 = ul.M(140.0f) + kpbVar.J;
                    if (ul.M(24.0f) + kpbVar.E.getMeasuredHeight() > M2) {
                        i5 = ul.M(24.0f) + kpbVar.E.getMeasuredHeight();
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
                View view2 = ((l7c) obj).fragmentView;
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

    public ox8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
