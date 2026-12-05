package defpackage;

import java.util.ArrayList;
public final class sua implements jk7 {
    public final ArrayList a;

    public sua(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((rua) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((rua) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((rua) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        q4f.f(!z);
    }

    @Override
    public final mr4 a() {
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
        if (obj != null && sua.class == obj.getClass()) {
            return this.a.equals(((sua) obj).a);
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
    public final void b(tx6 tx6Var) {
    }
}
