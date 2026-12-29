package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class njf extends View {
    public mjf a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mie e;
    public boolean f;
    public uma h;
    public final sn n;
    public final pjf r;

    public njf(pjf pjfVar, Context context) {
        super(context);
        this.r = pjfVar;
        this.c = new RectF();
        this.n = new sn(360L, this, i63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.njf.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mjf mjfVar = this.a;
        if (mjfVar != null && (i = this.r.K) != -1 && mjfVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mjf mjfVar = this.a;
        pjf pjfVar = this.r;
        setMeasuredDimension(nm.M(pjfVar.r << 1) + mjfVar.a(pjfVar.c) + pjfVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
