package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class de9 implements y86 {
    public final byte a;
    public final Object b;

    public de9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s1a s1aVar = (s1a) obj;
                if (r86Var == r86.ON_CREATE) {
                    b96Var.m().b(this);
                    Bundle c = s1aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, de9.class.getClassLoader()).asSubclass(q1a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            q1a q1aVar = (q1a) newInstance;
                                            if (s1aVar instanceof kqc) {
                                                jqc f = ((kqc) s1aVar).f();
                                                np g = s1aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    fqc fqcVar = (fqc) linkedHashMap.get(str3);
                                                    fqcVar.getClass();
                                                    p1f.a(fqcVar, g, s1aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                bqb.d("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            ffc.g(k10.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    ffc.g(bh4.y("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        bqb.d("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                w47.b("Next event must be ON_CREATE");
                return;
            case 1:
                hy4[] hy4VarArr = (hy4[]) obj;
                if (hy4VarArr.length <= 0) {
                    if (hy4VarArr.length <= 0) {
                        return;
                    }
                    hy4 hy4Var = hy4VarArr[0];
                    throw null;
                }
                hy4 hy4Var2 = hy4VarArr[0];
                throw null;
            default:
                if (r86Var == r86.ON_CREATE) {
                    b96Var.m().b(this);
                    ((n1a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + r86Var).toString());
        }
    }
}
