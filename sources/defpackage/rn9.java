package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class rn9 implements kg6 {
    public final byte a;
    public final Object b;

    public rn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yba ybaVar = (yba) obj;
                if (dg6Var == dg6.ON_CREATE) {
                    ng6Var.m().b(this);
                    Bundle c = ybaVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, rn9.class.getClassLoader()).asSubclass(wba.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            wba wbaVar = (wba) newInstance;
                                            if (ybaVar instanceof x4d) {
                                                w4d f = ((x4d) ybaVar).f();
                                                pq g = ybaVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    r4d r4dVar = (r4d) linkedHashMap.get(str3);
                                                    r4dVar.getClass();
                                                    rgf.a(r4dVar, g, ybaVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                w5c.h("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            w5c.i(y50.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    w5c.i(yz6.m("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        w5c.h("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                ft7.h("Next event must be ON_CREATE");
                return;
            case 1:
                d45[] d45VarArr = (d45[]) obj;
                if (d45VarArr.length <= 0) {
                    if (d45VarArr.length <= 0) {
                        return;
                    }
                    d45 d45Var = d45VarArr[0];
                    throw null;
                }
                d45 d45Var2 = d45VarArr[0];
                throw null;
            default:
                if (dg6Var == dg6.ON_CREATE) {
                    ng6Var.m().b(this);
                    ((tba) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + dg6Var).toString());
        }
    }
}
