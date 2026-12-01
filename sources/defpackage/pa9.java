package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class pa9 implements i66 {
    public final byte a;
    public final Object b;

    public pa9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(l66 l66Var, b66 b66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oy9 oy9Var = (oy9) obj;
                if (b66Var == b66.ON_CREATE) {
                    l66Var.m().b(this);
                    Bundle c = oy9Var.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, pa9.class.getClassLoader()).asSubclass(my9.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            my9 my9Var = (my9) newInstance;
                                            if (oy9Var instanceof vmc) {
                                                umc f = ((vmc) oy9Var).f();
                                                no g = oy9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    qmc qmcVar = (qmc) linkedHashMap.get(str3);
                                                    qmcVar.getClass();
                                                    bye.a(qmcVar, g, oy9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                qmb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            kic.g(m00.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    kic.g(sw6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        qmb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                i27.c("Next event must be ON_CREATE");
                return;
            case 1:
                uw4[] uw4VarArr = (uw4[]) obj;
                if (uw4VarArr.length <= 0) {
                    if (uw4VarArr.length <= 0) {
                        return;
                    }
                    uw4 uw4Var = uw4VarArr[0];
                    throw null;
                }
                uw4 uw4Var2 = uw4VarArr[0];
                throw null;
            default:
                if (b66Var == b66.ON_CREATE) {
                    l66Var.m().b(this);
                    ((jy9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + b66Var).toString());
        }
    }
}
