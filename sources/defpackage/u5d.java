package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class u5d {
    public static final w5d a;

    static {
        w5d hl2Var;
        try {
            hl2Var = new v59((WebViewProviderFactoryBoundaryInterface) oz0.a(WebViewProviderFactoryBoundaryInterface.class, t9f.a()), (byte) 20);
        } catch (ClassNotFoundException unused) {
            hl2Var = new hl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            knb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            knb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            knb.h(e);
            return;
        }
        a = hl2Var;
    }
}
