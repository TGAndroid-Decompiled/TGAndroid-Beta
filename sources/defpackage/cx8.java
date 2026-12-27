package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class cx8 implements Handler.Callback {
    public final t63 a;
    public final xv6 b;
    public wa3 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = ghe.r(this);
    public final qt c = new qt((byte) 1);

    public cx8(wa3 wa3Var, xv6 xv6Var, t63 t63Var) {
        this.f = wa3Var;
        this.b = xv6Var;
        this.a = t63Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            ax8 ax8Var = (ax8) message.obj;
            long j = ax8Var.a;
            long j2 = ax8Var.b;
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
