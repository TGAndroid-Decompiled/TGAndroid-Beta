package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ssc extends View {
    public rsc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public mub e;
    public boolean f;
    public xla h;
    public final gn n;
    public final usc r;

    public ssc(usc uscVar, Context context) {
        super(context);
        this.r = uscVar;
        this.c = new RectF();
        this.n = new gn(360L, this, f73.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ssc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        rsc rscVar = this.a;
        if (rscVar != null && (i = this.r.H) != -1 && rscVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rsc rscVar = this.a;
        usc uscVar = this.r;
        setMeasuredDimension(bm.M(uscVar.r << 1) + rscVar.a(uscVar.c) + uscVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
