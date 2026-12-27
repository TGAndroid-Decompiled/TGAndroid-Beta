package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class ew4 extends FrameLayout {
    public final ip a;
    public final ip b;

    public ew4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        ip ipVar = new ip(context, true, true, false);
        this.a = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        int i4 = ord.F6;
        qsd.U(ipVar, i4, null);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ipVar.setGravity(i);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(ipVar, tzg.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        ip ipVar2 = new ip(context, true, true, true);
        this.b = ipVar2;
        ipVar2.b(0.45f, 250L, d93.h);
        ipVar2.setTextSize(an.M(15.0f));
        qsd.U(ipVar2, i4, null);
        if (qo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ipVar2.setGravity(i3);
        addView(ipVar2, tzg.d(-2, 20.0f, (qo6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = sne.a;
        new gne(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        ip ipVar = this.b;
        ipVar.c(str, !qo6.a0, true);
        ipVar.setOnClickListener(new jr3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        ip ipVar = this.a;
        if (z) {
            ipVar.a();
            if (!qo6.a0) {
                z2 = true;
                ipVar.c(str, z2, true);
            }
        }
        z2 = false;
        ipVar.c(str, z2, true);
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
