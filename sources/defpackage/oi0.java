package defpackage;

import java.util.Arrays;
public final class oi0 {
    public final String a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean h;

    public oi0(java.lang.String r5, char[] r6, byte[] r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi0.<init>(java.lang.String, char[], byte[], boolean):void");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oi0) {
            oi0 oi0Var = (oi0) obj;
            if (this.h == oi0Var.h && Arrays.equals(this.b, oi0Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Arrays.hashCode(this.b);
        if (this.h) {
            i = 1231;
        } else {
            i = 1237;
        }
        return hashCode + i;
    }

    public final String toString() {
        return this.a;
    }

    public oi0(java.lang.String r10, char[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi0.<init>(java.lang.String, char[]):void");
    }
}
