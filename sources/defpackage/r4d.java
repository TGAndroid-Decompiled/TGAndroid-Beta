package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class r4d {
    public static final t4d a;

    static {
        t4d tk2Var;
        try {
            tk2Var = new nu8((WebViewProviderFactoryBoundaryInterface) bz0.a(WebViewProviderFactoryBoundaryInterface.class, q8f.a()), (byte) 23);
        } catch (ClassNotFoundException unused) {
            tk2Var = new tk2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            nmb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            nmb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            nmb.h(e);
            return;
        }
        a = tk2Var;
    }
}
