package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class q7d {
    public static final s7d a;

    static {
        s7d ll2Var;
        try {
            ll2Var = new he9((WebViewProviderFactoryBoundaryInterface) tz0.a(WebViewProviderFactoryBoundaryInterface.class, rbf.a()), (byte) 20);
        } catch (ClassNotFoundException unused) {
            ll2Var = new ll2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            fpb.d(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            fpb.d(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            fpb.d(e);
            return;
        }
        a = ll2Var;
    }
}
