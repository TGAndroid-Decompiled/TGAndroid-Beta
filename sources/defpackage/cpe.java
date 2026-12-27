package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class cpe extends View {
    public bpe a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public eod e;
    public boolean f;
    public jva h;
    public final go n;
    public final epe r;

    public cpe(epe epeVar, Context context) {
        super(context);
        this.r = epeVar;
        this.c = new RectF();
        this.n = new go(360L, this, d93.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cpe.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        bpe bpeVar = this.a;
        if (bpeVar != null && (i = this.r.K) != -1 && bpeVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bpe bpeVar = this.a;
        epe epeVar = this.r;
        setMeasuredDimension(an.M(epeVar.r << 1) + bpeVar.a(epeVar.c) + epeVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
