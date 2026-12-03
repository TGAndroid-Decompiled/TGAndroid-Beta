package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class q5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x6a c;

    public q5a(x6a x6aVar, boolean z, byte b) {
        this.a = b;
        this.c = x6aVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        int i2 = 8;
        boolean z = this.b;
        x6a x6aVar = this.c;
        switch (b) {
            case 0:
                k5a k5aVar = x6aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                k5aVar.setVisibility(i);
                u5a u5aVar = x6aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                u5aVar.setVisibility(i2);
                x6aVar.G1 = null;
                if (!z && (arrayList2 = x6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = x6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    x6aVar.r0.E(false);
                }
                if (!z && (arrayList = x6aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = x6aVar.k0;
                if (z && x6aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                x6aVar.J1 = null;
                return;
        }
    }
}
