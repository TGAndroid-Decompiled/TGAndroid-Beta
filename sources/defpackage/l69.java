package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class l69 extends View {
    public final byte a;
    public final Object b;

    public l69(Context context, f6c f6cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, f6cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(j6c.Ql, j6c.t5, j6c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                qtb qtbVar = (qtb) this.b;
                canvas.translate(qtbVar.g1.getX() + qtbVar.p0.getX(), qtbVar.g1.getY() + qtbVar.p0.getY());
                htb htbVar = qtbVar.g1;
                htbVar.k(canvas, htbVar.getBounds(), qtbVar.g1.getOver2Alpha());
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
                tva tvaVar = (tva) this.b;
                rn0 rn0Var = tvaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - tvaVar.A2.d) - cm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l69.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                xga xgaVar = (xga) this.b;
                int[] iArr = xgaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = xgaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cm.Z1(xgaVar.c, rect, xgaVar.M, xgaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((qva) obj).O.D1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((e2b) obj).getMeasuredHeight());
                return;
            case 10:
                fhb fhbVar = (fhb) obj;
                if (fhbVar.L) {
                    i3 = (fhbVar.w0().getMeasuredHeight() + fhbVar.M) - cm.M(16.0f);
                } else {
                    int M = cm.M(140.0f) + fhbVar.M;
                    if (cm.M(24.0f) + fhbVar.H.getMeasuredHeight() > M) {
                        i3 = cm.M(24.0f) + fhbVar.H.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                dkb dkbVar = (dkb) obj;
                lkb lkbVar = dkbVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cm.M(4.0f);
                int i6 = lkbVar.s3;
                if (i6 > 0) {
                    i4 = cm.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(cm.M(4.0f) + ((dkbVar.b() - 1) * size2), lkbVar.j3 * size2)));
                lkbVar.r3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), 1073741824));
                return;
            case 14:
                c0c c0cVar = (c0c) obj;
                if (c0cVar.L) {
                    i5 = (c0cVar.w0().getMeasuredHeight() + c0cVar.M) - cm.M(16.0f);
                } else {
                    int M2 = cm.M(140.0f) + c0cVar.M;
                    if (cm.M(24.0f) + c0cVar.H.getMeasuredHeight() > M2) {
                        i5 = cm.M(24.0f) + c0cVar.H.getMeasuredHeight();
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
                View view2 = ((lic) obj).fragmentView;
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

    public l69(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
