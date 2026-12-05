package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class qc9 implements m76 {
    public final byte a;
    public final Object b;

    public qc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(p76 p76Var, f76 f76Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m0a m0aVar = (m0a) obj;
                if (f76Var == f76.ON_CREATE) {
                    p76Var.m().b(this);
                    Bundle c = m0aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, qc9.class.getClassLoader()).asSubclass(k0a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            k0a k0aVar = (k0a) newInstance;
                                            if (m0aVar instanceof jpc) {
                                                ipc f = ((jpc) m0aVar).f();
                                                bp g = m0aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    epc epcVar = (epc) linkedHashMap.get(str3);
                                                    epcVar.getClass();
                                                    q0f.a(epcVar, g, m0aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                xob.c("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            ucc.g(a10.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    ucc.g(wx6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        xob.c("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                m37.b("Next event must be ON_CREATE");
                return;
            case 1:
                xx4[] xx4VarArr = (xx4[]) obj;
                if (xx4VarArr.length <= 0) {
                    if (xx4VarArr.length <= 0) {
                        return;
                    }
                    xx4 xx4Var = xx4VarArr[0];
                    throw null;
                }
                xx4 xx4Var2 = xx4VarArr[0];
                throw null;
            default:
                if (f76Var == f76.ON_CREATE) {
                    p76Var.m().b(this);
                    ((h0a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + f76Var).toString());
        }
    }
}
