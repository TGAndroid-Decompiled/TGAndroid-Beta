package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class rz {
    public static final rb9 e;
    public static final rz f;
    public static final rb9 g;
    public static final sp5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final op5 c;
    public final op5 d;

    static {
        rb9 u = op5.u(12);
        e = u;
        f = new rz(op5.u(qz.d), u, rb9.e);
        Object[] objArr = {2, 5, 6};
        pxe.a(3, objArr);
        g = op5.o(3, objArr);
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

    public rz(rb9 rb9Var, op5 op5Var, List list) {
        for (int i = 0; i < rb9Var.d; i++) {
            qz qzVar = (qz) rb9Var.get(i);
            this.a.put(qzVar.a, qzVar);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((qz) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = op5.q(op5Var);
        this.d = op5.q(list);
    }

    public static rb9 a(int[] iArr, int i) {
        lp5 p = op5.p();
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

    public final android.util.Pair c(defpackage.nz r14, defpackage.ip4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz.c(nz, ip4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rz) {
                rz rzVar = (rz) obj;
                if (xec.m(this.a, rzVar.a) && this.b == rzVar.b && Objects.equals(this.c, rzVar.c) && Objects.equals(this.d, rzVar.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = xec.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
