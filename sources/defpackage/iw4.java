package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class iw4 extends FrameLayout {
    public final kp a;
    public final kp b;

    public iw4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        kp kpVar = new kp(context, true, true, false);
        this.a = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        int i4 = d7c.F6;
        f8c.U(kpVar, i4, null);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpVar.setGravity(i);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(kpVar, eff.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        kp kpVar2 = new kp(context, true, true, true);
        this.b = kpVar2;
        kpVar2.b(0.45f, 250L, k93.h);
        kpVar2.setTextSize(cn.M(15.0f));
        f8c.U(kpVar2, i4, null);
        if (uo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        kpVar2.setGravity(i3);
        addView(kpVar2, eff.d(-2, 20.0f, (uo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = b3d.a;
        new p2d(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        kp kpVar = this.b;
        kpVar.c(str, !uo6.a0, true);
        kpVar.setOnClickListener(new or3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        kp kpVar = this.a;
        if (z) {
            kpVar.a();
            if (!uo6.a0) {
                z2 = true;
                kpVar.c(str, z2, true);
            }
        }
        z2 = false;
        kpVar.c(str, z2, true);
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
