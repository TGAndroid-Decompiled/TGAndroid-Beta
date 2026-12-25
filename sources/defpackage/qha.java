package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class qha extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xia c;

    public qha(xia xiaVar, boolean z, byte b) {
        this.a = b;
        this.c = xiaVar;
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
        xia xiaVar = this.c;
        switch (b) {
            case 0:
                kha khaVar = xiaVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                khaVar.setVisibility(i);
                uha uhaVar = xiaVar.l0;
                if (!z) {
                    i2 = 0;
                }
                uhaVar.setVisibility(i2);
                xiaVar.J1 = null;
                if (!z && (arrayList2 = xiaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = xiaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    xiaVar.u0.E(false);
                }
                if (!z && (arrayList = xiaVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = xiaVar.n0;
                if (z && xiaVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                xiaVar.M1 = null;
                return;
        }
    }
}
