package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class toc extends View {
    public soc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public nqb e;
    public boolean f;
    public gia h;
    public final um n;
    public final voc r;

    public toc(voc vocVar, Context context) {
        super(context);
        this.r = vocVar;
        this.c = new RectF();
        this.n = new um(360L, this, k63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.toc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        soc socVar = this.a;
        if (socVar != null && (i = this.r.H) != -1 && socVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        soc socVar = this.a;
        voc vocVar = this.r;
        setMeasuredDimension(pl.M(vocVar.r << 1) + socVar.a(vocVar.c) + vocVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
