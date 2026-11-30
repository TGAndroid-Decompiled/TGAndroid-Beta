package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class ck6 extends dk6 {
    public final byte g;

    public ck6(j51 j51Var, dk6 dk6Var, String str, byte b) {
        super(j51Var, dk6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, dk6 dk6Var) {
        dk6 dk6Var2 = (dk6) dk6Var.c;
        if (dk6Var2 != null) {
            h(stringBuffer, dk6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) dk6Var.d);
    }

    public final long i() {
        return ((u49) ((j51) this.b)).e();
    }

    public final boolean j() {
        long j;
        ck6 ck6Var = (ck6) this.f;
        if (ck6Var != null) {
            j = ck6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final ck6 k(String str) {
        while (i() > 0) {
            ck6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        bv3.e("atom type mismatch, not found: ".concat(str));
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
                long j = ((j51) ((dk6) this.c).b).b;
                j51 j51Var = (j51) this.b;
                stringBuffer.append(j - j51Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(j51Var.b);
                stringBuffer.append(",len=");
                u49 u49Var = (u49) j51Var;
                stringBuffer.append(u49Var.e() + u49Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return uv6.p(new StringBuilder("mp4[pos="), ((j51) this.b).b, "]");
        }
    }
}
