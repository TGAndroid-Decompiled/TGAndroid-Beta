package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class nte extends ive {
    public final g1e a;
    public final int b;

    public nte(g1e g1eVar) {
        g1eVar.getClass();
        this.a = g1eVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            g1e g1eVar2 = this.a;
            if (i >= g1eVar2.s) {
                break;
            }
            int a = ((ive) g1eVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.b;
    }

    @Override
    public final int compareTo(Object obj) {
        g1e g1eVar = this.a;
        int i = g1eVar.s;
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - iveVar.zza();
        }
        g1e g1eVar2 = ((nte) iveVar).a;
        int i2 = g1eVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((ive) g1eVar.get(i3)).compareTo((ive) g1eVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((nte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        g1e g1eVar = this.a;
        if (g1eVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = g1eVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((ive) g1eVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(bsd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(bsd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            i57.a(e);
            return null;
        }
    }
}
