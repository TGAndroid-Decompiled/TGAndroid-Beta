package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class unc extends View {
    public tnc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public spb e;
    public boolean f;
    public pha h;
    public final lm n;
    public final wnc r;

    public unc(wnc wncVar, Context context) {
        super(context);
        this.r = wncVar;
        this.c = new RectF();
        this.n = new lm(360L, this, q53.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.unc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        tnc tncVar = this.a;
        if (tncVar != null && (i = this.r.H) != -1 && tncVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tnc tncVar = this.a;
        wnc wncVar = this.r;
        setMeasuredDimension(gl.M(wncVar.r << 1) + tncVar.a(wncVar.c) + wncVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
