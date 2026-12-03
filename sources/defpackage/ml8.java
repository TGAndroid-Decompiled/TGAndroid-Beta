package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ml8 implements Handler.Callback {
    public final p17 a;
    public final rfd b;
    public z73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = hic.q(this);
    public final ds c = new ds((byte) 1);

    public ml8(z73 z73Var, rfd rfdVar, p17 p17Var) {
        this.f = z73Var;
        this.b = rfdVar;
        this.a = p17Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            kl8 kl8Var = (kl8) message.obj;
            long j = kl8Var.a;
            long j2 = kl8Var.b;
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
