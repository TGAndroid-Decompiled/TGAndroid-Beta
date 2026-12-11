package defpackage;

import java.util.ArrayList;
public final class rva implements il7 {
    public final ArrayList a;

    public rva(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((qva) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((qva) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((qva) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        g5f.f(!z);
    }

    @Override
    public final sr4 a() {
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
        if (obj != null && rva.class == obj.getClass()) {
            return this.a.equals(((rva) obj).a);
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
    public final void b(sy6 sy6Var) {
    }
}
