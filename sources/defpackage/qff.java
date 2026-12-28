package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class qff extends View {
    public pff a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public qfe e;
    public boolean f;
    public zka h;
    public final sn n;
    public final sff r;

    public qff(sff sffVar, Context context) {
        super(context);
        this.r = sffVar;
        this.c = new RectF();
        this.n = new sn(360L, this, h63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qff.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        pff pffVar = this.a;
        if (pffVar != null && (i = this.r.K) != -1 && pffVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pff pffVar = this.a;
        sff sffVar = this.r;
        setMeasuredDimension(nm.M(sffVar.r << 1) + pffVar.a(sffVar.c) + sffVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
