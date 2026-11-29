package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class po4 extends FrameLayout {
    public final jo a;
    public final jo b;

    public po4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        jo joVar = new jo(context, true, true, false);
        this.a = joVar;
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTypeface(hm.o());
        int i4 = brb.L6;
        asb.U(joVar, i4, null);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        joVar.setGravity(i);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(joVar, dve.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.b(0.45f, 250L, r53.h);
        joVar2.setTextSize(hm.L(15.0f));
        asb.U(joVar2, i4, null);
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        joVar2.setGravity(i3);
        addView(joVar2, dve.d(-2, 20.0f, (nd6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = lkc.a;
        new zjc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        jo joVar = this.b;
        joVar.c(str, !nd6.a0, true);
        joVar.setOnClickListener(new lm3(runnable, (byte) 2));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        jo joVar = this.a;
        if (z) {
            joVar.a();
            if (!nd6.a0) {
                z2 = true;
                joVar.c(str, z2, true);
            }
        }
        z2 = false;
        joVar.c(str, z2, true);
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
