package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class r5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final y6a c;

    public r5a(y6a y6aVar, boolean z, byte b) {
        this.a = b;
        this.c = y6aVar;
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
        y6a y6aVar = this.c;
        switch (b) {
            case 0:
                l5a l5aVar = y6aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                l5aVar.setVisibility(i);
                v5a v5aVar = y6aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                v5aVar.setVisibility(i2);
                y6aVar.G1 = null;
                if (!z && (arrayList2 = y6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = y6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    y6aVar.r0.E(false);
                }
                if (!z && (arrayList = y6aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = y6aVar.k0;
                if (z && y6aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                y6aVar.J1 = null;
                return;
        }
    }
}
