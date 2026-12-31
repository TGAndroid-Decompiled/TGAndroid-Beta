package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;
public final class g05 extends ViewGroup {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;

    public g05(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                super(context);
                this.c = new Paint(1);
                setClipToPadding(false);
                return;
            default:
                this.c = new HashMap();
                this.d = t43.h;
                return;
        }
    }

    public final boolean a() {
        View view = (View) this.d;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                int paddingBottom = getPaddingBottom();
                float V1 = pm.V1(0.1f, 0.75f, pm.T0(paddingBottom));
                int v0 = ave.v0(null, ave.xi, false);
                int l = en2.l(ave.q1(V1, ave.v0(null, ave.X5, false)), v0);
                Paint paint = (Paint) this.c;
                paint.setColor(v0);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - paddingBottom, paint);
                paint.setColor(l);
                canvas.drawRect(0.0f, getMeasuredHeight() - paddingBottom, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        switch (this.a) {
            case 0:
                HashMap hashMap = (HashMap) this.c;
                int i6 = i3 - i;
                int M = pm.M(6.0f);
                int M2 = pm.M(28.0f);
                boolean z2 = this.b;
                this.b = false;
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < getChildCount(); i9++) {
                    View childAt = getChildAt(i9);
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i7 > 0 && i7 + measuredWidth > i6) {
                        i8 += M2 + M;
                        i7 = 0;
                    }
                    if (childAt.getVisibility() != 8) {
                        int[] iArr = (int[]) hashMap.get(childAt);
                        childAt.layout(i7, i8, i7 + measuredWidth, i8 + M2);
                        if (z2 && iArr != null && ((i5 = iArr[0]) != i7 || iArr[1] != i8)) {
                            childAt.setTranslationX(childAt.getTranslationX() + (i5 - i7));
                            childAt.setTranslationY(childAt.getTranslationY() + (iArr[1] - i8));
                            childAt.animate().translationX(0.0f).translationY(0.0f).setStartDelay(0L).setDuration(240L).setInterpolator((t43) this.d).start();
                        }
                        hashMap.put(childAt, new int[]{i7, i8});
                    }
                    i7 += measuredWidth + M;
                }
                return;
            default:
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt2 = getChildAt(i10);
                    childAt2.layout(0, 0, childAt2.getMeasuredWidth(), childAt2.getMeasuredHeight());
                }
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        switch (this.a) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int M = pm.M(6.0f);
                int M2 = pm.M(28.0f);
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < getChildCount(); i9++) {
                    View childAt = getChildAt(i9);
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M2, 1073741824));
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i7 > 0 && i7 + measuredWidth > size) {
                        i8++;
                        i7 = 0;
                    }
                    if (i8 < 3) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    childAt.setVisibility(i4);
                    i7 += measuredWidth + M;
                }
                if (getChildCount() == 0) {
                    i3 = 0;
                } else {
                    i3 = i8 + 1;
                }
                int min = Math.min(3, i3);
                if (min != 0) {
                    i6 = vp1.i(min, 1, M, M2 * min);
                }
                setMeasuredDimension(size, i6);
                return;
            default:
                boolean a = a();
                int size2 = View.MeasureSpec.getSize(i);
                if (a) {
                    i5 = getPaddingBottom() + pm.M(44.0f);
                } else {
                    i5 = 0;
                }
                setMeasuredDimension(size2, i5);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                int childCount = getChildCount();
                while (i6 < childCount) {
                    getChildAt(i6).measure(makeMeasureSpec, makeMeasureSpec2);
                    i6++;
                }
                if (this.b != a) {
                    this.b = a;
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(this);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 1:
                super.onViewAdded(view);
                this.d = view;
                return;
            default:
                super.onViewAdded(view);
                return;
        }
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.setPadding(i, i2, i3, i4);
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    getChildAt(i5).setPadding(i, i2, i3, i4);
                }
                return;
            default:
                super.setPadding(i, i2, i3, i4);
                return;
        }
    }
}
