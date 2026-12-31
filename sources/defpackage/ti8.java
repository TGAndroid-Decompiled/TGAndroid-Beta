package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.y;
public final class ti8 extends View {
    public final byte a;
    public final Object b;

    public ti8(Context context, wue wueVar) {
        super(context);
        this.a = (byte) 6;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, wueVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(ave.Ql, ave.t5, ave.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pm.M(5.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 16:
                canvas.save();
                neb nebVar = (neb) this.b;
                canvas.translate(nebVar.g1.getX() + nebVar.p0.getX(), nebVar.g1.getY() + nebVar.p0.getY());
                eeb eebVar = nebVar.g1;
                eebVar.k(canvas, eebVar.getBounds(), nebVar.g1.getOver2Alpha());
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
            case 9:
                super.draw(canvas);
                bia biaVar = (bia) this.b;
                ln0 ln0Var = biaVar.P2;
                ln0Var.setBounds(0, (getMeasuredHeight() - biaVar.A2.d) - pm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ln0Var.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 4:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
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
            case 6:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 8:
                super.onLayout(z, i, i2, i3, i4);
                f4a f4aVar = (f4a) this.b;
                int[] iArr = f4aVar.K;
                getLocationOnScreen(iArr);
                Rect rect = f4aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pm.a2(f4aVar.c, rect, f4aVar.M, f4aVar.e);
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
        byte b = this.a;
        int i5 = 0;
        Object obj = this.b;
        switch (b) {
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M = pm.M(64.0f);
                    if (pm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M) {
                        M = premiumPreviewFragment.Y.getMeasuredHeight() + pm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(24.0f));
                return;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((yha) obj).O.D1.R, 1073741824));
                return;
            case 12:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ona) obj).getMeasuredHeight());
                return;
            case 13:
                n2b n2bVar = (n2b) obj;
                if (n2bVar.L) {
                    i3 = (n2bVar.w0().getMeasuredHeight() + n2bVar.M) - pm.M(16.0f);
                } else {
                    int M2 = pm.M(140.0f) + n2bVar.M;
                    if (pm.M(24.0f) + n2bVar.H.getMeasuredHeight() > M2) {
                        i3 = pm.M(24.0f) + n2bVar.H.getMeasuredHeight();
                    } else {
                        i3 = M2;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 14:
                e5b e5bVar = (e5b) obj;
                l5b l5bVar = e5bVar.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pm.M(4.0f);
                int i6 = l5bVar.r3;
                if (i6 > 0) {
                    i5 = pm.M(4.0f) + i6;
                }
                int max = Math.max(i5, (int) (size - Math.min(pm.M(4.0f) + ((e5bVar.b() - 1) * size2), l5bVar.i3 * size2)));
                l5bVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), i2);
                return;
            case 15:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), 1073741824));
                return;
            case 17:
                zoe zoeVar = (zoe) obj;
                if (zoeVar.L) {
                    i4 = (zoeVar.w0().getMeasuredHeight() + zoeVar.M) - pm.M(16.0f);
                } else {
                    int M3 = pm.M(140.0f) + zoeVar.M;
                    if (pm.M(24.0f) + zoeVar.H.getMeasuredHeight() > M3) {
                        i4 = pm.M(24.0f) + zoeVar.H.getMeasuredHeight();
                    } else {
                        i4 = M3;
                    }
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i4 - 0.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 18:
                super.setAlpha(f);
                View view2 = ((l6f) obj).fragmentView;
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
            case 11:
                super.setTranslationX(f);
                invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public ti8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
