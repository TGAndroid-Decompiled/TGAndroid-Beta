package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public final class iq6 extends jq6 {
    public final byte g;

    public iq6(r61 r61Var, jq6 jq6Var, String str, byte b) {
        super(r61Var, jq6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, jq6 jq6Var) {
        jq6 jq6Var2 = (jq6) jq6Var.c;
        if (jq6Var2 != null) {
            h(stringBuffer, jq6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) jq6Var.d);
    }

    public final long i() {
        return ((nd9) ((r61) this.b)).f();
    }

    public final boolean j() {
        long j;
        iq6 iq6Var = (iq6) this.f;
        if (iq6Var != null) {
            j = iq6Var.i();
        } else {
            j = 0;
        }
        if (j < i()) {
            return true;
        }
        return false;
    }

    public final iq6 k(String str) {
        while (i() > 0) {
            iq6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        vi6.l("atom type mismatch, not found: ".concat(str));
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
                long j = ((r61) ((jq6) this.c).b).b;
                r61 r61Var = (r61) this.b;
                stringBuffer.append(j - r61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(r61Var.b);
                stringBuffer.append(",len=");
                nd9 nd9Var = (nd9) r61Var;
                stringBuffer.append(nd9Var.f() + nd9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return j47.p(new StringBuilder("mp4[pos="), ((r61) this.b).b, "]");
        }
    }
}
