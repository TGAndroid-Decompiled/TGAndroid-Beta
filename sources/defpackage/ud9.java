package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class ud9 implements w86 {
    public final byte a;
    public final Object b;

    public ud9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j1a j1aVar = (j1a) obj;
                if (p86Var == p86.ON_CREATE) {
                    z86Var.m().b(this);
                    Bundle c = j1aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, ud9.class.getClassLoader()).asSubclass(h1a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            h1a h1aVar = (h1a) newInstance;
                                            if (j1aVar instanceof aqc) {
                                                zpc f = ((aqc) j1aVar).f();
                                                np g = j1aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    vpc vpcVar = (vpc) linkedHashMap.get(str3);
                                                    vpcVar.getClass();
                                                    g1f.a(vpcVar, g, j1aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                xpb.d("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            odc.g(j10.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    odc.g(ah4.y("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        xpb.d("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                k47.b("Next event must be ON_CREATE");
                return;
            case 1:
                fy4[] fy4VarArr = (fy4[]) obj;
                if (fy4VarArr.length <= 0) {
                    if (fy4VarArr.length <= 0) {
                        return;
                    }
                    fy4 fy4Var = fy4VarArr[0];
                    throw null;
                }
                fy4 fy4Var2 = fy4VarArr[0];
                throw null;
            default:
                if (p86Var == p86.ON_CREATE) {
                    z86Var.m().b(this);
                    ((e1a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + p86Var).toString());
        }
    }
}
