package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class e8a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m9a c;

    public e8a(m9a m9aVar, boolean z, byte b) {
        this.a = b;
        this.c = m9aVar;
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
        m9a m9aVar = this.c;
        switch (b) {
            case 0:
                y7a y7aVar = m9aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                y7aVar.setVisibility(i);
                i8a i8aVar = m9aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                i8aVar.setVisibility(i2);
                m9aVar.G1 = null;
                if (!z && (arrayList2 = m9aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = m9aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    m9aVar.r0.E(false);
                }
                if (!z && (arrayList = m9aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = m9aVar.k0;
                if (z && m9aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                m9aVar.J1 = null;
                return;
        }
    }
}
