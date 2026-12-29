package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class sjh extends nlh {
    public final org a;
    public final int b;

    public sjh(org orgVar) {
        orgVar.getClass();
        this.a = orgVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            org orgVar2 = this.a;
            if (i >= orgVar2.s) {
                break;
            }
            int a = ((nlh) orgVar2.get(i)).a();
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
        org orgVar = this.a;
        int i = orgVar.s;
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        org orgVar2 = ((sjh) nlhVar).a;
        int i2 = orgVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((nlh) orgVar.get(i3)).compareTo((nlh) orgVar2.get(i3));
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
        if (obj == null || sjh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((sjh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        org orgVar = this.a;
        if (orgVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = orgVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((nlh) orgVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(vgf.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(vgf.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            dn7.j(e);
            return null;
        }
    }
}
