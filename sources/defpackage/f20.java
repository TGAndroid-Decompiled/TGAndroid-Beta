package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class f20 {
    public static final tq9 e;
    public static final f20 f;
    public static final tq9 g;
    public static final x06 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final t06 c;
    public final t06 d;

    static {
        tq9 u = t06.u(12);
        e = u;
        f = new f20(t06.u(e20.d), u, tq9.e);
        Object[] objArr = {2, 5, 6};
        u2h.a(3, objArr);
        g = t06.o(3, objArr);
        jr jrVar = new jr(4);
        jrVar.x(5, 6);
        jrVar.x(17, 6);
        jrVar.x(7, 6);
        jrVar.x(30, 10);
        jrVar.x(18, 6);
        jrVar.x(6, 8);
        jrVar.x(8, 8);
        jrVar.x(14, 8);
        h = jrVar.e(true);
    }

    public f20(tq9 tq9Var, t06 t06Var, List list) {
        for (int i = 0; i < tq9Var.d; i++) {
            e20 e20Var = (e20) tq9Var.get(i);
            this.a.put(e20Var.a, e20Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((e20) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = t06.q(t06Var);
        this.d = t06.q(list);
    }

    public static tq9 a(int[] iArr, int i) {
        r06 p = t06.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new e20(i2, i));
        }
        return p.g();
    }

    public static defpackage.f20 b(android.content.Context r8, android.content.Intent r9, defpackage.c20 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f20.b(android.content.Context, android.content.Intent, c20, android.media.AudioDeviceInfo, java.util.List):f20");
    }

    public final android.util.Pair c(defpackage.c20 r14, defpackage.cx4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f20.c(c20, cx4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f20) {
                f20 f20Var = (f20) obj;
                if (ghe.n(this.a, f20Var.a) && this.b == f20Var.b && Objects.equals(this.c, f20Var.c) && Objects.equals(this.d, f20Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int o = ghe.o(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((o + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
