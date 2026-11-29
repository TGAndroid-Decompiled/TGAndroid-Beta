package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ulc extends View {
    public tlc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public qnb e;
    public boolean f;
    public lfa h;
    public final mn n;
    public final wlc r;

    public ulc(wlc wlcVar, Context context) {
        super(context);
        this.r = wlcVar;
        this.c = new RectF();
        this.n = new mn(360L, this, r53.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        tlc tlcVar = this.a;
        if (tlcVar != null && (i = this.r.H) != -1 && tlcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tlc tlcVar = this.a;
        wlc wlcVar = this.r;
        setMeasuredDimension(hm.L(wlcVar.r << 1) + tlcVar.a(wlcVar.c) + wlcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
