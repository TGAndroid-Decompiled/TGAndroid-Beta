package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class tq8 implements Handler.Callback {
    public final ue3 a;
    public final d65 b;
    public p83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = spc.q(this);
    public final qs c = new qs((byte) 1);

    public tq8(p83 p83Var, d65 d65Var, ue3 ue3Var) {
        this.f = p83Var;
        this.b = d65Var;
        this.a = ue3Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            rq8 rq8Var = (rq8) message.obj;
            long j = rq8Var.a;
            long j2 = rq8Var.b;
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
