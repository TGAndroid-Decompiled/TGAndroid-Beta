package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PrivacyControlActivity;
public final class jr3 implements yq3, gj5 {
    public final int a;
    public final boolean b;
    public final Object c;

    public jr3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        char c;
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.J;
        int i = privacyControlActivity.Y;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        boolean z4 = true;
        if (i2 == i) {
            privacyControlActivity.M = arrayList;
            byte b = privacyControlActivity.N;
            if (!z3 || !z2) {
                z4 = false;
            }
            zArr[b] = z4;
            while (i3 < privacyControlActivity.M.size()) {
                privacyControlActivity.L.remove(privacyControlActivity.M.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.I;
            byte b2 = privacyControlActivity.N;
            if (b2 == 2) {
                c = 0;
            } else {
                c = 1;
            }
            zArr2[c] = z;
            if (!z3 || !z2) {
                z4 = false;
            }
            zArr[b2] = z4;
            privacyControlActivity.L = arrayList;
            while (i3 < privacyControlActivity.L.size()) {
                privacyControlActivity.M.remove(privacyControlActivity.L.get(i3));
                i3++;
            }
        }
        privacyControlActivity.W0();
        privacyControlActivity.a.f();
    }

    @Override
    public final void d(int r10, long r11, float[] r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr3.d(int, long, float[]):void");
    }
}
