package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class kaa extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final qba c;

    public kaa(qba qbaVar, boolean z, byte b) {
        this.a = b;
        this.c = qbaVar;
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
        qba qbaVar = this.c;
        switch (b) {
            case 0:
                eaa eaaVar = qbaVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                eaaVar.setVisibility(i);
                oaa oaaVar = qbaVar.l0;
                if (!z) {
                    i2 = 0;
                }
                oaaVar.setVisibility(i2);
                qbaVar.J1 = null;
                if (!z && (arrayList2 = qbaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = qbaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    qbaVar.u0.E(false);
                }
                if (!z && (arrayList = qbaVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = qbaVar.n0;
                if (z && qbaVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                qbaVar.M1 = null;
                return;
        }
    }
}
