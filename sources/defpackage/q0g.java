package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class q0g {
    public static final s0g a;

    static {
        s0g fm5Var;
        try {
            fm5Var = new q8b((WebViewProviderFactoryBoundaryInterface) f01.a(WebViewProviderFactoryBoundaryInterface.class, g6i.a()), (byte) 10);
        } catch (ClassNotFoundException unused) {
            fm5Var = new fm5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            cze.i(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            cze.i(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            cze.i(e);
            return;
        }
        a = fm5Var;
    }
}
