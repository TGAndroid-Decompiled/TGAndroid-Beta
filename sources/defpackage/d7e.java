package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class d7e {
    public static final vx2 a(vx2 vx2Var, vx2 vx2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) vx2Var.fold(bool, new gn2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) vx2Var2.fold(bool, new gn2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return vx2Var.plus(vx2Var2);
        }
        gn2 gn2Var = new gn2((byte) 3);
        d34 d34Var = d34.a;
        vx2 vx2Var3 = (vx2) vx2Var.fold(d34Var, gn2Var);
        vx2 vx2Var4 = vx2Var2;
        if (booleanValue2) {
            vx2Var4 = vx2Var2.fold(d34Var, new gn2((byte) 4));
        }
        return vx2Var3.plus(vx2Var4);
    }

    public static final vx2 b(dy2 dy2Var, vx2 vx2Var) {
        vx2 a = a(dy2Var.c(), vx2Var, true);
        zc3 zc3Var = lp3.a;
        if (a != zc3Var && a.get(zj2.b) == null) {
            return a.plus(zc3Var);
        }
        return a;
    }

    public static final pbc c(ix2 ix2Var, vx2 vx2Var, Object obj) {
        pbc pbcVar = null;
        if ((ix2Var instanceof fy2) && vx2Var.get(qbc.a) != null) {
            fy2 fy2Var = (fy2) ix2Var;
            while (true) {
                if (!(fy2Var instanceof jp3) && (fy2Var = fy2Var.getCallerFrame()) != null) {
                    if (fy2Var instanceof pbc) {
                        pbcVar = (pbc) fy2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (pbcVar != null) {
                pbcVar.T(vx2Var, obj);
            }
        }
        return pbcVar;
    }

    public static a5e d() {
        String str;
        ClassLoader classLoader = d7e.class.getClassLoader();
        if (!a5e.class.equals(a5e.class)) {
            if (!a5e.class.getPackage().equals(d7e.class.getPackage())) {
                kr5.i(a5e.class.getName());
                return null;
            }
            str = a5e.class.getPackage().getName() + ".BlazeGenerated" + a5e.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    ks2.u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException(e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : Arrays.asList(new d7e[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(p3e.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(a5e.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (a5e) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (a5e) a5e.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    eu9.l(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    eu9.l(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    eu9.l(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
