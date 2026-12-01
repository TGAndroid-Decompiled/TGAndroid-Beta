package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class d00 {
    public static final ce9 e;
    public static final d00 f;
    public static final ce9 g;
    public static final tr5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final pr5 c;
    public final pr5 d;

    static {
        ce9 u = pr5.u(12);
        e = u;
        f = new d00(pr5.u(c00.d), u, ce9.e);
        Object[] objArr = {2, 5, 6};
        n0f.a(3, objArr);
        g = pr5.o(3, objArr);
        jp jpVar = new jp(4);
        jpVar.x(5, 6);
        jpVar.x(17, 6);
        jpVar.x(7, 6);
        jpVar.x(30, 10);
        jpVar.x(18, 6);
        jpVar.x(6, 8);
        jpVar.x(8, 8);
        jpVar.x(14, 8);
        h = jpVar.e(true);
    }

    public d00(ce9 ce9Var, pr5 pr5Var, List list) {
        for (int i = 0; i < ce9Var.d; i++) {
            c00 c00Var = (c00) ce9Var.get(i);
            this.a.put(c00Var.a, c00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((c00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = pr5.q(pr5Var);
        this.d = pr5.q(list);
    }

    public static ce9 a(int[] iArr, int i) {
        mr5 p = pr5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new c00(i2, i));
        }
        return p.f();
    }

    public static defpackage.d00 b(android.content.Context r8, android.content.Intent r9, defpackage.a00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d00.b(android.content.Context, android.content.Intent, a00, android.media.AudioDeviceInfo, java.util.List):d00");
    }

    public final android.util.Pair c(defpackage.a00 r14, defpackage.kq4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d00.c(a00, kq4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d00) {
                d00 d00Var = (d00) obj;
                if (jhc.m(this.a, d00Var.a) && this.b == d00Var.b && Objects.equals(this.c, d00Var.c) && Objects.equals(this.d, d00Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = jhc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
