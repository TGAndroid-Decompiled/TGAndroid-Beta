package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class l6f extends g8f {
    public final gee a;
    public final int b;

    public l6f(gee geeVar) {
        geeVar.getClass();
        this.a = geeVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            gee geeVar2 = this.a;
            if (i >= geeVar2.s) {
                break;
            }
            int a = ((g8f) geeVar2.get(i)).a();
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
        gee geeVar = this.a;
        int i = geeVar.s;
        g8f g8fVar = (g8f) obj;
        int zza = g8fVar.zza();
        int c = g8f.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - g8fVar.zza();
        }
        gee geeVar2 = ((l6f) g8fVar).a;
        int i2 = geeVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((g8f) geeVar.get(i3)).compareTo((g8f) geeVar2.get(i3));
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
        if (obj == null || l6f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((l6f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(g8f.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        gee geeVar = this.a;
        if (geeVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = geeVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((g8f) geeVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(kwd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(kwd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            ft7.h(e);
            return null;
        }
    }
}
