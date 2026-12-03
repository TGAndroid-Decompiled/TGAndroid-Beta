package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ll8 implements Handler.Callback {
    public final n17 a;
    public final rfd b;
    public y73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = gic.q(this);
    public final cs c = new cs((byte) 1);

    public ll8(y73 y73Var, rfd rfdVar, n17 n17Var) {
        this.f = y73Var;
        this.b = rfdVar;
        this.a = n17Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            jl8 jl8Var = (jl8) message.obj;
            long j = jl8Var.a;
            long j2 = jl8Var.b;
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
