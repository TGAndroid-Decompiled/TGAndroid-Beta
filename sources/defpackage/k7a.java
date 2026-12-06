package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class k7a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r8a c;

    public k7a(r8a r8aVar, boolean z, byte b) {
        this.a = b;
        this.c = r8aVar;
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
        r8a r8aVar = this.c;
        switch (b) {
            case 0:
                e7a e7aVar = r8aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                e7aVar.setVisibility(i);
                o7a o7aVar = r8aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                o7aVar.setVisibility(i2);
                r8aVar.G1 = null;
                if (!z && (arrayList2 = r8aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = r8aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    r8aVar.r0.E(false);
                }
                if (!z && (arrayList = r8aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = r8aVar.k0;
                if (z && r8aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                r8aVar.J1 = null;
                return;
        }
    }
}
