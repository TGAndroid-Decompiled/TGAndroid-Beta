package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class l6f {
    public static final n6f a;

    static {
        tee teeVar;
        try {
            teeVar = new tee((WebViewProviderFactoryBoundaryInterface) g11.a(WebViewProviderFactoryBoundaryInterface.class, ibh.a()), (byte) 2);
        } catch (ClassNotFoundException unused) {
            teeVar = new Object();
        } catch (IllegalAccessException e) {
            e = e;
            zwd.j(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            zwd.j(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            zwd.j(e);
            return;
        }
        a = teeVar;
    }
}
