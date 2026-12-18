package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class av6 extends bv6 {
    public final byte g;

    public av6(l71 l71Var, bv6 bv6Var, String str, byte b) {
        super(l71Var, bv6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, bv6 bv6Var) {
        bv6 bv6Var2 = (bv6) bv6Var.c;
        if (bv6Var2 != null) {
            h(stringBuffer, bv6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) bv6Var.d);
    }

    public final long i() {
        return ((ni9) ((l71) this.b)).e();
    }

    public final boolean j() {
        long j;
        av6 av6Var = (av6) this.f;
        if (av6Var != null) {
            j = av6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final av6 k(String str) {
        while (i() > 0) {
            av6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        nn6.o("atom type mismatch, not found: ".concat(str));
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
                long j = ((l71) ((bv6) this.c).b).b;
                l71 l71Var = (l71) this.b;
                stringBuffer.append(j - l71Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(l71Var.b);
                stringBuffer.append(",len=");
                ni9 ni9Var = (ni9) l71Var;
                stringBuffer.append(ni9Var.e() + ni9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ny6.p(new StringBuilder("mp4[pos="), ((l71) this.b).b, "]");
        }
    }
}
