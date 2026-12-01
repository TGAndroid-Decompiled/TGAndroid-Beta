package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class sk8 implements Handler.Callback {
    public final u07 a;
    public final oed b;
    public f73 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = ghc.q(this);
    public final pr c = new pr((byte) 1);

    public sk8(f73 f73Var, oed oedVar, u07 u07Var) {
        this.f = f73Var;
        this.b = oedVar;
        this.a = u07Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            qk8 qk8Var = (qk8) message.obj;
            long j = qk8Var.a;
            long j2 = qk8Var.b;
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
