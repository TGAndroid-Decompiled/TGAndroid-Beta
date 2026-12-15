package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class b10 {
    public static final ii9 e;
    public static final b10 f;
    public static final ii9 g;
    public static final cv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final yu5 c;
    public final yu5 d;

    static {
        ii9 u = yu5.u(12);
        e = u;
        f = new b10(yu5.u(a10.d), u, ii9.e);
        Object[] objArr = {2, 5, 6};
        b6f.a(3, objArr);
        g = yu5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.w(5, 6);
        kqVar.w(17, 6);
        kqVar.w(7, 6);
        kqVar.w(30, 10);
        kqVar.w(18, 6);
        kqVar.w(6, 8);
        kqVar.w(8, 8);
        kqVar.w(14, 8);
        h = kqVar.e(true);
    }

    public b10(ii9 ii9Var, yu5 yu5Var, List list) {
        for (int i = 0; i < ii9Var.d; i++) {
            a10 a10Var = (a10) ii9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = yu5.q(yu5Var);
        this.d = yu5.q(list);
    }

    public static ii9 a(int[] iArr, int i) {
        vu5 p = yu5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new a10(i2, i));
        }
        return p.f();
    }

    public static defpackage.b10 b(android.content.Context r8, android.content.Intent r9, defpackage.y00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b10.b(android.content.Context, android.content.Intent, y00, android.media.AudioDeviceInfo, java.util.List):b10");
    }

    public final android.util.Pair c(defpackage.y00 r14, defpackage.hs4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b10.c(y00, hs4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b10) {
                b10 b10Var = (b10) obj;
                if (nmc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = nmc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
