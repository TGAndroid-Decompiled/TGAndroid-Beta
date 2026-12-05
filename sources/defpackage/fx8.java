package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
public final class fx8 extends View {
    public final byte a;
    public final Object b;

    public fx8(Context context, hvb hvbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, hvbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(lvb.Yl, lvb.z5, lvb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pl.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                bjb bjbVar = (bjb) this.b;
                canvas.translate(bjbVar.d1.getX() + bjbVar.m0.getX(), bjbVar.d1.getY() + bjbVar.m0.getY());
                rib ribVar = bjbVar.d1;
                ribVar.k(canvas, ribVar.getBounds(), bjbVar.d1.getOver2Alpha());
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
                fla flaVar = (fla) this.b;
                pm0 pm0Var = flaVar.M2;
                pm0Var.setBounds(0, (getMeasuredHeight() - flaVar.x2.d) - pl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                pm0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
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
    public final void onDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                v6a v6aVar = (v6a) this.b;
                int[] iArr = v6aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = v6aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pl.Y1(v6aVar.c, rect, v6aVar.J, v6aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(24.0f));
                return;
            case 3:
            case 4:
            case 5:
            case 7:
            case 12:
            default:
                super.onMeasure(i, i2);
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((cla) obj).L.A1.R, 1073741824));
                return;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((tra) obj).getMeasuredHeight());
                return;
            case 9:
                t6b t6bVar = (t6b) obj;
                if (t6bVar.I) {
                    i3 = (t6bVar.p0().getMeasuredHeight() + t6bVar.J) - pl.M(16.0f);
                } else {
                    int M = pl.M(140.0f) + t6bVar.J;
                    if (pl.M(24.0f) + t6bVar.E.getMeasuredHeight() > M) {
                        i3 = pl.M(24.0f) + t6bVar.E.getMeasuredHeight();
                    } else {
                        i3 = M;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 10:
                s9b s9bVar = (s9b) obj;
                aab aabVar = s9bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pl.M(4.0f);
                int i6 = aabVar.o3;
                if (i6 > 0) {
                    i4 = pl.M(4.0f) + i6;
                } else {
                    i4 = 0;
                }
                int max = Math.max(i4, (int) (size - Math.min(pl.M(4.0f) + ((s9bVar.b() - 1) * size2), aabVar.f3 * size2)));
                aabVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), 1073741824));
                return;
            case 13:
                cpb cpbVar = (cpb) obj;
                if (cpbVar.I) {
                    i5 = (cpbVar.p0().getMeasuredHeight() + cpbVar.J) - pl.M(16.0f);
                } else {
                    int M2 = pl.M(140.0f) + cpbVar.J;
                    if (pl.M(24.0f) + cpbVar.E.getMeasuredHeight() > M2) {
                        i5 = pl.M(24.0f) + cpbVar.E.getMeasuredHeight();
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
            case 14:
                super.setAlpha(f);
                View view2 = ((f7c) obj).fragmentView;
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

    public fx8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
