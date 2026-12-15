package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class e9a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final maa c;

    public e9a(maa maaVar, boolean z, byte b) {
        this.a = b;
        this.c = maaVar;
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
        maa maaVar = this.c;
        switch (b) {
            case 0:
                y8a y8aVar = maaVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                y8aVar.setVisibility(i);
                i9a i9aVar = maaVar.i0;
                if (!z) {
                    i2 = 0;
                }
                i9aVar.setVisibility(i2);
                maaVar.G1 = null;
                if (!z && (arrayList2 = maaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = maaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    maaVar.r0.E(false);
                }
                if (!z && (arrayList = maaVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = maaVar.k0;
                if (z && maaVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                maaVar.J1 = null;
                return;
        }
    }
}
