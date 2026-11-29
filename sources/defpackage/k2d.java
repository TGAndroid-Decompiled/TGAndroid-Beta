package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class k2d {
    public static final m2d a;

    static {
        m2d yk2Var;
        try {
            yk2Var = new e29((WebViewProviderFactoryBoundaryInterface) pz0.a(WebViewProviderFactoryBoundaryInterface.class, h6f.a()), (byte) 21);
        } catch (ClassNotFoundException unused) {
            yk2Var = new yk2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            okb.i(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            okb.i(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            okb.i(e);
            return;
        }
        a = yk2Var;
    }
}
