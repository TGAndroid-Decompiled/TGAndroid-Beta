package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ria extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xja c;

    public ria(xja xjaVar, boolean z, byte b) {
        this.a = b;
        this.c = xjaVar;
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
        xja xjaVar = this.c;
        switch (b) {
            case 0:
                kia kiaVar = xjaVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                kiaVar.setVisibility(i);
                via viaVar = xjaVar.l0;
                if (!z) {
                    i2 = 0;
                }
                viaVar.setVisibility(i2);
                xjaVar.J1 = null;
                if (!z && (arrayList2 = xjaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = xjaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    xjaVar.u0.E(false);
                }
                if (!z && (arrayList = xjaVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = xjaVar.n0;
                if (z && xjaVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                xjaVar.M1 = null;
                return;
        }
    }
}
