package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class bp8 implements Handler.Callback {
    public final w37 a;
    public final zv9 b;
    public u83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = pmc.q(this);
    public final qs c = new qs((byte) 1);

    public bp8(u83 u83Var, zv9 zv9Var, w37 w37Var) {
        this.f = u83Var;
        this.b = zv9Var;
        this.a = w37Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            zo8 zo8Var = (zo8) message.obj;
            long j = zo8Var.a;
            long j2 = zo8Var.b;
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
