package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class dm6 extends em6 {
    public final byte g;

    public dm6(u51 u51Var, em6 em6Var, String str, byte b) {
        super(u51Var, em6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, em6 em6Var) {
        em6 em6Var2 = (em6) em6Var.c;
        if (em6Var2 != null) {
            h(stringBuffer, em6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) em6Var.d);
    }

    public final long i() {
        return ((e79) ((u51) this.b)).e();
    }

    public final boolean j() {
        long j;
        dm6 dm6Var = (dm6) this.f;
        if (dm6Var != null) {
            j = dm6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final dm6 k(String str) {
        while (i() > 0) {
            dm6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        dt3.e("atom type mismatch, not found: ".concat(str));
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
                long j = ((u51) ((em6) this.c).b).b;
                u51 u51Var = (u51) this.b;
                stringBuffer.append(j - u51Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u51Var.b);
                stringBuffer.append(",len=");
                e79 e79Var = (e79) u51Var;
                stringBuffer.append(e79Var.e() + e79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return rw6.q(new StringBuilder("mp4[pos="), ((u51) this.b).b, "]");
        }
    }
}
