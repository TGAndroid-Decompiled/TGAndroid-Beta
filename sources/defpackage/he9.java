package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class he9 implements aa6 {
    public final byte a;
    public final Object b;

    public he9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(da6 da6Var, t96 t96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a2a a2aVar = (a2a) obj;
                if (t96Var == t96.ON_CREATE) {
                    da6Var.m().b(this);
                    Bundle c = a2aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, he9.class.getClassLoader()).asSubclass(y1a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            y1a y1aVar = (y1a) newInstance;
                                            if (a2aVar instanceof ref) {
                                                qef f = ((ref) a2aVar).f();
                                                aq g = a2aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    kef kefVar = (kef) linkedHashMap.get(str3);
                                                    kefVar.getClass();
                                                    qqh.a(kefVar, g, a2aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                vce.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            wte.i(h50.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    wte.i(ss6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        vce.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                yl7.j("Next event must be ON_CREATE");
                return;
            case 1:
                xz4[] xz4VarArr = (xz4[]) obj;
                if (xz4VarArr.length <= 0) {
                    if (xz4VarArr.length <= 0) {
                        return;
                    }
                    xz4 xz4Var = xz4VarArr[0];
                    throw null;
                }
                xz4 xz4Var2 = xz4VarArr[0];
                throw null;
            default:
                if (t96Var == t96.ON_CREATE) {
                    da6Var.m().b(this);
                    ((v1a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + t96Var).toString());
        }
    }
}
