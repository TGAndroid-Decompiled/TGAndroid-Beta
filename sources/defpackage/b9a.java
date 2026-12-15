package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class b9a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jaa c;

    public b9a(jaa jaaVar, boolean z, byte b) {
        this.a = b;
        this.c = jaaVar;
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
        jaa jaaVar = this.c;
        switch (b) {
            case 0:
                v8a v8aVar = jaaVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                v8aVar.setVisibility(i);
                f9a f9aVar = jaaVar.i0;
                if (!z) {
                    i2 = 0;
                }
                f9aVar.setVisibility(i2);
                jaaVar.G1 = null;
                if (!z && (arrayList2 = jaaVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = jaaVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    jaaVar.r0.E(false);
                }
                if (!z && (arrayList = jaaVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = jaaVar.k0;
                if (z && jaaVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                jaaVar.J1 = null;
                return;
        }
    }
}
