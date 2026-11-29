package defpackage;

import java.util.ArrayList;
public final class jqa implements wh7 {
    public final ArrayList a;

    public jqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((iqa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((iqa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((iqa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        kze.f(!z);
    }

    @Override
    public final np4 a() {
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
        if (obj != null && jqa.class == obj.getClass()) {
            return this.a.equals(((jqa) obj).a);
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
    public final void b(jv6 jv6Var) {
    }
}
