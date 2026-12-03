package defpackage;

import java.util.ArrayList;
public final class fta implements xj7 {
    public final ArrayList a;

    public fta(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((eta) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((eta) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((eta) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        v2f.f(!z);
    }

    @Override
    public final cr4 a() {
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
        if (obj != null && fta.class == obj.getClass()) {
            return this.a.equals(((fta) obj).a);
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
    public final void b(hx6 hx6Var) {
    }
}
