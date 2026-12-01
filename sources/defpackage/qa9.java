package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class qa9 implements h66 {
    public final byte a;
    public final Object b;

    public qa9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                py9 py9Var = (py9) obj;
                if (a66Var == a66.ON_CREATE) {
                    k66Var.m().b(this);
                    Bundle c = py9Var.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, qa9.class.getClassLoader()).asSubclass(ny9.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            ny9 ny9Var = (ny9) newInstance;
                                            if (py9Var instanceof zmc) {
                                                ymc f = ((zmc) py9Var).f();
                                                no g = py9Var.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    umc umcVar = (umc) linkedHashMap.get(str3);
                                                    umcVar.getClass();
                                                    cye.a(umcVar, g, py9Var.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                rmb.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            nic.g(m00.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    nic.g(rw6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        rmb.g("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                h27.c("Next event must be ON_CREATE");
                return;
            case 1:
                tw4[] tw4VarArr = (tw4[]) obj;
                if (tw4VarArr.length <= 0) {
                    if (tw4VarArr.length <= 0) {
                        return;
                    }
                    tw4 tw4Var = tw4VarArr[0];
                    throw null;
                }
                tw4 tw4Var2 = tw4VarArr[0];
                throw null;
            default:
                if (a66Var == a66.ON_CREATE) {
                    k66Var.m().b(this);
                    ((ky9) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + a66Var).toString());
        }
    }
}
