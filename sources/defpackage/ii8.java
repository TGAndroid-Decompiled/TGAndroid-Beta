package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class ii8 implements Handler.Callback {
    public final vy6 a;
    public final t05 b;
    public i63 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = xec.q(this);
    public final qr c = new qr((byte) 1);

    public ii8(i63 i63Var, t05 t05Var, vy6 vy6Var) {
        this.f = i63Var;
        this.b = t05Var;
        this.a = vy6Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            gi8 gi8Var = (gi8) message.obj;
            long j = gi8Var.a;
            long j2 = gi8Var.b;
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
