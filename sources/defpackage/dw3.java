package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
public final class dw3 {
    public final String a;

    public dw3(String str, byte b) {
        switch (b) {
            case 1:
                str.getClass();
                this.a = str;
                return;
            default:
                this.a = str;
                return;
        }
    }

    public static dw3 b(te8 te8Var) {
        String str;
        String str2;
        te8Var.O(2);
        int A = te8Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((te8Var.A() >> 3) & 31);
        if (i != 4 && i != 5 && i != 7 && i != 8) {
            if (i == 9) {
                str = "dvav";
            } else if (i == 10) {
                str = "dav1";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb = new StringBuilder(str);
        String str3 = ".";
        if (i >= 10) {
            str2 = ".";
        } else {
            str2 = ".0";
        }
        sb.append(str2);
        sb.append(i);
        if (A2 < 10) {
            str3 = ".0";
        }
        sb.append(str3);
        sb.append(A2);
        return new dw3(sb.toString(), (byte) 0);
    }

    public static CharSequence c(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(c(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(c(it.next()));
                }
            }
        } catch (IOException e) {
            bt7.j(e);
        }
    }
}
