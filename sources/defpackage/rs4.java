package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class rs4 extends kqf {
    public static final rfi h = new Object();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public rs4(boolean z) {
        this.e = z;
    }

    @Override
    public final void b() {
        if (os4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(mr4 mr4Var, boolean z) {
        if (os4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + mr4Var);
        }
        e(mr4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (os4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        rs4 rs4Var = (rs4) hashMap.get(str);
        if (rs4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(rs4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rs4Var.d((String) obj, true);
                }
            }
            rs4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        rqf rqfVar = (rqf) hashMap2.get(str);
        if (rqfVar != null) {
            rqfVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rs4.class == obj.getClass()) {
                rs4 rs4Var = (rs4) obj;
                if (this.b.equals(rs4Var.b) && this.c.equals(rs4Var.c) && this.d.equals(rs4Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(mr4 mr4Var) {
        if (this.g) {
            if (os4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.b.remove(mr4Var.e) != null && os4.K(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + mr4Var);
        }
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode();
        return this.d.hashCode() + ((hashCode + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
