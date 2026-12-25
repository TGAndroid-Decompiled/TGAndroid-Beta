package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class l4d extends View {
    public k4d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public t3c e;
    public boolean f;
    public rua h;
    public final io n;
    public final n4d r;

    public l4d(n4d n4dVar, Context context) {
        super(context);
        this.r = n4dVar;
        this.c = new RectF();
        this.n = new io(360L, this, k93.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k4d k4dVar = this.a;
        if (k4dVar != null && (i = this.r.K) != -1 && k4dVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        k4d k4dVar = this.a;
        n4d n4dVar = this.r;
        setMeasuredDimension(cn.M(n4dVar.r << 1) + k4dVar.a(n4dVar.c) + n4dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
