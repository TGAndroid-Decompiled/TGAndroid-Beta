package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class rp6 extends sp6 {
    public final byte g;

    public rp6(u61 u61Var, sp6 sp6Var, String str, byte b) {
        super(u61Var, sp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, sp6 sp6Var) {
        sp6 sp6Var2 = (sp6) sp6Var.c;
        if (sp6Var2 != null) {
            h(stringBuffer, sp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) sp6Var.d);
    }

    public final long i() {
        return ((pb9) ((u61) this.b)).e();
    }

    public final boolean j() {
        long j;
        rp6 rp6Var = (rp6) this.f;
        if (rp6Var != null) {
            j = rp6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final rp6 k(String str) {
        while (i() > 0) {
            rp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        wu3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((u61) ((sp6) this.c).b).b;
                u61 u61Var = (u61) this.b;
                stringBuffer.append(j - u61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u61Var.b);
                stringBuffer.append(",len=");
                pb9 pb9Var = (pb9) u61Var;
                stringBuffer.append(pb9Var.e() + pb9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return e37.p(new StringBuilder("mp4[pos="), ((u61) this.b).b, "]");
        }
    }
}
