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
public abstract class lfe {
    public static mi6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new mi6(new pi6(ui0.j(configuration)));
        }
        return mi6.a(configuration.locale);
    }

    public static ide b() {
        String str;
        ClassLoader classLoader = lfe.class.getClassLoader();
        if (!ide.class.equals(ide.class)) {
            if (!ide.class.getPackage().equals(lfe.class.getPackage())) {
                ji6.j(ide.class.getName());
                return null;
            }
            str = ide.class.getPackage().getName() + ".BlazeGenerated" + ide.class.getSimpleName() + "Loader";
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
                for (Object obj : Arrays.asList(new lfe[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(xbe.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(ide.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (ide) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (ide) ide.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    mja.l(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    mja.l(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    mja.l(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
