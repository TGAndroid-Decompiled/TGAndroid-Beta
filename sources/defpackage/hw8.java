package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class hw8 implements Handler.Callback {
    public final z63 a;
    public final ob5 b;
    public cb3 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = swc.r(this);
    public final st c = new st((byte) 1);

    public hw8(cb3 cb3Var, ob5 ob5Var, z63 z63Var) {
        this.f = cb3Var;
        this.b = ob5Var;
        this.a = z63Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            fw8 fw8Var = (fw8) message.obj;
            long j = fw8Var.a;
            long j2 = fw8Var.b;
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
