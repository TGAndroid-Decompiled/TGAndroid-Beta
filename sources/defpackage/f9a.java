package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class f9a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final naa c;

    public f9a(naa naaVar, boolean z, byte b) {
        this.a = b;
        this.c = naaVar;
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
        naa naaVar = this.c;
        switch (b) {
            case 0:
                z8a z8aVar = naaVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                z8aVar.setVisibility(i);
                j9a j9aVar = naaVar.i0;
                if (!z) {
                    i2 = 0;
                }
                j9aVar.setVisibility(i2);
                naaVar.G1 = null;
                if (!z && (arrayList2 = naaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = naaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    naaVar.r0.E(false);
                }
                if (!z && (arrayList = naaVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = naaVar.k0;
                if (z && naaVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                naaVar.J1 = null;
                return;
        }
    }
}
