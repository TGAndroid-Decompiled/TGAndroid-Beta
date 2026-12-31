package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class cdh {
    public static h21 a(int i, f21 f21Var, int i2) {
        int i3 = i2 & 2;
        f21 f21Var2 = f21.a;
        if (i3 != 0) {
            f21Var = f21Var2;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    if (i != Integer.MAX_VALUE) {
                        if (f21Var == f21Var2) {
                            return new h21(i);
                        }
                        return new zs2(i, f21Var);
                    }
                    return new h21(Integer.MAX_VALUE);
                } else if (f21Var == f21Var2) {
                    return new h21(0);
                } else {
                    return new zs2(1, f21Var);
                }
            } else if (f21Var == f21Var2) {
                return new zs2(1, f21.b);
            } else {
                qf6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                return null;
            }
        } else if (f21Var == f21Var2) {
            ag1.p.getClass();
            return new h21(zf1.b);
        } else {
            return new zs2(1, f21Var);
        }
    }

    public static zah b() {
        String str;
        ClassLoader classLoader = cdh.class.getClassLoader();
        if (!zah.class.equals(zah.class)) {
            if (!zah.class.getPackage().equals(cdh.class.getPackage())) {
                qf6.j(zah.class.getName());
                return null;
            }
            str = zah.class.getPackage().getName() + ".BlazeGenerated" + zah.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    os2.u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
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
                for (Object obj : Arrays.asList(new cdh[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(o9h.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(zah.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (zah) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (zah) zah.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    qba.p(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    qba.p(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    qba.p(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
