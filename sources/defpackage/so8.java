package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class so8 implements Handler.Callback {
    public final bl2 a;
    public final i75 b;
    public z73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = t7f.r(this);
    public final ct c = new ct((byte) 1);

    public so8(z73 z73Var, i75 i75Var, bl2 bl2Var) {
        this.f = z73Var;
        this.b = i75Var;
        this.a = bl2Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            qo8 qo8Var = (qo8) message.obj;
            long j = qo8Var.a;
            long j2 = qo8Var.b;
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
