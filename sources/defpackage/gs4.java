package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class gs4 extends FrameLayout {
    public final vo a;
    public final vo b;

    public gs4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        vo voVar = new vo(context, true, true, false);
        this.a = voVar;
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        int i4 = yle.F6;
        ane.U(voVar, i4, null);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        voVar.setGravity(i);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(voVar, euh.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        vo voVar2 = new vo(context, true, true, true);
        this.b = voVar2;
        voVar2.b(0.45f, 250L, i63.h);
        voVar2.setTextSize(nm.M(15.0f));
        ane.U(voVar2, i4, null);
        if (fj6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        voVar2.setGravity(i3);
        addView(voVar2, euh.d(-2, 20.0f, (fj6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = cif.a;
        new qhf(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        vo voVar = this.b;
        voVar.c(str, !fj6.a0, true);
        voVar.setOnClickListener(new ko3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        vo voVar = this.a;
        if (z) {
            voVar.a();
            if (!fj6.a0) {
                z2 = true;
                voVar.c(str, z2, true);
            }
        }
        z2 = false;
        voVar.c(str, z2, true);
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
