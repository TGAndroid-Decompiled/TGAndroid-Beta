package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class qp6 extends rp6 {
    public final byte g;

    public qp6(u61 u61Var, rp6 rp6Var, String str, byte b) {
        super(u61Var, rp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, rp6 rp6Var) {
        rp6 rp6Var2 = (rp6) rp6Var.c;
        if (rp6Var2 != null) {
            h(stringBuffer, rp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) rp6Var.d);
    }

    public final long i() {
        return ((ob9) ((u61) this.b)).e();
    }

    public final boolean j() {
        long j;
        qp6 qp6Var = (qp6) this.f;
        if (qp6Var != null) {
            j = qp6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final qp6 k(String str) {
        while (i() > 0) {
            qp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        vu3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((u61) ((rp6) this.c).b).b;
                u61 u61Var = (u61) this.b;
                stringBuffer.append(j - u61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u61Var.b);
                stringBuffer.append(",len=");
                ob9 ob9Var = (ob9) u61Var;
                stringBuffer.append(ob9Var.e() + ob9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return d37.p(new StringBuilder("mp4[pos="), ((u61) this.b).b, "]");
        }
    }
}
