package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class iz4 extends g3d {
    public static final zt7 h = new Object();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public iz4(boolean z) {
        this.e = z;
    }

    @Override
    public final void b() {
        if (fz4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(cy4 cy4Var, boolean z) {
        if (fz4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + cy4Var);
        }
        e(cy4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (fz4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        iz4 iz4Var = (iz4) hashMap.get(str);
        if (iz4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(iz4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iz4Var.d((String) obj, true);
                }
            }
            iz4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        l3d l3dVar = (l3d) hashMap2.get(str);
        if (l3dVar != null) {
            l3dVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && iz4.class == obj.getClass()) {
                iz4 iz4Var = (iz4) obj;
                if (this.b.equals(iz4Var.b) && this.c.equals(iz4Var.c) && this.d.equals(iz4Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(cy4 cy4Var) {
        if (this.g) {
            if (fz4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.b.remove(cy4Var.e) != null && fz4.K(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + cy4Var);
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
