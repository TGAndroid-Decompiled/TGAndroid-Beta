package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class jia extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final pja c;

    public jia(pja pjaVar, boolean z, byte b) {
        this.a = b;
        this.c = pjaVar;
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
        pja pjaVar = this.c;
        switch (b) {
            case 0:
                dia diaVar = pjaVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                diaVar.setVisibility(i);
                nia niaVar = pjaVar.l0;
                if (!z) {
                    i2 = 0;
                }
                niaVar.setVisibility(i2);
                pjaVar.J1 = null;
                if (!z && (arrayList2 = pjaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = pjaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    pjaVar.u0.E(false);
                }
                if (!z && (arrayList = pjaVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = pjaVar.n0;
                if (z && pjaVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                pjaVar.M1 = null;
                return;
        }
    }
}
