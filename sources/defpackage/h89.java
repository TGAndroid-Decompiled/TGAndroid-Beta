package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class h89 implements h46 {
    public final byte a;
    public final Object b;

    public h89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(k46 k46Var, a46 a46Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ew9 ew9Var = (ew9) obj;
                if (a46Var == a46.ON_CREATE) {
                    k46Var.m().b(this);
                    Bundle c = ew9Var.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, h89.class.getClassLoader()).asSubclass(cw9.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            cw9 cw9Var = (cw9) newInstance;
                                            if (ew9Var instanceof jkc) {
                                                ikc f = ((jkc) ew9Var).f();
                                                oo g = ew9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    ekc ekcVar = (ekc) linkedHashMap.get(str3);
                                                    ekcVar.getClass();
                                                    zue.a(ekcVar, g, ew9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                wtb.i("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            wtb.j(b00.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    wtb.j(me4.y("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        wtb.i("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                l07.e("Next event must be ON_CREATE");
                return;
            case 1:
                cv4[] cv4VarArr = (cv4[]) obj;
                if (cv4VarArr.length <= 0) {
                    if (cv4VarArr.length <= 0) {
                        return;
                    }
                    cv4 cv4Var = cv4VarArr[0];
                    throw null;
                }
                cv4 cv4Var2 = cv4VarArr[0];
                throw null;
            default:
                if (a46Var == a46.ON_CREATE) {
                    k46Var.m().b(this);
                    ((zv9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + a46Var).toString());
        }
    }
}
