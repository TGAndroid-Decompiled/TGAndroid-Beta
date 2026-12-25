package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class hw6 extends iw6 {
    public final byte g;

    public hw6(j81 j81Var, iw6 iw6Var, String str, byte b) {
        super(j81Var, iw6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, iw6 iw6Var) {
        iw6 iw6Var2 = (iw6) iw6Var.c;
        if (iw6Var2 != null) {
            h(stringBuffer, iw6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) iw6Var.d);
    }

    public final long i() {
        return ((hj9) ((j81) this.b)).f();
    }

    public final boolean j() {
        long j;
        hw6 hw6Var = (hw6) this.f;
        if (hw6Var != null) {
            j = hw6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final hw6 k(String str) {
        while (i() > 0) {
            hw6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        fv3.e("atom type mismatch, not found: ".concat(str));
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
                long j = ((j81) ((iw6) this.c).b).b;
                j81 j81Var = (j81) this.b;
                stringBuffer.append(j - j81Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(j81Var.b);
                stringBuffer.append(",len=");
                hj9 hj9Var = (hj9) j81Var;
                stringBuffer.append(hj9Var.f() + hj9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return jz6.q(new StringBuilder("mp4[pos="), ((j81) this.b).b, "]");
        }
    }
}
