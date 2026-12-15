package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class h9a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final paa c;

    public h9a(paa paaVar, boolean z, byte b) {
        this.a = b;
        this.c = paaVar;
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
        paa paaVar = this.c;
        switch (b) {
            case 0:
                b9a b9aVar = paaVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                b9aVar.setVisibility(i);
                l9a l9aVar = paaVar.i0;
                if (!z) {
                    i2 = 0;
                }
                l9aVar.setVisibility(i2);
                paaVar.G1 = null;
                if (!z && (arrayList2 = paaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = paaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    paaVar.r0.E(false);
                }
                if (!z && (arrayList = paaVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = paaVar.k0;
                if (z && paaVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                paaVar.J1 = null;
                return;
        }
    }
}
