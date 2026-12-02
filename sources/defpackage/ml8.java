package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ml8 implements Handler.Callback {
    public final o17 a;
    public final sfd b;
    public y73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = hic.q(this);
    public final cs c = new cs((byte) 1);

    public ml8(y73 y73Var, sfd sfdVar, o17 o17Var) {
        this.f = y73Var;
        this.b = sfdVar;
        this.a = o17Var;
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
