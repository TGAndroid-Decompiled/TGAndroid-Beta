package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ql8 implements Handler.Callback {
    public final oh2 a;
    public final tq9 b;
    public l63 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = pjf.r(this);
    public final et c = new et((byte) 1);

    public ql8(l63 l63Var, tq9 tq9Var, oh2 oh2Var) {
        this.f = l63Var;
        this.b = tq9Var;
        this.a = oh2Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            ol8 ol8Var = (ol8) message.obj;
            long j = ol8Var.a;
            long j2 = ol8Var.b;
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
