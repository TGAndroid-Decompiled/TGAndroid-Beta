package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class h10 {
    public static final hp9 e;
    public static final h10 f;
    public static final hp9 g;
    public static final yz5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final uz5 c;
    public final uz5 d;

    static {
        hp9 u = uz5.u(12);
        e = u;
        f = new h10(uz5.u(g10.d), u, hp9.e);
        Object[] objArr = {2, 5, 6};
        ygf.a(3, objArr);
        g = uz5.o(3, objArr);
        lq lqVar = new lq(4);
        lqVar.x(5, 6);
        lqVar.x(17, 6);
        lqVar.x(7, 6);
        lqVar.x(30, 10);
        lqVar.x(18, 6);
        lqVar.x(6, 8);
        lqVar.x(8, 8);
        lqVar.x(14, 8);
        h = lqVar.d(true);
    }

    public h10(hp9 hp9Var, uz5 uz5Var, List list) {
        for (int i = 0; i < hp9Var.d; i++) {
            g10 g10Var = (g10) hp9Var.get(i);
            this.a.put(g10Var.a, g10Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((g10) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = uz5.q(uz5Var);
        this.d = uz5.q(list);
    }

    public static hp9 a(int[] iArr, int i) {
        sz5 p = uz5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new g10(i2, i));
        }
        return p.g();
    }

    public static defpackage.h10 b(android.content.Context r8, android.content.Intent r9, defpackage.e10 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h10.b(android.content.Context, android.content.Intent, e10, android.media.AudioDeviceInfo, java.util.List):h10");
    }

    public final android.util.Pair c(defpackage.e10 r14, defpackage.ew4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h10.c(e10, ew4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h10) {
                h10 h10Var = (h10) obj;
                if (ovc.n(this.a, h10Var.a) && this.b == h10Var.b && Objects.equals(this.c, h10Var.c) && Objects.equals(this.d, h10Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int o = ovc.o(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((o + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
