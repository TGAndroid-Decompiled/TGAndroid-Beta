package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class ib9 implements c76 {
    public final byte a;
    public final Object b;

    public ib9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fz9 fz9Var = (fz9) obj;
                if (v66Var == v66.ON_CREATE) {
                    f76Var.m().b(this);
                    Bundle c = fz9Var.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, ib9.class.getClassLoader()).asSubclass(dz9.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            dz9 dz9Var = (dz9) newInstance;
                                            if (fz9Var instanceof unc) {
                                                tnc f = ((unc) fz9Var).f();
                                                ap g = fz9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    pnc pncVar = (pnc) linkedHashMap.get(str3);
                                                    pncVar.getClass();
                                                    aze.a(pncVar, g, fz9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                knb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            rkc.f(z00.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    rkc.f(jg4.y("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        knb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                b37.c("Next event must be ON_CREATE");
                return;
            case 1:
                ox4[] ox4VarArr = (ox4[]) obj;
                if (ox4VarArr.length <= 0) {
                    if (ox4VarArr.length <= 0) {
                        return;
                    }
                    ox4 ox4Var = ox4VarArr[0];
                    throw null;
                }
                ox4 ox4Var2 = ox4VarArr[0];
                throw null;
            default:
                if (v66Var == v66.ON_CREATE) {
                    f76Var.m().b(this);
                    ((az9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + v66Var).toString());
        }
    }
}
