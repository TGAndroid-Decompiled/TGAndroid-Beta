package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class kw6 extends lw6 {
    public final byte g;

    public kw6(l81 l81Var, lw6 lw6Var, String str, byte b) {
        super(l81Var, lw6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, lw6 lw6Var) {
        lw6 lw6Var2 = (lw6) lw6Var.c;
        if (lw6Var2 != null) {
            h(stringBuffer, lw6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) lw6Var.d);
    }

    public final long i() {
        return ((hk9) ((l81) this.b)).f();
    }

    public final boolean j() {
        long j;
        kw6 kw6Var = (kw6) this.f;
        if (kw6Var != null) {
            j = kw6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final kw6 k(String str) {
        while (i() > 0) {
            kw6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        wo6.o("atom type mismatch, not found: ".concat(str));
        return null;
    }

    public final short l() {
        return ((DataInputStream) this.e).readShort();
    }

    public final String m() {
        byte[] bArr = new byte[(int) i()];
        ((DataInputStream) this.e).readFully(bArr);
        String str = new String(bArr, "UTF-8");
        int indexOf = str.indexOf(0);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public final void n(int i) {
        int i2 = 0;
        while (i2 < i) {
            int skipBytes = ((DataInputStream) this.e).skipBytes(i - i2);
            if (skipBytes > 0) {
                i2 += skipBytes;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((l81) ((lw6) this.c).b).b;
                l81 l81Var = (l81) this.b;
                stringBuffer.append(j - l81Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(l81Var.b);
                stringBuffer.append(",len=");
                hk9 hk9Var = (hk9) l81Var;
                stringBuffer.append(hk9Var.f() + hk9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return yz6.p(new StringBuilder("mp4[pos="), ((l81) this.b).b, "]");
        }
    }
}
