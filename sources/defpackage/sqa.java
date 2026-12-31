package defpackage;

import java.util.ArrayList;
public final class sqa implements gj7 {
    public final ArrayList a;

    public sqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((rqa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((rqa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((rqa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        a7i.f(!z);
    }

    @Override
    public final qq4 a() {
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
        if (obj != null && sqa.class == obj.getClass()) {
            return this.a.equals(((sqa) obj).a);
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
    public final void b(cx6 cx6Var) {
    }
}
