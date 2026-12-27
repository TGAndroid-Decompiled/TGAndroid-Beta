package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class u79 extends View {
    public final byte a;
    public final Object b;

    public u79(Context context, krd krdVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, krdVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ord.Ql, ord.t5, ord.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(an.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                lvb lvbVar = (lvb) this.b;
                canvas.translate(lvbVar.g1.getX() + lvbVar.p0.getX(), lvbVar.g1.getY() + lvbVar.p0.getY());
                cvb cvbVar = lvbVar.g1;
                cvbVar.k(canvas, cvbVar.getBounds(), lvbVar.g1.getOver2Alpha());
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
                bxa bxaVar = (bxa) this.b;
                no0 no0Var = bxaVar.P2;
                no0Var.setBounds(0, (getMeasuredHeight() - bxaVar.A2.d) - an.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                no0Var.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u79.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                fia fiaVar = (fia) this.b;
                int[] iArr = fiaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = fiaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                an.a2(fiaVar.c, rect, fiaVar.M, fiaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((ywa) obj).O.D1.R, 1073741824));
                return;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((k3b) obj).getMeasuredHeight());
                return;
            case 10:
                wib wibVar = (wib) obj;
                if (wibVar.L) {
                    i3 = (wibVar.x0().getMeasuredHeight() + wibVar.M) - an.M(16.0f);
                } else {
                    int M = an.M(140.0f) + wibVar.M;
                    if (an.M(24.0f) + wibVar.H.getMeasuredHeight() > M) {
                        i3 = an.M(24.0f) + wibVar.H.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 11:
                tlb tlbVar = (tlb) obj;
                bmb bmbVar = tlbVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - an.M(4.0f);
                int i6 = bmbVar.r3;
                if (i6 > 0) {
                    i4 = an.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(an.M(4.0f) + ((tlbVar.b() - 1) * size2), bmbVar.i3 * size2)));
                bmbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(40.0f), 1073741824));
                return;
            case 14:
                ild ildVar = (ild) obj;
                if (ildVar.L) {
                    i5 = (ildVar.x0().getMeasuredHeight() + ildVar.M) - an.M(16.0f);
                } else {
                    int M2 = an.M(140.0f) + ildVar.M;
                    if (an.M(24.0f) + ildVar.H.getMeasuredHeight() > M2) {
                        i5 = an.M(24.0f) + ildVar.H.getMeasuredHeight();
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
                View view2 = ((u3e) obj).fragmentView;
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

    public u79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
