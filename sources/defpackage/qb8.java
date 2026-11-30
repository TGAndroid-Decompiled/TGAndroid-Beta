package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class qb8 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public Object c;
    public View d;
    public View e;
    public Object f;
    public final Object h;

    public qb8(vna vnaVar, Context context) {
        super(context);
        this.h = vnaVar;
        this.c = new qoa[2];
        setClipChildren(false);
    }

    public final qoa a() {
        qoa qoaVar = new qoa(getContext());
        qoaVar.setGravity(17);
        qoaVar.setTextSize(14);
        qoaVar.setTextColor(((vna) this.h).l0);
        addView(qoaVar, que.e(-2, -2, 51));
        return qoaVar;
    }

    public final void b(int i) {
        vna vnaVar = (vna) this.h;
        qoa[] qoaVarArr = (qoa[]) this.c;
        if (qoaVarArr[i] != null) {
            return;
        }
        qoa qoaVar = new qoa(getContext());
        qoaVar.setGravity(17);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(17);
        qoaVar.setTextColor(vnaVar.k0);
        qoaVar.setEmojiColor(vnaVar.k0);
        qoaVar.setDrawablePadding(gl.M(4.0f));
        qoaVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        qoaVar.setRightDrawableTopPadding(-gl.M(1.0f));
        qoaVarArr[i] = qoaVar;
        addView(qoaVar, 0, que.e(-2, -2, 51));
    }

    public final void c(CharSequence charSequence) {
        this.f = charSequence;
        qoa qoaVar = (qoa) this.e;
        int i = 8;
        if (qoaVar != null) {
            qoaVar.animate().cancel();
            ((qoa) this.e).setVisibility(8);
        }
        qoa qoaVar2 = (qoa) this.d;
        if (qoaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            qoaVar2 = a();
            this.d = qoaVar2;
        }
        qoaVar2.animate().cancel();
        ((qoa) this.d).setAlpha(1.0f);
        ((qoa) this.d).setTranslationY(0.0f);
        ((qoa) this.d).k(charSequence);
        qoa qoaVar3 = (qoa) this.d;
        if (!TextUtils.isEmpty(charSequence)) {
            i = 0;
        }
        qoaVar3.setVisibility(i);
        requestLayout();
    }

    public final void d() {
        qoa[] qoaVarArr;
        vna vnaVar = (vna) this.h;
        for (qoa qoaVar : (qoa[]) this.c) {
            if (qoaVar != null) {
                qoaVar.setTextColor(vnaVar.k0);
                qoaVar.setEmojiColor(vnaVar.k0);
            }
        }
        qoa qoaVar2 = (qoa) this.d;
        if (qoaVar2 != null) {
            qoaVar2.setTextColor(vnaVar.l0);
        }
        qoa qoaVar3 = (qoa) this.e;
        if (qoaVar3 != null) {
            qoaVar3.setTextColor(vnaVar.l0);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int textHeight;
        switch (this.a) {
            case 1:
                int i5 = i3 - i;
                int i6 = i4 - i2;
                qoa qoaVar = (qoa) this.d;
                if (qoaVar != null && qoaVar.getVisibility() != 8) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qoa[] qoaVarArr = (qoa[]) this.c;
                for (qoa qoaVar2 : qoaVarArr) {
                    if (qoaVar2 != null && qoaVar2.getVisibility() != 8) {
                        if (z2) {
                            textHeight = gl.M(5.0f) + (((i6 / 2) - qoaVar2.getTextHeight()) / 2);
                        } else {
                            textHeight = (i6 - qoaVar2.getTextHeight()) / 2;
                        }
                        int measuredWidth = (i5 - qoaVar2.getMeasuredWidth()) / 2;
                        int paddingTop = textHeight - qoaVar2.getPaddingTop();
                        qoaVar2.layout(measuredWidth, paddingTop, qoaVar2.getMeasuredWidth() + measuredWidth, qoaVar2.getMeasuredHeight() + paddingTop);
                    }
                }
                if (z2) {
                    qoa[] qoaVarArr2 = {(qoa) this.d, (qoa) this.e};
                    for (int i7 = 0; i7 < 2; i7++) {
                        qoa qoaVar3 = qoaVarArr2[i7];
                        if (qoaVar3 != null && qoaVar3.getVisibility() != 8) {
                            int i8 = i6 / 2;
                            int textHeight2 = (((i8 - qoaVar3.getTextHeight()) / 2) + i8) - gl.M(2.0f);
                            int measuredWidth2 = (i5 - qoaVar3.getMeasuredWidth()) / 2;
                            qoaVar3.layout(measuredWidth2, textHeight2, qoaVar3.getMeasuredWidth() + measuredWidth2, qoaVar3.getTextHeight() + textHeight2);
                        }
                    }
                }
                int childCount = getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt != qoaVarArr[0] && childAt != qoaVarArr[1] && childAt != ((qoa) this.d) && childAt != ((qoa) this.e) && childAt.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int i10 = layoutParams.leftMargin;
                        int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
                    }
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                int max = Math.max(0, size - (this.b << 1));
                qoa[] qoaVarArr = (qoa[]) this.c;
                for (qoa qoaVar : qoaVarArr) {
                    if (qoaVar != null && qoaVar.getVisibility() != 8) {
                        qoaVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(qoaVar.getPaddingBottom() + qoaVar.getPaddingTop() + gl.M(24.0f), Integer.MIN_VALUE));
                    }
                }
                qoa qoaVar2 = (qoa) this.d;
                if (qoaVar2 != null && qoaVar2.getVisibility() != 8) {
                    ((qoa) this.d).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
                }
                qoa qoaVar3 = (qoa) this.e;
                if (qoaVar3 != null && qoaVar3.getVisibility() != 8) {
                    ((qoa) this.e).measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
                }
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt != qoaVarArr[0] && childAt != qoaVarArr[1] && childAt != ((qoa) this.d) && childAt != ((qoa) this.e) && childAt.getVisibility() != 8) {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
                setMeasuredDimension(size, size2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        qb8 qb8Var;
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                rb8 rb8Var = (rb8) this.h;
                qb8[] qb8VarArr = rb8Var.n;
                if (rb8Var.s && (qb8Var = qb8VarArr[0]) == this) {
                    rb8Var.h.i(Math.abs(qb8Var.getTranslationX()) / qb8VarArr[0].getMeasuredWidth(), qb8VarArr[1].b);
                    return;
                }
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    public qb8(rb8 rb8Var, Context context) {
        super(context);
        this.h = rb8Var;
    }
}
