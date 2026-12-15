package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ctc extends View {
    public btc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public vub e;
    public boolean f;
    public bma h;
    public final gn n;
    public final etc r;

    public ctc(etc etcVar, Context context) {
        super(context);
        this.r = etcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, f73.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        btc btcVar = this.a;
        if (btcVar != null && (i = this.r.H) != -1 && btcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        btc btcVar = this.a;
        etc etcVar = this.r;
        setMeasuredDimension(bm.M(etcVar.r << 1) + btcVar.a(etcVar.c) + etcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
