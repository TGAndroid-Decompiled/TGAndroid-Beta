package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class rz {
    public static final yc9 e;
    public static final rz f;
    public static final yc9 g;
    public static final wq5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final sq5 c;
    public final sq5 d;

    static {
        yc9 u = sq5.u(12);
        e = u;
        f = new rz(sq5.u(qz.d), u, yc9.e);
        Object[] objArr = {2, 5, 6};
        jze.a(3, objArr);
        g = sq5.o(3, objArr);
        kp kpVar = new kp(4);
        kpVar.x(5, 6);
        kpVar.x(17, 6);
        kpVar.x(7, 6);
        kpVar.x(30, 10);
        kpVar.x(18, 6);
        kpVar.x(6, 8);
        kpVar.x(8, 8);
        kpVar.x(14, 8);
        h = kpVar.d(true);
    }

    public rz(yc9 yc9Var, sq5 sq5Var, List list) {
        for (int i = 0; i < yc9Var.d; i++) {
            qz qzVar = (qz) yc9Var.get(i);
            this.a.put(qzVar.a, qzVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((qz) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = sq5.q(sq5Var);
        this.d = sq5.q(list);
    }

    public static yc9 a(int[] iArr, int i) {
        pq5 p = sq5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new qz(i2, i));
        }
        return p.f();
    }

    public static defpackage.rz b(android.content.Context r8, android.content.Intent r9, defpackage.nz r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.b(android.content.Context, android.content.Intent, nz, android.media.AudioDeviceInfo, java.util.List):rz");
    }

    public final android.util.Pair c(defpackage.nz r14, defpackage.np4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.c(nz, np4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rz) {
                rz rzVar = (rz) obj;
                if (egc.m(this.a, rzVar.a) && this.b == rzVar.b && Objects.equals(this.c, rzVar.c) && Objects.equals(this.d, rzVar.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = egc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
