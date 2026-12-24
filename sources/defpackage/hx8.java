package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class hx8 implements Handler.Callback {
    public final b73 a;
    public final qb5 b;
    public eb3 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = ayc.r(this);
    public final st c = new st((byte) 1);

    public hx8(eb3 eb3Var, qb5 qb5Var, b73 b73Var) {
        this.f = eb3Var;
        this.b = qb5Var;
        this.a = b73Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            fx8 fx8Var = (fx8) message.obj;
            long j = fx8Var.a;
            long j2 = fx8Var.b;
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
