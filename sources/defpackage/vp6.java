package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class vp6 extends wp6 {
    public final byte g;

    public vp6(b71 b71Var, wp6 wp6Var, String str, byte b) {
        super(b71Var, wp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, wp6 wp6Var) {
        wp6 wp6Var2 = (wp6) wp6Var.c;
        if (wp6Var2 != null) {
            h(stringBuffer, wp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) wp6Var.d);
    }

    public final long i() {
        return ((bb9) ((b71) this.b)).f();
    }

    public final boolean j() {
        long j;
        vp6 vp6Var = (vp6) this.f;
        if (vp6Var != null) {
            j = vp6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final vp6 k(String str) {
        while (i() > 0) {
            vp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        as3.d("atom type mismatch, not found: ".concat(str));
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
                long j = ((b71) ((wp6) this.c).b).b;
                b71 b71Var = (b71) this.b;
                stringBuffer.append(j - b71Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(b71Var.b);
                stringBuffer.append(",len=");
                bb9 bb9Var = (bb9) b71Var;
                stringBuffer.append(bb9Var.f() + bb9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ss6.r(new StringBuilder("mp4[pos="), ((b71) this.b).b, "]");
        }
    }
}
