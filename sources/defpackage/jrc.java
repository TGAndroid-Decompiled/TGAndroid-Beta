package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class jrc extends View {
    public irc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public dtb e;
    public boolean f;
    public tka h;
    public final gn n;
    public final lrc r;

    public jrc(lrc lrcVar, Context context) {
        super(context);
        this.r = lrcVar;
        this.c = new RectF();
        this.n = new gn(360L, this, t63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jrc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        irc ircVar = this.a;
        if (ircVar != null && (i = this.r.H) != -1 && ircVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        irc ircVar = this.a;
        lrc lrcVar = this.r;
        setMeasuredDimension(bm.M(lrcVar.r << 1) + ircVar.a(lrcVar.c) + lrcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
