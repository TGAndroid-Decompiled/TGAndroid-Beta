package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class jqc extends View {
    public iqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public asb e;
    public boolean f;
    public nja h;
    public final um n;
    public final lqc r;

    public jqc(lqc lqcVar, Context context) {
        super(context);
        this.r = lqcVar;
        this.c = new RectF();
        this.n = new um(360L, this, j63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        iqc iqcVar = this.a;
        if (iqcVar != null && (i = this.r.H) != -1 && iqcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        iqc iqcVar = this.a;
        lqc lqcVar = this.r;
        setMeasuredDimension(pl.M(lqcVar.r << 1) + iqcVar.a(lqcVar.c) + lqcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
