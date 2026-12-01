package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rnc extends View {
    public qnc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public ppb e;
    public boolean f;
    public mha h;
    public final lm n;
    public final tnc r;

    public rnc(tnc tncVar, Context context) {
        super(context);
        this.r = tncVar;
        this.c = new RectF();
        this.n = new lm(360L, this, q53.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rnc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qnc qncVar = this.a;
        if (qncVar != null && (i = this.r.H) != -1 && qncVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qnc qncVar = this.a;
        tnc tncVar = this.r;
        setMeasuredDimension(gl.M(tncVar.r << 1) + qncVar.a(tncVar.c) + tncVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
