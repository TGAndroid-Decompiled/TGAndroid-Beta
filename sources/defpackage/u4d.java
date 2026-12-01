package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class u4d {
    public static final w4d a;

    static {
        w4d tk2Var;
        try {
            tk2Var = new qu8((WebViewProviderFactoryBoundaryInterface) bz0.a(WebViewProviderFactoryBoundaryInterface.class, t8f.a()), (byte) 23);
        } catch (ClassNotFoundException unused) {
            tk2Var = new tk2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            qmb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            qmb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            qmb.h(e);
            return;
        }
        a = tk2Var;
    }
}
