package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class dp8 implements Handler.Callback {
    public final y37 a;
    public final bw9 b;
    public u83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = smc.q(this);
    public final qs c = new qs((byte) 1);

    public dp8(u83 u83Var, bw9 bw9Var, y37 y37Var) {
        this.f = u83Var;
        this.b = bw9Var;
        this.a = y37Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            bp8 bp8Var = (bp8) message.obj;
            long j = bp8Var.a;
            long j2 = bp8Var.b;
            Long valueOf = Long.valueOf(j2);
            TreeMap treeMap = this.e;
            Long l = (Long) treeMap.get(valueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            } else if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
