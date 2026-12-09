package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class uo6 extends vo6 {
    public final byte g;

    public uo6(r61 r61Var, vo6 vo6Var, String str, byte b) {
        super(r61Var, vo6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, vo6 vo6Var) {
        vo6 vo6Var2 = (vo6) vo6Var.c;
        if (vo6Var2 != null) {
            h(stringBuffer, vo6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) vo6Var.d);
    }

    public final long i() {
        return ((ta9) ((r61) this.b)).e();
    }

    public final boolean j() {
        long j;
        uo6 uo6Var = (uo6) this.f;
        if (uo6Var != null) {
            j = uo6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final uo6 k(String str) {
        while (i() > 0) {
            uo6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        hu3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((r61) ((vo6) this.c).b).b;
                r61 r61Var = (r61) this.b;
                stringBuffer.append(j - r61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(r61Var.b);
                stringBuffer.append(",len=");
                ta9 ta9Var = (ta9) r61Var;
                stringBuffer.append(ta9Var.e() + ta9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return j07.p(new StringBuilder("mp4[pos="), ((r61) this.b).b, "]");
        }
    }
}
