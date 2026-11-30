package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class a2d {
    public static final c2d a;

    static {
        c2d zj2Var;
        try {
            zj2Var = new t29((WebViewProviderFactoryBoundaryInterface) qy0.a(WebViewProviderFactoryBoundaryInterface.class, v5f.a()), (byte) 20);
        } catch (ClassNotFoundException unused) {
            zj2Var = new zj2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            wtb.m(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            wtb.m(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            wtb.m(e);
            return;
        }
        a = zj2Var;
    }
}
