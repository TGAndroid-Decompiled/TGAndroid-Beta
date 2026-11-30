package defpackage;

import java.util.ArrayList;
public final class aqa implements ah7 {
    public final ArrayList a;

    public aqa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((zpa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((zpa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((zpa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        yye.f(!z);
    }

    @Override
    public final ip4 a() {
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
        if (obj != null && aqa.class == obj.getClass()) {
            return this.a.equals(((aqa) obj).a);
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
    public final void b(pu6 pu6Var) {
    }
}
