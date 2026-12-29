package defpackage;

import android.content.SharedPreferences;
import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public abstract class v81 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public v81() {
        this(240000);
    }

    public final void a(Pair pair, Object obj) {
        if (!j(pair.second)) {
            return;
        }
        HashMap hashMap = this.b;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.b = hashMap;
        }
        hashMap.put(pair, obj);
    }

    public boolean b(Object obj) {
        return false;
    }

    public final void c(int i, Object obj, ubf ubfVar) {
        Object obj2;
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        if (hashMap != null && hashMap.get(pair) != null) {
            nm.h3(new kw0(this, pair, ubfVar, (byte) 10));
            return;
        }
        HashMap hashMap2 = this.b;
        if (hashMap2 == null) {
            obj2 = null;
        } else {
            obj2 = hashMap2.get(pair);
        }
        if (obj2 != null && !i(pair)) {
            ubfVar.a(obj2);
            return;
        }
        nm.h3(new kw0(this, pair, ubfVar, (byte) 10));
        e(i, obj, new e(this, pair, obj, i, (byte) 4));
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof lj7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, nbf nbfVar) {
        ((e) nbfVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, u81 u81Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.emoticon = (String) obj;
        tLMethod.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ij7(u81Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        Long l;
        HashMap hashMap = this.d;
        if (hashMap != null) {
            l = (Long) hashMap.get(pair);
        } else {
            l = null;
        }
        if ((this instanceof lj7) && l == null) {
            int hashCode = pair.hashCode();
            SharedPreferences sharedPreferences = ((lj7) this).e.d4;
            l = Long.valueOf(sharedPreferences.getLong("effects_last_" + hashCode, 0L));
        }
        if (l != null && System.currentTimeMillis() - l.longValue() < this.a) {
            return false;
        }
        return true;
    }

    public boolean j(Object obj) {
        return true;
    }

    public v81(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
