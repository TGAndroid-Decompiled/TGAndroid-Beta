package defpackage;

import java.util.ArrayList;
public final class pva implements hm7 {
    public final ArrayList a;

    public pva(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((ova) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((ova) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((ova) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        evh.f(!z);
    }

    @Override
    public final dt4 a() {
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
        if (obj != null && pva.class == obj.getClass()) {
            return this.a.equals(((pva) obj).a);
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
