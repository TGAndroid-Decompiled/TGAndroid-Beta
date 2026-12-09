package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class b10 {
    public static final mh9 e;
    public static final b10 f;
    public static final mh9 g;
    public static final gu5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final cu5 c;
    public final cu5 d;

    static {
        mh9 u = cu5.u(12);
        e = u;
        f = new b10(cu5.u(a10.d), u, mh9.e);
        Object[] objArr = {2, 5, 6};
        e4f.a(3, objArr);
        g = cu5.o(3, objArr);
        jq jqVar = new jq(4);
        jqVar.x(5, 6);
        jqVar.x(17, 6);
        jqVar.x(7, 6);
        jqVar.x(30, 10);
        jqVar.x(18, 6);
        jqVar.x(6, 8);
        jqVar.x(8, 8);
        jqVar.x(14, 8);
        h = jqVar.e(true);
    }

    public b10(mh9 mh9Var, cu5 cu5Var, List list) {
        for (int i = 0; i < mh9Var.d; i++) {
            a10 a10Var = (a10) mh9Var.get(i);
            this.a.put(a10Var.a, a10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((a10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = cu5.q(cu5Var);
        this.d = cu5.q(list);
    }

    public static mh9 a(int[] iArr, int i) {
        zt5 p = cu5.p();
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

    public final android.util.Pair c(defpackage.y00 r14, defpackage.ur4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b10.c(y00, ur4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b10) {
                b10 b10Var = (b10) obj;
                if (wkc.m(this.a, b10Var.a) && this.b == b10Var.b && Objects.equals(this.c, b10Var.c) && Objects.equals(this.d, b10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = wkc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
