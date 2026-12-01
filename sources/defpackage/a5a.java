package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class a5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final h6a c;

    public a5a(h6a h6aVar, boolean z, byte b) {
        this.a = b;
        this.c = h6aVar;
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
        h6a h6aVar = this.c;
        switch (b) {
            case 0:
                u4a u4aVar = h6aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                u4aVar.setVisibility(i);
                e5a e5aVar = h6aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                e5aVar.setVisibility(i2);
                h6aVar.G1 = null;
                if (!z && (arrayList2 = h6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = h6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    h6aVar.r0.E(false);
                }
                if (!z && (arrayList = h6aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = h6aVar.k0;
                if (z && h6aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                h6aVar.J1 = null;
                return;
        }
    }
}
