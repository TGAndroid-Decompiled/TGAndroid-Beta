package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class qkd {
    public static final skd a;

    static {
        zzb zzbVar;
        try {
            zzbVar = new zzb((WebViewProviderFactoryBoundaryInterface) m01.a(WebViewProviderFactoryBoundaryInterface.class, gpf.a()), (byte) 6);
        } catch (ClassNotFoundException unused) {
            zzbVar = new Object();
        } catch (IllegalAccessException e) {
            e = e;
            nhc.n(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            nhc.n(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            nhc.n(e);
            return;
        }
        a = zzbVar;
    }
}
