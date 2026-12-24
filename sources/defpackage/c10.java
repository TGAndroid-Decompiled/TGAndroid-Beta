package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class c10 {
    public static final gk9 e;
    public static final c10 f;
    public static final gk9 g;
    public static final pv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final lv5 c;
    public final lv5 d;

    static {
        gk9 u = lv5.u(12);
        e = u;
        f = new c10(lv5.u(b10.d), u, gk9.e);
        Object[] objArr = {2, 5, 6};
        j9f.a(3, objArr);
        g = lv5.o(3, objArr);
        kq kqVar = new kq(4);
        kqVar.x(5, 6);
        kqVar.x(17, 6);
        kqVar.x(7, 6);
        kqVar.x(30, 10);
        kqVar.x(18, 6);
        kqVar.x(6, 8);
        kqVar.x(8, 8);
        kqVar.x(14, 8);
        h = kqVar.d(true);
    }

    public c10(gk9 gk9Var, lv5 lv5Var, List list) {
        for (int i = 0; i < gk9Var.d; i++) {
            b10 b10Var = (b10) gk9Var.get(i);
            this.a.put(b10Var.a, b10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((b10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = lv5.q(lv5Var);
        this.d = lv5.q(list);
    }

    public static gk9 a(int[] iArr, int i) {
        iv5 p = lv5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new b10(i2, i));
        }
        return p.f();
    }

    public static defpackage.c10 b(android.content.Context r8, android.content.Intent r9, defpackage.z00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c10.b(android.content.Context, android.content.Intent, z00, android.media.AudioDeviceInfo, java.util.List):c10");
    }

    public final android.util.Pair c(defpackage.z00 r14, defpackage.is4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c10.c(z00, is4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c10) {
                c10 c10Var = (c10) obj;
                if (spc.m(this.a, c10Var.a) && this.b == c10Var.b && Objects.equals(this.c, c10Var.c) && Objects.equals(this.d, c10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = spc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
