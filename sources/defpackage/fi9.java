package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
public final class fi9 extends View {
    public final byte a;
    public final Object b;

    public fi9(Context context, wqb wqbVar) {
        super(context);
        this.a = (byte) 1;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wqbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(brb.Yl, brb.z5, brb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(hm.L(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                seb sebVar = (seb) this.b;
                canvas.translate(sebVar.d1.getX() + sebVar.m0.getX(), sebVar.d1.getY() + sebVar.m0.getY());
                ieb iebVar = sebVar.d1;
                iebVar.k(canvas, iebVar.getBounds(), sebVar.d1.getOver2Alpha());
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
            case 4:
                super.draw(canvas);
                dha dhaVar = (dha) this.b;
                rm0 rm0Var = dhaVar.Q2;
                rm0Var.setBounds(0, (getMeasuredHeight() - dhaVar.B2.d) - hm.L(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 8:
                super.invalidate();
                ((rpa) this.b).S();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 1:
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
            case 1:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi9.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                v2a v2aVar = (v2a) this.b;
                int[] iArr = v2aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = v2aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                hm.V1(v2aVar.c, rect, v2aVar.J, v2aVar.e);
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
            case 1:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(24.0f));
                return;
            case 2:
            case 3:
            case 4:
            case 6:
            case 8:
            case 12:
            default:
                super.onMeasure(i, i2);
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((aha) obj).L.E1.R, 1073741824));
                return;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((rna) obj).getMeasuredHeight());
                return;
            case 9:
                h2b h2bVar = (h2b) obj;
                if (h2bVar.I) {
                    i3 = (h2bVar.p0().getMeasuredHeight() + h2bVar.J) - hm.L(16.0f);
                } else {
                    int L = hm.L(140.0f) + h2bVar.J;
                    if (hm.L(24.0f) + h2bVar.E.getMeasuredHeight() > L) {
                        i3 = hm.L(24.0f) + h2bVar.E.getMeasuredHeight();
                    } else {
                        i3 = L;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 10:
                h5b h5bVar = (h5b) obj;
                p5b p5bVar = h5bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - hm.L(4.0f);
                int i6 = p5bVar.o3;
                if (i6 > 0) {
                    i4 = hm.L(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(hm.L(4.0f) + ((h5bVar.b() - 1) * size2), p5bVar.f3 * size2)));
                p5bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(40.0f), 1073741824));
                return;
            case 13:
                tkb tkbVar = (tkb) obj;
                if (tkbVar.I) {
                    i5 = (tkbVar.p0().getMeasuredHeight() + tkbVar.J) - hm.L(16.0f);
                } else {
                    int L2 = hm.L(140.0f) + tkbVar.J;
                    if (hm.L(24.0f) + tkbVar.E.getMeasuredHeight() > L2) {
                        i5 = hm.L(24.0f) + tkbVar.E.getMeasuredHeight();
                    } else {
                        i5 = L2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i5 - 0.0f), 1073741824));
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 14:
                super.setAlpha(f);
                View view = ((u2c) this.b).fragmentView;
                if (view != null) {
                    view.invalidate();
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
            case 6:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public fi9(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
