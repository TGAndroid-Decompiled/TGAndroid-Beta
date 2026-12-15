package defpackage;

import java.util.ArrayList;
public final class fxa implements lm7 {
    public final ArrayList a;

    public fxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((exa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((exa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((exa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        o7f.f(!z);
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
        if (obj != null && fxa.class == obj.getClass()) {
            return this.a.equals(((fxa) obj).a);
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
    public final void b(tz6 tz6Var) {
    }
}
