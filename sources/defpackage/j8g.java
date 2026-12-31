package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class j8g {
    public static final l8g a;

    static {
        l8g bj5Var;
        try {
            bj5Var = new ina((WebViewProviderFactoryBoundaryInterface) uz0.a(WebViewProviderFactoryBoundaryInterface.class, yei.a()), (byte) 12);
        } catch (ClassNotFoundException unused) {
            bj5Var = new bj5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            une.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            une.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            une.c(e);
            return;
        }
        a = bj5Var;
    }
}
