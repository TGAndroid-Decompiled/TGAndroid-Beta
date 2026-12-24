package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class lwc extends View {
    public kwc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public dxb e;
    public boolean f;
    public boa h;
    public final gn n;
    public final nwc r;

    public lwc(nwc nwcVar, Context context) {
        super(context);
        this.r = nwcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, a73.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lwc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        kwc kwcVar = this.a;
        if (kwcVar != null && (i = this.r.H) != -1 && kwcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        kwc kwcVar = this.a;
        nwc nwcVar = this.r;
        setMeasuredDimension(bm.M(nwcVar.r << 1) + kwcVar.a(nwcVar.c) + nwcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
