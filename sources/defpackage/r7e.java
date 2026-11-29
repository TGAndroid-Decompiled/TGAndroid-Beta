package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class r7e {
    public static qy2 a(qy2 qy2Var, ry2 ry2Var) {
        ry2Var.getClass();
        if (pt5.a(qy2Var.getKey(), ry2Var)) {
            return qy2Var;
        }
        return null;
    }

    public static sy2 b(qy2 qy2Var, ry2 ry2Var) {
        ry2Var.getClass();
        if (pt5.a(qy2Var.getKey(), ry2Var)) {
            return z34.a;
        }
        return qy2Var;
    }

    public static sy2 c(qy2 qy2Var, sy2 sy2Var) {
        sy2Var.getClass();
        if (sy2Var == z34.a) {
            return qy2Var;
        }
        return (sy2) sy2Var.fold(qy2Var, new eo2((byte) 1));
    }

    public static n5e d() {
        String str;
        ClassLoader classLoader = r7e.class.getClassLoader();
        if (!n5e.class.equals(n5e.class)) {
            if (!n5e.class.getPackage().equals(r7e.class.getPackage())) {
                no5.i(n5e.class.getName());
                return null;
            }
            str = n5e.class.getPackage().getName() + ".BlazeGenerated" + n5e.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    ht2.u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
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
                for (Object obj : Arrays.asList(new r7e[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(c4e.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(n5e.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (n5e) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (n5e) n5e.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    ou9.i(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    ou9.i(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    ou9.i(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
