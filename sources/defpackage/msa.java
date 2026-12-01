package defpackage;

import java.util.ArrayList;
public final class msa implements ej7 {
    public final ArrayList a;

    public msa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((lsa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((lsa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((lsa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        x1f.f(!z);
    }

    @Override
    public final kq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && msa.class == obj.getClass()) {
            return this.a.equals(((msa) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override
    public final void b(pw6 pw6Var) {
    }
}
