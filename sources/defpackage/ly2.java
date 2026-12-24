package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
public final class ly2 {
    public String a;

    public ly2(String str) {
        str.getClass();
        this.a = str;
    }

    public static CharSequence b(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(b(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(b(it.next()));
                }
            }
        } catch (IOException e) {
            ft7.h(e);
        }
    }
}
