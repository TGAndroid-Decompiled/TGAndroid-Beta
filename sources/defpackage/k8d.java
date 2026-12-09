package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class k8d {
    public static final m8d a;

    static {
        m8d pl2Var;
        try {
            pl2Var = new n19((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, mcf.a()), (byte) 23);
        } catch (ClassNotFoundException unused) {
            pl2Var = new pl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            bqb.f(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            bqb.f(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            bqb.f(e);
            return;
        }
        a = pl2Var;
    }
}
