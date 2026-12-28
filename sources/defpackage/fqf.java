package defpackage;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.webkit.WebView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
public final class fqf implements du5, re, rwf, OnCompleteListener, xob, xh9 {
    public final byte a;
    public final Object b;

    public fqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((gqf) this.b).d0.h0();
    }

    @Override
    public final void a(WebView webView, cz czVar, Uri uri, boolean z, f26 f26Var) {
        f26 f26Var2;
        iwf iwfVar = (iwf) this.b;
        if (webView == iwfVar.o && z && uri != null && iwfVar.f.equals(uri.toString()) && iwfVar.j(webView)) {
            boolean z2 = czVar.b;
            if (!z2) {
                czVar.a(0);
                String str = (String) czVar.c;
                if (!iwfVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (iwfVar.a) {
                        if (!iwfVar.u && iwfVar.r && iwfVar.p == f26Var) {
                            if (str.length() - 14 > 1398112) {
                                iwfVar.h();
                                return;
                            } else {
                                iwfVar.k.execute(new gvf(iwfVar, str, (byte) 4));
                                return;
                            }
                        }
                        return;
                    }
                }
                iwfVar.i(str, f26Var);
            } else if (z2) {
                synchronized (iwfVar.a) {
                    if (!iwfVar.u && (f26Var2 = iwfVar.p) != null && f26Var2 == f26Var) {
                        czVar.a(1);
                        byte[] bArr = (byte[]) czVar.d;
                        Objects.requireNonNull(bArr);
                        iwfVar.k.execute(new gvf(iwfVar, bArr, (byte) 5));
                    }
                }
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        u2g u2gVar = (u2g) obj;
        u2gVar.getClass();
        h3g h3gVar = new h3g((TaskCompletionSource) obj2);
        up upVar = new up(new yr2(-1, -1, 0, true), false);
        upVar.c = false;
        b3g b3gVar = (b3g) ((f3g) u2gVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = c2g.a;
        obtain.writeStrongBinder(h3gVar);
        obtain.writeInt(1);
        ((y2g) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        upVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            b3gVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public final InputStream b(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override
    public final Object h() {
        ewf ewfVar = (ewf) this.b;
        for (vc0 vc0Var : (Iterable) ((h0a) ewfVar.c).d(new dm9((byte) 23))) {
            ((bl2) ewfVar.d).I(vc0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((w0g) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        ((sqf) this.b).l0();
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
