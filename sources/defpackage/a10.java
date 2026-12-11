package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class a10 {
    public static final dh9 e;
    public static final a10 f;
    public static final dh9 g;
    public static final fu5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final bu5 c;
    public final bu5 d;

    static {
        dh9 u = bu5.u(12);
        e = u;
        f = new a10(bu5.u(z00.d), u, dh9.e);
        Object[] objArr = {2, 5, 6};
        v3f.a(3, objArr);
        g = bu5.o(3, objArr);
        jq jqVar = new jq(4);
        jqVar.w(5, 6);
        jqVar.w(17, 6);
        jqVar.w(7, 6);
        jqVar.w(30, 10);
        jqVar.w(18, 6);
        jqVar.w(6, 8);
        jqVar.w(8, 8);
        jqVar.w(14, 8);
        h = jqVar.e(true);
    }

    public a10(dh9 dh9Var, bu5 bu5Var, List list) {
        for (int i = 0; i < dh9Var.d; i++) {
            z00 z00Var = (z00) dh9Var.get(i);
            this.a.put(z00Var.a, z00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((z00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = bu5.q(bu5Var);
        this.d = bu5.q(list);
    }

    public static dh9 a(int[] iArr, int i) {
        yt5 p = bu5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new z00(i2, i));
        }
        return p.f();
    }

    public static defpackage.a10 b(android.content.Context r8, android.content.Intent r9, defpackage.x00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a10.b(android.content.Context, android.content.Intent, x00, android.media.AudioDeviceInfo, java.util.List):a10");
    }

    public final android.util.Pair c(defpackage.x00 r14, defpackage.sr4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a10.c(x00, sr4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a10) {
                a10 a10Var = (a10) obj;
                if (nkc.m(this.a, a10Var.a) && this.b == a10Var.b && Objects.equals(this.c, a10Var.c) && Objects.equals(this.d, a10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = nkc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
