package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rrf extends View {
    public qrf a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public ore e;
    public boolean f;
    public jga h;
    public final un n;
    public final trf r;

    public rrf(trf trfVar, Context context) {
        super(context);
        this.r = trfVar;
        this.c = new RectF();
        this.n = new un(360L, this, t43.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrf.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qrf qrfVar = this.a;
        if (qrfVar != null && (i = this.r.K) != -1 && qrfVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qrf qrfVar = this.a;
        trf trfVar = this.r;
        setMeasuredDimension(pm.M(trfVar.r << 1) + qrfVar.a(trfVar.c) + trfVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
