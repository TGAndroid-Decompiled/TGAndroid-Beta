package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class jlc extends View {
    public ilc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public enb e;
    public boolean f;
    public ffa h;
    public final lm n;
    public final llc r;

    public jlc(llc llcVar, Context context) {
        super(context);
        this.r = llcVar;
        this.c = new RectF();
        this.n = new lm(360L, this, t43.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ilc ilcVar = this.a;
        if (ilcVar != null && (i = this.r.H) != -1 && ilcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ilc ilcVar = this.a;
        llc llcVar = this.r;
        setMeasuredDimension(gl.M(llcVar.r << 1) + ilcVar.a(llcVar.c) + llcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
