package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class b8d {
    public static final d8d a;

    static {
        d8d pl2Var;
        try {
            pl2Var = new fu8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, ecf.a()), (byte) 25);
        } catch (ClassNotFoundException unused) {
            pl2Var = new pl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            xpb.f(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            xpb.f(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            xpb.f(e);
            return;
        }
        a = pl2Var;
    }
}
