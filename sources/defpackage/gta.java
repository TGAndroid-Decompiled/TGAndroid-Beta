package defpackage;

import java.util.ArrayList;
public final class gta implements yj7 {
    public final ArrayList a;

    public gta(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((fta) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((fta) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((fta) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        v2f.f(!z);
    }

    @Override
    public final er4 a() {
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
        if (obj != null && gta.class == obj.getClass()) {
            return this.a.equals(((gta) obj).a);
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
    public final void b(jx6 jx6Var) {
    }
}
