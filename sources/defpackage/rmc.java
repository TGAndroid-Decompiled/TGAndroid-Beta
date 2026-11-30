package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rmc extends View {
    public qmc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mob e;
    public boolean f;
    public lga h;
    public final mm n;
    public final tmc r;

    public rmc(tmc tmcVar, Context context) {
        super(context);
        this.r = tmcVar;
        this.c = new RectF();
        this.n = new mm(360L, this, v43.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rmc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qmc qmcVar = this.a;
        if (qmcVar != null && (i = this.r.H) != -1 && qmcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qmc qmcVar = this.a;
        tmc tmcVar = this.r;
        setMeasuredDimension(hl.M(tmcVar.r << 1) + qmcVar.a(tmcVar.c) + tmcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
