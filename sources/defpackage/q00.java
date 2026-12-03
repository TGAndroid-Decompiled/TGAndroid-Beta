package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class q00 {
    public static final se9 e;
    public static final q00 f;
    public static final se9 g;
    public static final ms5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final is5 c;
    public final is5 d;

    static {
        se9 u = is5.u(12);
        e = u;
        f = new q00(is5.u(p00.d), u, se9.e);
        Object[] objArr = {2, 5, 6};
        l1f.a(3, objArr);
        g = is5.o(3, objArr);
        wp wpVar = new wp(4);
        wpVar.x(5, 6);
        wpVar.x(17, 6);
        wpVar.x(7, 6);
        wpVar.x(30, 10);
        wpVar.x(18, 6);
        wpVar.x(6, 8);
        wpVar.x(8, 8);
        wpVar.x(14, 8);
        h = wpVar.e(true);
    }

    public q00(se9 se9Var, is5 is5Var, List list) {
        for (int i = 0; i < se9Var.d; i++) {
            p00 p00Var = (p00) se9Var.get(i);
            this.a.put(p00Var.a, p00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((p00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = is5.q(is5Var);
        this.d = is5.q(list);
    }

    public static se9 a(int[] iArr, int i) {
        fs5 p = is5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new p00(i2, i));
        }
        return p.f();
    }

    public static defpackage.q00 b(android.content.Context r8, android.content.Intent r9, defpackage.n00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q00.b(android.content.Context, android.content.Intent, n00, android.media.AudioDeviceInfo, java.util.List):q00");
    }

    public final android.util.Pair c(defpackage.n00 r14, defpackage.cr4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q00.c(n00, cr4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q00) {
                q00 q00Var = (q00) obj;
                if (gic.m(this.a, q00Var.a) && this.b == q00Var.b && Objects.equals(this.c, q00Var.c) && Objects.equals(this.d, q00Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = gic.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
