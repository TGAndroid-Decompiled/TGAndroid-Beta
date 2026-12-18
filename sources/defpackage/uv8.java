package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class uv8 implements Handler.Callback {
    public final re3 a;
    public final ha5 b;
    public aa3 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = ovc.r(this);
    public final rs c = new rs((byte) 1);

    public uv8(aa3 aa3Var, ha5 ha5Var, re3 re3Var) {
        this.f = aa3Var;
        this.b = ha5Var;
        this.a = re3Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            sv8 sv8Var = (sv8) message.obj;
            long j = sv8Var.a;
            long j2 = sv8Var.b;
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
