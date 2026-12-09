package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ho8 implements Handler.Callback {
    public final j37 a;
    public final oo6 b;
    public i83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = wkc.q(this);
    public final ps c = new ps((byte) 1);

    public ho8(i83 i83Var, oo6 oo6Var, j37 j37Var) {
        this.f = i83Var;
        this.b = oo6Var;
        this.a = j37Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            fo8 fo8Var = (fo8) message.obj;
            long j = fo8Var.a;
            long j2 = fo8Var.b;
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
