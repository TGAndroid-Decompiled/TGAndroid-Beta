package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class bha extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final iia c;

    public bha(iia iiaVar, boolean z, byte b) {
        this.a = b;
        this.c = iiaVar;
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
        iia iiaVar = this.c;
        switch (b) {
            case 0:
                vga vgaVar = iiaVar.m0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                vgaVar.setVisibility(i);
                fha fhaVar = iiaVar.l0;
                if (!z) {
                    i2 = 0;
                }
                fhaVar.setVisibility(i2);
                iiaVar.J1 = null;
                if (!z && (arrayList2 = iiaVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = iiaVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    iiaVar.u0.E(false);
                }
                if (!z && (arrayList = iiaVar.G1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = iiaVar.n0;
                if (z && iiaVar.m0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                iiaVar.M1 = null;
                return;
        }
    }
}
