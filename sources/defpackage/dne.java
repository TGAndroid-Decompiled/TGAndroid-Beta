package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class dne extends yoe {
    public final uud a;
    public final int b;

    public dne(uud uudVar) {
        uudVar.getClass();
        this.a = uudVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            uud uudVar2 = this.a;
            if (i >= uudVar2.s) {
                break;
            }
            int a = ((yoe) uudVar2.get(i)).a();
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
        uud uudVar = this.a;
        int i = uudVar.s;
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        uud uudVar2 = ((dne) yoeVar).a;
        int i2 = uudVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((yoe) uudVar.get(i3)).compareTo((yoe) uudVar2.get(i3));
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
        if (obj == null || dne.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dne) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        uud uudVar = this.a;
        if (uudVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = uudVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((yoe) uudVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(pld.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(pld.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            j17.c(e);
            return null;
        }
    }
}
