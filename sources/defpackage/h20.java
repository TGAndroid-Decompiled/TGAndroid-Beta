package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class h20 {
    public static final zq9 e;
    public static final h20 f;
    public static final zq9 g;
    public static final f16 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final b16 c;
    public final b16 d;

    static {
        zq9 u = b16.u(12);
        e = u;
        f = new h20(b16.u(g20.d), u, zq9.e);
        Object[] objArr = {2, 5, 6};
        ljf.a(3, objArr);
        g = b16.o(3, objArr);
        lr lrVar = new lr(4);
        lrVar.x(5, 6);
        lrVar.x(17, 6);
        lrVar.x(7, 6);
        lrVar.x(30, 10);
        lrVar.x(18, 6);
        lrVar.x(6, 8);
        lrVar.x(8, 8);
        lrVar.x(14, 8);
        h = lrVar.e(true);
    }

    public h20(zq9 zq9Var, b16 b16Var, List list) {
        for (int i = 0; i < zq9Var.d; i++) {
            g20 g20Var = (g20) zq9Var.get(i);
            this.a.put(g20Var.a, g20Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((g20) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = b16.q(b16Var);
        this.d = b16.q(list);
    }

    public static zq9 a(int[] iArr, int i) {
        z06 p = b16.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new g20(i2, i));
        }
        return p.g();
    }

    public static defpackage.h20 b(android.content.Context r8, android.content.Intent r9, defpackage.e20 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h20.b(android.content.Context, android.content.Intent, e20, android.media.AudioDeviceInfo, java.util.List):h20");
    }

    public final android.util.Pair c(defpackage.e20 r14, defpackage.ix4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h20.c(e20, ix4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h20) {
                h20 h20Var = (h20) obj;
                if (ayc.n(this.a, h20Var.a) && this.b == h20Var.b && Objects.equals(this.c, h20Var.c) && Objects.equals(this.d, h20Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int o = ayc.o(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((o + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
