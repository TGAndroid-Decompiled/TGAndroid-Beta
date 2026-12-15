package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class etc extends View {
    public dtc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public xub e;
    public boolean f;
    public dma h;
    public final gn n;
    public final gtc r;

    public etc(gtc gtcVar, Context context) {
        super(context);
        this.r = gtcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, f73.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dtc dtcVar = this.a;
        if (dtcVar != null && (i = this.r.H) != -1 && dtcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dtc dtcVar = this.a;
        gtc gtcVar = this.r;
        setMeasuredDimension(bm.M(gtcVar.r << 1) + dtcVar.a(gtcVar.c) + gtcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
