package defpackage;

import java.util.ArrayList;
public final class cxa implements im7 {
    public final ArrayList a;

    public cxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((bxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((bxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((bxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        k7f.f(!z);
    }

    @Override
    public final hs4 a() {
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
        if (obj != null && cxa.class == obj.getClass()) {
            return this.a.equals(((cxa) obj).a);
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
    public final void b(qz6 qz6Var) {
    }
}
