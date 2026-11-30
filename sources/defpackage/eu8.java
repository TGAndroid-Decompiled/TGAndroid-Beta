package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class eu8 extends View {
    public final byte a;
    public final Object b;

    public eu8(Context context, trb trbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, trbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(xrb.Yl, xrb.z5, xrb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(hl.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                qfb qfbVar = (qfb) this.b;
                canvas.translate(qfbVar.d1.getX() + qfbVar.m0.getX(), qfbVar.d1.getY() + qfbVar.m0.getY());
                gfb gfbVar = qfbVar.d1;
                gfbVar.k(canvas, gfbVar.getBounds(), qfbVar.d1.getOver2Alpha());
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
                dia diaVar = (dia) this.b;
                rl0 rl0Var = diaVar.Q2;
                rl0Var.setBounds(0, (getMeasuredHeight() - diaVar.B2.d) - hl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rl0Var.draw(canvas);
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
                ((rqa) this.b).S();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                u3a u3aVar = (u3a) this.b;
                int[] iArr = u3aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = u3aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                hl.X1(u3aVar.c, rect, u3aVar.J, u3aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((aia) obj).L.E1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((poa) obj).getMeasuredHeight());
                return;
            case 10:
                h3b h3bVar = (h3b) obj;
                if (h3bVar.I) {
                    i3 = (h3bVar.o0().getMeasuredHeight() + h3bVar.J) - hl.M(16.0f);
                } else {
                    int M = hl.M(140.0f) + h3bVar.J;
                    if (hl.M(24.0f) + h3bVar.E.getMeasuredHeight() > M) {
                        i3 = hl.M(24.0f) + h3bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                g6b g6bVar = (g6b) obj;
                o6b o6bVar = g6bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - hl.M(4.0f);
                int i6 = o6bVar.o3;
                if (i6 > 0) {
                    i4 = hl.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(hl.M(4.0f) + ((g6bVar.b() - 1) * size2), o6bVar.f3 * size2)));
                o6bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), 1073741824));
                return;
            case 14:
                qlb qlbVar = (qlb) obj;
                if (qlbVar.I) {
                    i5 = (qlbVar.o0().getMeasuredHeight() + qlbVar.J) - hl.M(16.0f);
                } else {
                    int M2 = hl.M(140.0f) + qlbVar.J;
                    if (hl.M(24.0f) + qlbVar.E.getMeasuredHeight() > M2) {
                        i5 = hl.M(24.0f) + qlbVar.E.getMeasuredHeight();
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
                View view2 = ((r3c) obj).fragmentView;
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

    public eu8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
