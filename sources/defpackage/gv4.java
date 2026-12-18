package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class gv4 extends FrameLayout {
    public final ko a;
    public final ko b;

    public gv4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        ko koVar = new ko(context, true, true, false);
        this.a = koVar;
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTypeface(cm.o());
        int i4 = j6c.F6;
        m7c.U(koVar, i4, null);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        koVar.setGravity(i);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(koVar, zdf.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        ko koVar2 = new ko(context, true, true, true);
        this.b = koVar2;
        koVar2.b(0.45f, 250L, i83.h);
        koVar2.setTextSize(cm.M(15.0f));
        m7c.U(koVar2, i4, null);
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        koVar2.setGravity(i3);
        addView(koVar2, zdf.d(-2, 20.0f, (on6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = c2d.a;
        new q1d(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        ko koVar = this.b;
        koVar.c(str, !on6.a0, true);
        koVar.setOnClickListener(new lq3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        ko koVar = this.a;
        if (z) {
            koVar.a();
            if (!on6.a0) {
                z2 = true;
                koVar.c(str, z2, true);
            }
        }
        z2 = false;
        koVar.c(str, z2, true);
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
