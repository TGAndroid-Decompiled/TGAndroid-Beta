package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class bs6 {
    public final int a;
    public d1c b;
    public long c = -9223372036854775807L;
    public final ArrayList d = new ArrayList();
    public final zv5 e = new zv5(this, (byte) 27);

    public bs6(int i) {
        this.a = i;
    }

    public final void a() {
        if (this.b == null) {
            return;
        }
        e();
        this.b = null;
    }

    public final r74 b(e84 e84Var) {
        return new r74(this, e84Var, (byte) 1);
    }

    public final long c() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            j += ((Long) pair.second).longValue() - ((Long) pair.first).longValue();
        }
        return j;
    }

    public final void d(long j, long j2) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size() || ((Long) ((Pair) arrayList.get(i)).first).longValue() > j) {
                break;
            }
            i++;
        }
        arrayList.add(i, new Pair(Long.valueOf(j), Long.valueOf(j2)));
        int max = Math.max(0, i - 1);
        while (max < arrayList.size() - 1) {
            Pair pair = (Pair) arrayList.get(max);
            int i2 = max + 1;
            Pair pair2 = (Pair) arrayList.get(i2);
            if (((Long) pair.second).longValue() >= ((Long) pair2.first).longValue()) {
                arrayList.set(max, new Pair((Long) pair.first, Long.valueOf(Math.max(((Long) pair.second).longValue(), ((Long) pair2.second).longValue()))));
                arrayList.remove(i2);
            } else {
                max = i2;
            }
        }
    }

    public final void e() {
        pm.r(this.e);
        if (this.b == null || c() < 3000) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = this.b;
        tLMethod.listened_duration = (int) Math.round(c() / 1000.0d);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, null);
        this.c = -9223372036854775807L;
        this.d.clear();
    }

    public final void f(d1c d1cVar) {
        pm.r(this.e);
        if (d1cVar.id == 0) {
            d1cVar = null;
        }
        this.b = d1cVar;
        this.c = -9223372036854775807L;
        this.d.clear();
    }
}
