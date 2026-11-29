package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class r00 {
    public static final bc9 e;
    public static final r00 f;
    public static final bc9 g;
    public static final oq5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final kq5 c;
    public final kq5 d;

    static {
        bc9 u = kq5.u(12);
        e = u;
        f = new r00(kq5.u(q00.d), u, bc9.e);
        Object[] objArr = {2, 5, 6};
        bye.a(3, objArr);
        g = kq5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.x(5, 6);
        kqVar.x(17, 6);
        kqVar.x(7, 6);
        kqVar.x(30, 10);
        kqVar.x(18, 6);
        kqVar.x(6, 8);
        kqVar.x(8, 8);
        kqVar.x(14, 8);
        h = kqVar.e(true);
    }

    public r00(bc9 bc9Var, kq5 kq5Var, List list) {
        for (int i = 0; i < bc9Var.d; i++) {
            q00 q00Var = (q00) bc9Var.get(i);
            this.a.put(q00Var.a, q00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((q00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = kq5.q(kq5Var);
        this.d = kq5.q(list);
    }

    public static bc9 a(int[] iArr, int i) {
        hq5 p = kq5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new q00(i2, i));
        }
        return p.f();
    }

    public static defpackage.r00 b(android.content.Context r8, android.content.Intent r9, defpackage.o00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r00.b(android.content.Context, android.content.Intent, o00, android.media.AudioDeviceInfo, java.util.List):r00");
    }

    public final android.util.Pair c(defpackage.o00 r14, defpackage.np4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r00.c(o00, np4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r00) {
                r00 r00Var = (r00) obj;
                if (ifc.m(this.a, r00Var.a) && this.b == r00Var.b && Objects.equals(this.c, r00Var.c) && Objects.equals(this.d, r00Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = ifc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
