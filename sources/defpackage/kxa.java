package defpackage;

import java.util.ArrayList;
public final class kxa implements mn7 {
    public final ArrayList a;

    public kxa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((jxa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((jxa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((jxa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        wyh.f(!z);
    }

    @Override
    public final et4 a() {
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
        if (obj != null && kxa.class == obj.getClass()) {
            return this.a.equals(((kxa) obj).a);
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
    public final void b(a17 a17Var) {
    }
}
