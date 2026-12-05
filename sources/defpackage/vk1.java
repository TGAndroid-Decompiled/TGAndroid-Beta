package defpackage;

import java.util.Arrays;
public final class vk1 extends zp5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final zp5[] f;

    public vk1(String str, boolean z, boolean z2, String[] strArr, zp5[] zp5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = zp5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vk1.class == obj.getClass()) {
                vk1 vk1Var = (vk1) obj;
                if (this.c == vk1Var.c && this.d == vk1Var.d && this.b.equals(vk1Var.b) && Arrays.equals(this.e, vk1Var.e) && Arrays.equals(this.f, vk1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
