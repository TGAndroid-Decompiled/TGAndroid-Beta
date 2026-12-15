package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class had {
    public static final jad a;

    static {
        jad bm2Var;
        try {
            bm2Var = new jv8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, jef.a()), (byte) 27);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            trb.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            trb.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            trb.c(e);
            return;
        }
        a = bm2Var;
    }
}
