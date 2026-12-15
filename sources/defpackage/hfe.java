package defpackage;

import android.content.res.Configuration;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class hfe {
    public static ji6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new ji6(new mi6(ui0.j(configuration)));
        }
        return ji6.a(configuration.locale);
    }

    public static ede b() {
        String str;
        ClassLoader classLoader = hfe.class.getClassLoader();
        if (!ede.class.equals(ede.class)) {
            if (!ede.class.getPackage().equals(hfe.class.getPackage())) {
                gi6.j(ede.class.getName());
                return null;
            }
            str = ede.class.getPackage().getName() + ".BlazeGenerated" + ede.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    zu2.t(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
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
                for (Object obj : Arrays.asList(new hfe[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(tbe.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(ede.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (ede) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (ede) ede.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    jja.l(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    jja.l(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    jja.l(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
