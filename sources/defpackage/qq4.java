package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class qq4 extends FrameLayout {
    public final ao a;
    public final ao b;

    public qq4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        ao aoVar = new ao(context, true, true, false);
        this.a = aoVar;
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        int i4 = svb.L6;
        qwb.U(aoVar, i4, null);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        aoVar.setGravity(i);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(aoVar, n0f.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        ao aoVar2 = new ao(context, true, true, true);
        this.b = aoVar2;
        aoVar2.b(0.45f, 250L, n63.h);
        aoVar2.setTextSize(ul.M(15.0f));
        qwb.U(aoVar2, i4, null);
        if (fg6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        aoVar2.setGravity(i3);
        addView(aoVar2, n0f.d(-2, 20.0f, (fg6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = gpc.a;
        new uoc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        ao aoVar = this.b;
        aoVar.c(str, !fg6.a0, true);
        aoVar.setOnClickListener(new hn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        ao aoVar = this.a;
        if (z) {
            aoVar.a();
            if (!fg6.a0) {
                z2 = true;
                aoVar.c(str, z2, true);
            }
        }
        z2 = false;
        aoVar.c(str, z2, true);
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
