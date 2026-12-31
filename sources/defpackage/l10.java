package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class l10 {
    public static final wd9 e;
    public static final l10 f;
    public static final wd9 g;
    public static final zr5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final vr5 c;
    public final vr5 d;

    static {
        wd9 u = vr5.u(12);
        e = u;
        f = new l10(vr5.u(k10.d), u, wd9.e);
        Object[] objArr = {2, 5, 6};
        q5i.a(3, objArr);
        g = vr5.o(3, objArr);
        yq yqVar = new yq(4, (byte) 6);
        yqVar.y(5, 6);
        yqVar.y(17, 6);
        yqVar.y(7, 6);
        yqVar.y(30, 10);
        yqVar.y(18, 6);
        yqVar.y(6, 8);
        yqVar.y(8, 8);
        yqVar.y(14, 8);
        h = yqVar.e(true);
    }

    public l10(wd9 wd9Var, vr5 vr5Var, List list) {
        for (int i = 0; i < wd9Var.d; i++) {
            k10 k10Var = (k10) wd9Var.get(i);
            this.a.put(k10Var.a, k10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((k10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = vr5.q(vr5Var);
        this.d = vr5.q(list);
    }

    public static wd9 a(int[] iArr, int i) {
        tr5 p = vr5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new k10(i2, i));
        }
        return p.g();
    }

    public static defpackage.l10 b(android.content.Context r8, android.content.Intent r9, defpackage.i10 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l10.b(android.content.Context, android.content.Intent, i10, android.media.AudioDeviceInfo, java.util.List):l10");
    }

    public final android.util.Pair c(defpackage.i10 r14, defpackage.qq4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l10.c(i10, qq4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l10) {
                l10 l10Var = (l10) obj;
                if (pjf.n(this.a, l10Var.a) && this.b == l10Var.b && Objects.equals(this.c, l10Var.c) && Objects.equals(this.d, l10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int o = pjf.o(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((o + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
