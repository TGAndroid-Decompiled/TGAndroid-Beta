package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ri8 implements Handler.Callback {
    public final oz6 a;
    public final p15 b;
    public h73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = ifc.q(this);
    public final qs c = new qs((byte) 1);

    public ri8(h73 h73Var, p15 p15Var, oz6 oz6Var) {
        this.f = h73Var;
        this.b = p15Var;
        this.a = oz6Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            pi8 pi8Var = (pi8) message.obj;
            long j = pi8Var.a;
            long j2 = pi8Var.b;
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
