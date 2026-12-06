package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class qqc extends View {
    public pqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public hsb e;
    public boolean f;
    public yja h;
    public final zm n;
    public final sqc r;

    public qqc(sqc sqcVar, Context context) {
        super(context);
        this.r = sqcVar;
        this.c = new RectF();
        this.n = new zm(360L, this, n63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        pqc pqcVar = this.a;
        if (pqcVar != null && (i = this.r.H) != -1 && pqcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pqc pqcVar = this.a;
        sqc sqcVar = this.r;
        setMeasuredDimension(ul.M(sqcVar.r << 1) + pqcVar.a(sqcVar.c) + sqcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
