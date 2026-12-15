package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class af9 implements v96 {
    public final byte a;
    public final Object b;

    public af9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t2a t2aVar = (t2a) obj;
                if (o96Var == o96.ON_CREATE) {
                    y96Var.m().b(this);
                    Bundle c = t2aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, af9.class.getClassLoader()).asSubclass(r2a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            r2a r2aVar = (r2a) newInstance;
                                            if (t2aVar instanceof dsc) {
                                                csc f = ((dsc) t2aVar).f();
                                                op g = t2aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    yrc yrcVar = (yrc) linkedHashMap.get(str3);
                                                    yrcVar.getClass();
                                                    p3f.a(yrcVar, g, t2aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                trb.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            pfc.h(o40.j("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    pfc.h(jo4.x("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        trb.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                j57.a("Next event must be ON_CREATE");
                return;
            case 1:
                wy4[] wy4VarArr = (wy4[]) obj;
                if (wy4VarArr.length <= 0) {
                    if (wy4VarArr.length <= 0) {
                        return;
                    }
                    wy4 wy4Var = wy4VarArr[0];
                    throw null;
                }
                wy4 wy4Var2 = wy4VarArr[0];
                throw null;
            default:
                if (o96Var == o96.ON_CREATE) {
                    y96Var.m().b(this);
                    ((o2a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + o96Var).toString());
        }
    }
}
