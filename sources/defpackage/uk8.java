package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class uk8 implements Handler.Callback {
    public final v07 a;
    public final red b;
    public f73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = jhc.q(this);
    public final pr c = new pr((byte) 1);

    public uk8(f73 f73Var, red redVar, v07 v07Var) {
        this.f = f73Var;
        this.b = redVar;
        this.a = v07Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            sk8 sk8Var = (sk8) message.obj;
            long j = sk8Var.a;
            long j2 = sk8Var.b;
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
