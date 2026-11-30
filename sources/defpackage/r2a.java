package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class r2a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final y3a c;

    public r2a(y3a y3aVar, boolean z, byte b) {
        this.a = b;
        this.c = y3aVar;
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
        y3a y3aVar = this.c;
        switch (b) {
            case 0:
                l2a l2aVar = y3aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                l2aVar.setVisibility(i);
                v2a v2aVar = y3aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                v2aVar.setVisibility(i2);
                y3aVar.G1 = null;
                if (!z && (arrayList2 = y3aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = y3aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    y3aVar.r0.E(false);
                }
                if (!z && (arrayList = y3aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = y3aVar.k0;
                if (z && y3aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                y3aVar.J1 = null;
                return;
        }
    }
}
