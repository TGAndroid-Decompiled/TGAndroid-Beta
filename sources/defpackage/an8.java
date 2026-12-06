package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class an8 implements Handler.Callback {
    public final f27 a;
    public final in6 b;
    public d83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = dkc.q(this);
    public final is c = new is((byte) 1);

    public an8(d83 d83Var, in6 in6Var, f27 f27Var) {
        this.f = d83Var;
        this.b = in6Var;
        this.a = f27Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            ym8 ym8Var = (ym8) message.obj;
            long j = ym8Var.a;
            long j2 = ym8Var.b;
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
