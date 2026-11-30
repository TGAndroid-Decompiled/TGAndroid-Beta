package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class qj8 implements Handler.Callback {
    public final wz6 a;
    public final o15 b;
    public l63 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = egc.q(this);
    public final qr c = new qr((byte) 1);

    public qj8(l63 l63Var, o15 o15Var, wz6 wz6Var) {
        this.f = l63Var;
        this.b = o15Var;
        this.a = wz6Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            oj8 oj8Var = (oj8) message.obj;
            long j = oj8Var.a;
            long j2 = oj8Var.b;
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
