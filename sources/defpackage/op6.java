package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class op6 extends pp6 {
    public final byte g;

    public op6(u61 u61Var, pp6 pp6Var, String str, byte b) {
        super(u61Var, pp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, pp6 pp6Var) {
        pp6 pp6Var2 = (pp6) pp6Var.c;
        if (pp6Var2 != null) {
            h(stringBuffer, pp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) pp6Var.d);
    }

    public final long i() {
        return ((lb9) ((u61) this.b)).e();
    }

    public final boolean j() {
        long j;
        op6 op6Var = (op6) this.f;
        if (op6Var != null) {
            j = op6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final op6 k(String str) {
        while (i() > 0) {
            op6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        tu3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((u61) ((pp6) this.c).b).b;
                u61 u61Var = (u61) this.b;
                stringBuffer.append(j - u61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u61Var.b);
                stringBuffer.append(",len=");
                lb9 lb9Var = (lb9) u61Var;
                stringBuffer.append(lb9Var.e() + lb9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return a37.p(new StringBuilder("mp4[pos="), ((u61) this.b).b, "]");
        }
    }
}
