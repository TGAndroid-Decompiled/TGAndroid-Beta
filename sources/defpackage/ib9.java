package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class ib9 implements d76 {
    public final byte a;
    public final Object b;

    public ib9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(g76 g76Var, w66 w66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fz9 fz9Var = (fz9) obj;
                if (w66Var == w66.ON_CREATE) {
                    g76Var.m().b(this);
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
                                                bp g = fz9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    pnc pncVar = (pnc) linkedHashMap.get(str3);
                                                    pncVar.getClass();
                                                    zye.a(pncVar, g, fz9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                knb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            rkc.f(a10.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    rkc.f(en4.x("Class ", str2, " wasn't found"), e3);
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
                c37.c("Next event must be ON_CREATE");
                return;
            case 1:
                px4[] px4VarArr = (px4[]) obj;
                if (px4VarArr.length <= 0) {
                    if (px4VarArr.length <= 0) {
                        return;
                    }
                    px4 px4Var = px4VarArr[0];
                    throw null;
                }
                px4 px4Var2 = px4VarArr[0];
                throw null;
            default:
                if (w66Var == w66.ON_CREATE) {
                    g76Var.m().b(this);
                    ((az9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + w66Var).toString());
        }
    }
}
