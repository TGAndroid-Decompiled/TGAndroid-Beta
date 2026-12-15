package defpackage;

import java.util.ArrayList;
public final class dxa implements jm7 {
    public final ArrayList a;

    public dxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((cxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((cxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((cxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        m7f.f(!z);
    }

    @Override
    public final is4 a() {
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
        if (obj != null && dxa.class == obj.getClass()) {
            return this.a.equals(((dxa) obj).a);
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
    public final void b(rz6 rz6Var) {
    }
}
