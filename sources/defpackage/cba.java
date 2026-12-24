package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class cba extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jca c;

    public cba(jca jcaVar, boolean z, byte b) {
        this.a = b;
        this.c = jcaVar;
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
        jca jcaVar = this.c;
        switch (b) {
            case 0:
                waa waaVar = jcaVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                waaVar.setVisibility(i);
                gba gbaVar = jcaVar.i0;
                if (!z) {
                    i2 = 0;
                }
                gbaVar.setVisibility(i2);
                jcaVar.G1 = null;
                if (!z && (arrayList2 = jcaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = jcaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    jcaVar.r0.E(false);
                }
                if (!z && (arrayList = jcaVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = jcaVar.k0;
                if (z && jcaVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                jcaVar.J1 = null;
                return;
        }
    }
}
