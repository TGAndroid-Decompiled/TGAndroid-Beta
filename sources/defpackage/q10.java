package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class q10 {
    public static final oh9 e;
    public static final q10 f;
    public static final oh9 g;
    public static final hv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final dv5 c;
    public final dv5 d;

    static {
        oh9 u = dv5.u(12);
        e = u;
        f = new q10(dv5.u(p10.d), u, oh9.e);
        Object[] objArr = {2, 5, 6};
        oth.a(3, objArr);
        g = dv5.o(3, objArr);
        wq wqVar = new wq(4);
        wqVar.x(5, 6);
        wqVar.x(17, 6);
        wqVar.x(7, 6);
        wqVar.x(30, 10);
        wqVar.x(18, 6);
        wqVar.x(6, 8);
        wqVar.x(8, 8);
        wqVar.x(14, 8);
        h = wqVar.d(true);
    }

    public q10(oh9 oh9Var, dv5 dv5Var, List list) {
        for (int i = 0; i < oh9Var.d; i++) {
            p10 p10Var = (p10) oh9Var.get(i);
            this.a.put(p10Var.a, p10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((p10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = dv5.q(dv5Var);
        this.d = dv5.q(list);
    }

    public static oh9 a(int[] iArr, int i) {
        bv5 p = dv5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new p10(i2, i));
        }
        return p.g();
    }

    public static defpackage.q10 b(android.content.Context r8, android.content.Intent r9, defpackage.n10 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q10.b(android.content.Context, android.content.Intent, n10, android.media.AudioDeviceInfo, java.util.List):q10");
    }

    public final android.util.Pair c(defpackage.n10 r14, defpackage.dt4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q10.c(n10, dt4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q10) {
                q10 q10Var = (q10) obj;
                if (t7f.n(this.a, q10Var.a) && this.b == q10Var.b && Objects.equals(this.c, q10Var.c) && Objects.equals(this.d, q10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int o = t7f.o(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((o + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
