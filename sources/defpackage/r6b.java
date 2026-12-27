package defpackage;

import java.util.ArrayList;
public final class r6b implements kt7 {
    public final ArrayList a;

    public r6b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((q6b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((q6b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((q6b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        i4h.f(!z);
    }

    @Override
    public final cx4 a() {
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
        if (obj != null && r6b.class == obj.getClass()) {
            return this.a.equals(((r6b) obj).a);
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
    public final void b(r67 r67Var) {
    }
}
