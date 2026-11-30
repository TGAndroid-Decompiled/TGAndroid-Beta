package defpackage;

import java.util.ArrayList;
public final class ira implements di7 {
    public final ArrayList a;

    public ira(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((hra) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((hra) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((hra) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        u0f.f(!z);
    }

    @Override
    public final np4 a() {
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
        if (obj != null && ira.class == obj.getClass()) {
            return this.a.equals(((ira) obj).a);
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
    public final void b(rv6 rv6Var) {
    }
}
