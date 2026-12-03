package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class t5d {
    public static final v5d a;

    static {
        v5d gl2Var;
        try {
            gl2Var = new u59((WebViewProviderFactoryBoundaryInterface) nz0.a(WebViewProviderFactoryBoundaryInterface.class, t9f.a()), (byte) 20);
        } catch (ClassNotFoundException unused) {
            gl2Var = new gl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            jnb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            jnb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            jnb.h(e);
            return;
        }
        a = gl2Var;
    }
}
