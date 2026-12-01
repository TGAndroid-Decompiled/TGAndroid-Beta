package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class em6 extends fm6 {
    public final byte g;

    public em6(u51 u51Var, fm6 fm6Var, String str, byte b) {
        super(u51Var, fm6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, fm6 fm6Var) {
        fm6 fm6Var2 = (fm6) fm6Var.c;
        if (fm6Var2 != null) {
            h(stringBuffer, fm6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) fm6Var.d);
    }

    public final long i() {
        return ((c79) ((u51) this.b)).e();
    }

    public final boolean j() {
        long j;
        em6 em6Var = (em6) this.f;
        if (em6Var != null) {
            j = em6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final em6 k(String str) {
        while (i() > 0) {
            em6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        et3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((u51) ((fm6) this.c).b).b;
                u51 u51Var = (u51) this.b;
                stringBuffer.append(j - u51Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u51Var.b);
                stringBuffer.append(",len=");
                c79 c79Var = (c79) u51Var;
                stringBuffer.append(c79Var.e() + c79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return sw6.q(new StringBuilder("mp4[pos="), ((u51) this.b).b, "]");
        }
    }
}
