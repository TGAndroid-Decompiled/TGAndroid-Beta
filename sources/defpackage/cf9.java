package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class cf9 implements x96 {
    public final byte a;
    public final Object b;

    public cf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(aa6 aa6Var, q96 q96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v2a v2aVar = (v2a) obj;
                if (q96Var == q96.ON_CREATE) {
                    aa6Var.m().b(this);
                    Bundle c = v2aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, cf9.class.getClassLoader()).asSubclass(t2a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            t2a t2aVar = (t2a) newInstance;
                                            if (v2aVar instanceof fsc) {
                                                esc f = ((fsc) v2aVar).f();
                                                op g = v2aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    asc ascVar = (asc) linkedHashMap.get(str3);
                                                    ascVar.getClass();
                                                    r3f.a(ascVar, g, v2aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                vrb.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            rfc.h(o40.j("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    rfc.h(jo4.x("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        vrb.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                l57.a("Next event must be ON_CREATE");
                return;
            case 1:
                yy4[] yy4VarArr = (yy4[]) obj;
                if (yy4VarArr.length <= 0) {
                    if (yy4VarArr.length <= 0) {
                        return;
                    }
                    yy4 yy4Var = yy4VarArr[0];
                    throw null;
                }
                yy4 yy4Var2 = yy4VarArr[0];
                throw null;
            default:
                if (q96Var == q96.ON_CREATE) {
                    aa6Var.m().b(this);
                    ((q2a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + q96Var).toString());
        }
    }
}
