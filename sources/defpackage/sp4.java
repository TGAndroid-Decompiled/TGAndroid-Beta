package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class sp4 extends FrameLayout {
    public final xo a;
    public final xo b;

    public sp4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        xo xoVar = new xo(context, true, true, false);
        this.a = xoVar;
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        int i4 = ave.F6;
        bwe.U(xoVar, i4, null);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xoVar.setGravity(i);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(xoVar, g2i.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        xo xoVar2 = new xo(context, true, true, true);
        this.b = xoVar2;
        xoVar2.b(0.45f, 250L, t43.h);
        xoVar2.setTextSize(pm.M(15.0f));
        bwe.U(xoVar2, i4, null);
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        xoVar2.setGravity(i3);
        addView(xoVar2, g2i.d(-2, 20.0f, (rf6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = fqf.a;
        new tpf(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        xo xoVar = this.b;
        xoVar.c(str, !rf6.a0, true);
        xoVar.setOnClickListener(new sm3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        xo xoVar = this.a;
        if (z) {
            xoVar.a();
            if (!rf6.a0) {
                z2 = true;
                xoVar.c(str, z2, true);
            }
        }
        z2 = false;
        xoVar.c(str, z2, true);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
