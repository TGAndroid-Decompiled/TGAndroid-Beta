package defpackage;

import android.net.Uri;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class o5h {
    public static Uri a(Uri uri) {
        if (uri.isHierarchical() && uri.getQueryParameter("CMCD") != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.clearQuery();
            for (String str : uri.getQueryParameterNames()) {
                if (!str.equals("CMCD")) {
                    for (String str2 : uri.getQueryParameters(str)) {
                        buildUpon.appendQueryParameter(str, str2);
                    }
                }
            }
            return buildUpon.build();
        }
        return uri;
    }

    public static l3h b() {
        String str;
        ClassLoader classLoader = o5h.class.getClassLoader();
        if (!l3h.class.equals(l3h.class)) {
            if (!l3h.class.getPackage().equals(o5h.class.getPackage())) {
                ej6.j(l3h.class.getName());
                return null;
            }
            str = l3h.class.getPackage().getName() + ".BlazeGenerated" + l3h.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    eu2.u(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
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
                for (Object obj : Arrays.asList(new o5h[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(a2h.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(l3h.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (l3h) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (l3h) l3h.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    xha.p(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    xha.p(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    xha.p(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
