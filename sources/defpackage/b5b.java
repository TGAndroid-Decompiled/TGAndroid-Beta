package defpackage;

import java.util.ArrayList;
public final class b5b implements cs7 {
    public final ArrayList a;

    public b5b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((a5b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((a5b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((a5b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        nif.f(!z);
    }

    @Override
    public final ew4 a() {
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
        if (obj != null && b5b.class == obj.getClass()) {
            return this.a.equals(((b5b) obj).a);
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
    public final void b(m57 m57Var) {
    }
}
