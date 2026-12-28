package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class p8a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final v9a c;

    public p8a(v9a v9aVar, boolean z, byte b) {
        this.a = b;
        this.c = v9aVar;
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
        v9a v9aVar = this.c;
        switch (b) {
            case 0:
                j8a j8aVar = v9aVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                j8aVar.setVisibility(i);
                t8a t8aVar = v9aVar.l0;
                if (!z) {
                    i2 = 0;
                }
                t8aVar.setVisibility(i2);
                v9aVar.J1 = null;
                if (!z && (arrayList2 = v9aVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = v9aVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    v9aVar.u0.E(false);
                }
                if (!z && (arrayList = v9aVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = v9aVar.n0;
                if (z && v9aVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                v9aVar.M1 = null;
                return;
        }
    }
}
