package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class fnd {
    public static final hnd a;

    static {
        eg9 eg9Var;
        try {
            eg9Var = new eg9((WebViewProviderFactoryBoundaryInterface) m11.a(WebViewProviderFactoryBoundaryInterface.class, trf.a()), (byte) 26);
        } catch (ClassNotFoundException unused) {
            eg9Var = new Object();
        } catch (IllegalAccessException e) {
            e = e;
            w5c.m(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            w5c.m(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            w5c.m(e);
            return;
        }
        a = eg9Var;
    }
}
