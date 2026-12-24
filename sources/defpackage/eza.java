package defpackage;

import java.util.ArrayList;
public final class eza implements nn7 {
    public final ArrayList a;

    public eza(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((dza) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((dza) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((dza) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        vaf.f(!z);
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
        if (obj != null && eza.class == obj.getClass()) {
            return this.a.equals(((eza) obj).a);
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
    public final void b(v07 v07Var) {
    }
}
