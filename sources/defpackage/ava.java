package defpackage;

import java.util.ArrayList;
public final class ava implements pk7 {
    public final ArrayList a;

    public ava(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((zua) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((zua) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((zua) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        u4f.f(!z);
    }

    @Override
    public final or4 a() {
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
        if (obj != null && ava.class == obj.getClass()) {
            return this.a.equals(((ava) obj).a);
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
    public final void b(zx6 zx6Var) {
    }
}
