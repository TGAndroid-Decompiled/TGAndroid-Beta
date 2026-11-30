package defpackage;

import java.io.DataInputStream;
import java.io.EOFException;
public abstract class dk6 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dk6(j51 j51Var, dk6 dk6Var, String str) {
        this.a = (byte) 0;
        this.b = j51Var;
        this.c = dk6Var;
        this.d = str;
        this.e = new DataInputStream(j51Var);
    }

    public void a(wsd wsdVar) {
        wsdVar.v(this);
    }

    public final void b(dk6 dk6Var) {
        dk6Var.g();
        dk6Var.e(this);
        dk6 dk6Var2 = (dk6) this.d;
        if (dk6Var2 != null) {
            dk6Var2.f = dk6Var;
            dk6Var.e = dk6Var2;
            this.d = dk6Var;
            return;
        }
        this.c = dk6Var;
        this.d = dk6Var;
    }

    public final ck6 c() {
        u49 u49Var;
        j51 j51Var = (j51) this.b;
        DataInputStream dataInputStream = (DataInputStream) this.e;
        ck6 ck6Var = (ck6) this.f;
        if (ck6Var != null) {
            while (ck6Var.i() > 0) {
                if (((u49) ((j51) ck6Var.b)).skip(ck6Var.i()) == 0) {
                    throw new EOFException("Cannot skip atom");
                }
            }
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        String str = new String(bArr, "ISO8859_1");
        if (readInt == 1) {
            u49Var = new u49(j51Var, 16L, dataInputStream.readLong() - 16);
        } else {
            u49Var = new u49(j51Var, 8L, readInt - 8);
        }
        ck6 ck6Var2 = new ck6(u49Var, this, str, (byte) 0);
        this.f = ck6Var2;
        return ck6Var2;
    }

    public final ck6 d(String str) {
        ck6 c = c();
        String str2 = (String) c.d;
        if (str2.matches(str)) {
            return c;
        }
        bv3.e(me4.q("atom type mismatch, expected ", str, ", got ", str2));
        return null;
    }

    public void e(dk6 dk6Var) {
        this.b = dk6Var;
    }

    public String f() {
        return "";
    }

    public final void g() {
        dk6 dk6Var = (dk6) this.e;
        if (dk6Var != null) {
            dk6Var.f = (dk6) this.f;
        } else {
            dk6 dk6Var2 = (dk6) this.b;
            if (dk6Var2 != null) {
                dk6Var2.c = (dk6) this.f;
            }
        }
        dk6 dk6Var3 = (dk6) this.f;
        if (dk6Var3 != null) {
            dk6Var3.e = dk6Var;
        } else {
            dk6 dk6Var4 = (dk6) this.b;
            if (dk6Var4 != null) {
                dk6Var4.d = dk6Var;
            }
        }
        this.b = null;
        this.f = null;
        this.e = null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return getClass().getSimpleName() + "{" + f() + "}";
            default:
                return super.toString();
        }
    }

    public dk6() {
        this.a = (byte) 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }
}
