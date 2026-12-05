package defpackage;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class oq4 extends FrameLayout {
    public final vn a;
    public final vn b;

    public oq4(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        vn vnVar = new vn(context, true, true, false);
        this.a = vnVar;
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        int i4 = lvb.L6;
        jwb.U(vnVar, i4, null);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        vnVar.setGravity(i);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(vnVar, j0f.d(-1, 20.0f, i2 | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        vn vnVar2 = new vn(context, true, true, true);
        this.b = vnVar2;
        vnVar2.b(0.45f, 250L, j63.h);
        vnVar2.setTextSize(pl.M(15.0f));
        jwb.U(vnVar2, i4, null);
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        vnVar2.setGravity(i3);
        addView(vnVar2, j0f.d(-2, 20.0f, (ag6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = zoc.a;
        new noc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        vn vnVar = this.b;
        vnVar.c(str, !ag6.a0, true);
        vnVar.setOnClickListener(new bn3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        vn vnVar = this.a;
        if (z) {
            vnVar.a();
            if (!ag6.a0) {
                z2 = true;
                vnVar.c(str, z2, true);
            }
        }
        z2 = false;
        vnVar.c(str, z2, true);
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
