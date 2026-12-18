package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class m3d extends View {
    public l3d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public y2c e;
    public boolean f;
    public bua h;
    public final hn n;
    public final o3d r;

    public m3d(o3d o3dVar, Context context) {
        super(context);
        this.r = o3dVar;
        this.c = new RectF();
        this.n = new hn(360L, this, i83.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        l3d l3dVar = this.a;
        if (l3dVar != null && (i = this.r.K) != -1 && l3dVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        l3d l3dVar = this.a;
        o3d o3dVar = this.r;
        setMeasuredDimension(cm.M(o3dVar.r << 1) + l3dVar.a(o3dVar.c) + o3dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
