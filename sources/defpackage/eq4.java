package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class eq4 extends FrameLayout {
    public final un a;
    public final un b;

    public eq4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        un unVar = new un(context, true, true, false);
        this.a = unVar;
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        int i4 = wtb.L6;
        uub.U(unVar, i4, null);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        unVar.setGravity(i);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(unVar, sye.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        un unVar2 = new un(context, true, true, true);
        this.b = unVar2;
        unVar2.b(0.45f, 250L, j63.h);
        unVar2.setTextSize(ol.M(15.0f));
        uub.U(unVar2, i4, null);
        if (of6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        unVar2.setGravity(i3);
        addView(unVar2, sye.d(-2, 20.0f, (of6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = jnc.a;
        new xmc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        un unVar = this.b;
        unVar.c(str, !of6.a0, true);
        unVar.setOnClickListener(new bn3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        un unVar = this.a;
        if (z) {
            unVar.a();
            if (!of6.a0) {
                z2 = true;
                unVar.c(str, z2, true);
            }
        }
        z2 = false;
        unVar.c(str, z2, true);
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
