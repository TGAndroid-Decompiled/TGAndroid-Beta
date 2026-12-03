package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class soc extends View {
    public roc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mqb e;
    public boolean f;
    public fia h;
    public final tm n;
    public final uoc r;

    public soc(uoc uocVar, Context context) {
        super(context);
        this.r = uocVar;
        this.c = new RectF();
        this.n = new tm(360L, this, j63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.soc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        roc rocVar = this.a;
        if (rocVar != null && (i = this.r.H) != -1 && rocVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        roc rocVar = this.a;
        uoc uocVar = this.r;
        setMeasuredDimension(ol.M(uocVar.r << 1) + rocVar.a(uocVar.c) + uocVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
