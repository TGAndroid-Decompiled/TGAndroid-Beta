package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class n99 implements k56 {
    public final byte a;
    public final Object b;

    public n99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx9 mx9Var = (mx9) obj;
                if (d56Var == d56.ON_CREATE) {
                    n56Var.m().b(this);
                    Bundle c = mx9Var.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, n99.class.getClassLoader()).asSubclass(kx9.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            kx9 kx9Var = (kx9) newInstance;
                                            if (mx9Var instanceof rlc) {
                                                qlc f = ((rlc) mx9Var).f();
                                                oo g = mx9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    mlc mlcVar = (mlc) linkedHashMap.get(str3);
                                                    mlcVar.getClass();
                                                    ywe.a(mlcVar, g, mx9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                llb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            fhc.g(b00.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    fhc.g(uv6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        llb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                j17.c("Next event must be ON_CREATE");
                return;
            case 1:
                xv4[] xv4VarArr = (xv4[]) obj;
                if (xv4VarArr.length <= 0) {
                    if (xv4VarArr.length <= 0) {
                        return;
                    }
                    xv4 xv4Var = xv4VarArr[0];
                    throw null;
                }
                xv4 xv4Var2 = xv4VarArr[0];
                throw null;
            default:
                if (d56Var == d56.ON_CREATE) {
                    n56Var.m().b(this);
                    ((hx9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + d56Var).toString());
        }
    }
}
