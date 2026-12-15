package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ap8 implements Handler.Callback {
    public final v37 a;
    public final yv9 b;
    public u83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = nmc.q(this);
    public final qs c = new qs((byte) 1);

    public ap8(u83 u83Var, yv9 yv9Var, v37 v37Var) {
        this.f = u83Var;
        this.b = yv9Var;
        this.a = v37Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            yo8 yo8Var = (yo8) message.obj;
            long j = yo8Var.a;
            long j2 = yo8Var.b;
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
