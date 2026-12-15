package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class qz8 extends View {
    public final byte a;
    public final Object b;

    public qz8(Context context, ayb aybVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, aybVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(eyb.Ql, eyb.t5, eyb.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(bm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                xlb xlbVar = (xlb) this.b;
                canvas.translate(xlbVar.d1.getX() + xlbVar.m0.getX(), xlbVar.d1.getY() + xlbVar.m0.getY());
                nlb nlbVar = xlbVar.d1;
                nlbVar.k(canvas, nlbVar.getBounds(), xlbVar.d1.getOver2Alpha());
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
                una unaVar = (una) this.b;
                an0 an0Var = unaVar.M2;
                an0Var.setBounds(0, (getMeasuredHeight() - unaVar.x2.d) - bm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                b9a b9aVar = (b9a) this.b;
                int[] iArr = b9aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = b9aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                bm.Z1(b9aVar.c, rect, b9aVar.J, b9aVar.e);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((rna) obj).L.A1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((iua) obj).getMeasuredHeight());
                return;
            case 10:
                k9b k9bVar = (k9b) obj;
                if (k9bVar.I) {
                    i3 = (k9bVar.q0().getMeasuredHeight() + k9bVar.J) - bm.M(16.0f);
                } else {
                    int M = bm.M(140.0f) + k9bVar.J;
                    if (bm.M(24.0f) + k9bVar.E.getMeasuredHeight() > M) {
                        i3 = bm.M(24.0f) + k9bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                jcb jcbVar = (jcb) obj;
                rcb rcbVar = jcbVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - bm.M(4.0f);
                int i6 = rcbVar.p3;
                if (i6 > 0) {
                    i4 = bm.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(bm.M(4.0f) + ((jcbVar.b() - 1) * size2), rcbVar.g3 * size2)));
                rcbVar.o3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
                return;
            case 14:
                yrb yrbVar = (yrb) obj;
                if (yrbVar.I) {
                    i5 = (yrbVar.q0().getMeasuredHeight() + yrbVar.J) - bm.M(16.0f);
                } else {
                    int M2 = bm.M(140.0f) + yrbVar.J;
                    if (bm.M(24.0f) + yrbVar.E.getMeasuredHeight() > M2) {
                        i5 = bm.M(24.0f) + yrbVar.E.getMeasuredHeight();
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
                View view2 = ((bac) obj).fragmentView;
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

    public qz8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
