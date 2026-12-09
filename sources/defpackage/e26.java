package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
public final class e26 implements kv3 {
    public final byte a;
    public String b;

    public e26(String str) {
        this.a = (byte) 0;
        str.getClass();
        this.b = str;
    }

    public static CharSequence c(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final int A(int i) {
        return -1;
    }

    @Override
    public final boolean C(int i) {
        return false;
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(c(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(c(it.next()));
                }
            }
        } catch (IOException e) {
            w47.b(e);
        }
    }

    public final String b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }
}
