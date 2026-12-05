package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class j7d {
    public static final l7d a;

    static {
        l7d gl2Var;
        try {
            gl2Var = new ct8((WebViewProviderFactoryBoundaryInterface) oz0.a(WebViewProviderFactoryBoundaryInterface.class, lbf.a()), (byte) 25);
        } catch (ClassNotFoundException unused) {
            gl2Var = new gl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            xob.d(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            xob.d(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            xob.d(e);
            return;
        }
        a = gl2Var;
    }
}
