package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
public final class kz4 extends r4d {
    public static final nu7 h = new Object();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public kz4(boolean z) {
        this.e = z;
    }

    @Override
    public final void b() {
        if (hz4.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(ey4 ey4Var, boolean z) {
        if (hz4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + ey4Var);
        }
        e(ey4Var.e, z);
    }

    public final void d(String str, boolean z) {
        if (hz4.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.c;
        kz4 kz4Var = (kz4) hashMap.get(str);
        if (kz4Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(kz4Var.c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kz4Var.d((String) obj, true);
                }
            }
            kz4Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.d;
        w4d w4dVar = (w4d) hashMap2.get(str);
        if (w4dVar != null) {
            w4dVar.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kz4.class == obj.getClass()) {
                kz4 kz4Var = (kz4) obj;
                if (this.b.equals(kz4Var.b) && this.c.equals(kz4Var.c) && this.d.equals(kz4Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(ey4 ey4Var) {
        if (this.g) {
            if (hz4.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.b.remove(ey4Var.e) != null && hz4.K(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + ey4Var);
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
