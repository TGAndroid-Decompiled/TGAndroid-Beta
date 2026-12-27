package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class ln9 implements cg6 {
    public final byte a;
    public final Object b;

    public ln9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qba qbaVar = (qba) obj;
                if (vf6Var == vf6.ON_CREATE) {
                    fg6Var.m().b(this);
                    Bundle c = qbaVar.g().c("androidx.savedstate.Restarter");
                    if (c != null) {
                        ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            int size = stringArrayList.size();
                            int i = 0;
                            while (i < size) {
                                String str = stringArrayList.get(i);
                                i++;
                                String str2 = str;
                                try {
                                    Class<? extends U> asSubclass = Class.forName(str2, false, ln9.class.getClassLoader()).asSubclass(oba.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            oba obaVar = (oba) newInstance;
                                            if (qbaVar instanceof doe) {
                                                coe f = ((doe) qbaVar).f();
                                                nq g = qbaVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    xne xneVar = (xne) linkedHashMap.get(str3);
                                                    xneVar.getClass();
                                                    c0h.a(xneVar, g, qbaVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                dld.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            zwd.h(w50.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    zwd.h(qz6.n("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        dld.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                bt7.j("Next event must be ON_CREATE");
                return;
            case 1:
                y35[] y35VarArr = (y35[]) obj;
                if (y35VarArr.length <= 0) {
                    if (y35VarArr.length <= 0) {
                        return;
                    }
                    y35 y35Var = y35VarArr[0];
                    throw null;
                }
                y35 y35Var2 = y35VarArr[0];
                throw null;
            default:
                if (vf6Var == vf6.ON_CREATE) {
                    fg6Var.m().b(this);
                    ((lba) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + vf6Var).toString());
        }
    }
}
