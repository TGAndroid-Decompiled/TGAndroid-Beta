package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class b5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final i6a c;

    public b5a(i6a i6aVar, boolean z, byte b) {
        this.a = b;
        this.c = i6aVar;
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
        i6a i6aVar = this.c;
        switch (b) {
            case 0:
                v4a v4aVar = i6aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                v4aVar.setVisibility(i);
                f5a f5aVar = i6aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                f5aVar.setVisibility(i2);
                i6aVar.G1 = null;
                if (!z && (arrayList2 = i6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = i6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    i6aVar.r0.E(false);
                }
                if (!z && (arrayList = i6aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = i6aVar.k0;
                if (z && i6aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                i6aVar.J1 = null;
                return;
        }
    }
}
