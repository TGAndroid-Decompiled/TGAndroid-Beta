package defpackage;

import java.util.ArrayList;
public final class jsa implements dj7 {
    public final ArrayList a;

    public jsa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((isa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((isa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((isa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        u1f.f(!z);
    }

    @Override
    public final jq4 a() {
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
        if (obj != null && jsa.class == obj.getClass()) {
            return this.a.equals(((jsa) obj).a);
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
    public final void b(ow6 ow6Var) {
    }
}
