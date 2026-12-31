package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class j4a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final q5a c;

    public j4a(q5a q5aVar, boolean z, byte b) {
        this.a = b;
        this.c = q5aVar;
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
        q5a q5aVar = this.c;
        switch (b) {
            case 0:
                d4a d4aVar = q5aVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                d4aVar.setVisibility(i);
                n4a n4aVar = q5aVar.l0;
                if (!z) {
                    i2 = 0;
                }
                n4aVar.setVisibility(i2);
                q5aVar.J1 = null;
                if (!z && (arrayList2 = q5aVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = q5aVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    q5aVar.u0.E(false);
                }
                if (!z && (arrayList = q5aVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = q5aVar.n0;
                if (z && q5aVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                q5aVar.M1 = null;
                return;
        }
    }
}
