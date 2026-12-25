package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class a79 extends View {
    public final byte a;
    public final Object b;

    public a79(Context context, z6c z6cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, z6cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(d7c.Ql, d7c.t5, d7c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cn.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                uub uubVar = (uub) this.b;
                canvas.translate(uubVar.g1.getX() + uubVar.p0.getX(), uubVar.g1.getY() + uubVar.p0.getY());
                kub kubVar = uubVar.g1;
                kubVar.k(canvas, kubVar.getBounds(), uubVar.g1.getOver2Alpha());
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
                jwa jwaVar = (jwa) this.b;
                qo0 qo0Var = jwaVar.P2;
                qo0Var.setBounds(0, (getMeasuredHeight() - jwaVar.A2.d) - cn.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                qo0Var.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                mha mhaVar = (mha) this.b;
                int[] iArr = mhaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = mhaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cn.a2(mhaVar.c, rect, mhaVar.M, mhaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((gwa) obj).O.D1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((s2b) obj).getMeasuredHeight());
                return;
            case 10:
                eib eibVar = (eib) obj;
                if (eibVar.L) {
                    i3 = (eibVar.x0().getMeasuredHeight() + eibVar.M) - cn.M(16.0f);
                } else {
                    int M = cn.M(140.0f) + eibVar.M;
                    if (cn.M(24.0f) + eibVar.H.getMeasuredHeight() > M) {
                        i3 = cn.M(24.0f) + eibVar.H.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                blb blbVar = (blb) obj;
                jlb jlbVar = blbVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cn.M(4.0f);
                int i6 = jlbVar.r3;
                if (i6 > 0) {
                    i4 = cn.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(cn.M(4.0f) + ((blbVar.b() - 1) * size2), jlbVar.i3 * size2)));
                jlbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), 1073741824));
                return;
            case 14:
                x0c x0cVar = (x0c) obj;
                if (x0cVar.L) {
                    i5 = (x0cVar.x0().getMeasuredHeight() + x0cVar.M) - cn.M(16.0f);
                } else {
                    int M2 = cn.M(140.0f) + x0cVar.M;
                    if (cn.M(24.0f) + x0cVar.H.getMeasuredHeight() > M2) {
                        i5 = cn.M(24.0f) + x0cVar.H.getMeasuredHeight();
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
                View view2 = ((gjc) obj).fragmentView;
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

    public a79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
