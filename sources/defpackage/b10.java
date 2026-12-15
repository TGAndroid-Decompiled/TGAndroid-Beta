package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class b10 {
    public static final ji9 e;
    public static final b10 f;
    public static final ji9 g;
    public static final dv5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final zu5 c;
    public final zu5 d;

    static {
        ji9 u = zu5.u(12);
        e = u;
        f = new b10(zu5.u(a10.d), u, ji9.e);
        Object[] objArr = {2, 5, 6};
        d6f.a(3, objArr);
        g = zu5.o(3, objArr);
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

    public b10(ji9 ji9Var, zu5 zu5Var, List list) {
        for (int i = 0; i < ji9Var.d; i++) {
            a10 a10Var = (a10) ji9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = zu5.q(zu5Var);
        this.d = zu5.q(list);
    }

    public static ji9 a(int[] iArr, int i) {
        wu5 p = zu5.p();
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

    public final android.util.Pair c(defpackage.y00 r14, defpackage.is4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b10.c(y00, is4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b10) {
                b10 b10Var = (b10) obj;
                if (pmc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = pmc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
