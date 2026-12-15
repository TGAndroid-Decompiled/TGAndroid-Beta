package defpackage;

import java.util.ArrayList;
import org.telegram.ui.PrivacyControlActivity;
public final class uq3 implements jq3, xi5 {
    public final int a;
    public final boolean b;
    public final Object c;

    public uq3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override
    public final void a(float[] r10, long r11, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq3.a(float[], long, int):void");
    }

    @Override
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        char c;
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.G;
        int i = privacyControlActivity.V;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        boolean z4 = true;
        if (i2 == i) {
            privacyControlActivity.J = arrayList;
            byte b = privacyControlActivity.K;
            if (!z3 || !z2) {
                z4 = false;
            }
            zArr[b] = z4;
            while (i3 < privacyControlActivity.J.size()) {
                privacyControlActivity.I.remove(privacyControlActivity.J.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.F;
            byte b2 = privacyControlActivity.K;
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
            privacyControlActivity.I = arrayList;
            while (i3 < privacyControlActivity.I.size()) {
                privacyControlActivity.J.remove(privacyControlActivity.I.get(i3));
                i3++;
            }
        }
        privacyControlActivity.P0();
        privacyControlActivity.a.f();
    }
}
