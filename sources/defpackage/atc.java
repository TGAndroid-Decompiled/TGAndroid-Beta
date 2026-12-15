package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class atc extends View {
    public zsc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public tub e;
    public boolean f;
    public ama h;
    public final gn n;
    public final ctc r;

    public atc(ctc ctcVar, Context context) {
        super(context);
        this.r = ctcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, f73.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.atc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        zsc zscVar = this.a;
        if (zscVar != null && (i = this.r.H) != -1 && zscVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zsc zscVar = this.a;
        ctc ctcVar = this.r;
        setMeasuredDimension(bm.M(ctcVar.r << 1) + zscVar.a(ctcVar.c) + ctcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
