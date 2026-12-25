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
public final class bfd implements xz5, we, sld, OnCompleteListener, vzb, iq9 {
    public final byte a;
    public final Object b;

    public bfd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, c86 c86Var) {
        c86 c86Var2;
        kld kldVar = (kld) this.b;
        if (webView == kldVar.o && z && uri != null && kldVar.f.equals(uri.toString()) && kldVar.j(webView)) {
            boolean z2 = tzVar.b;
            if (!z2) {
                tzVar.a(0);
                String str = (String) tzVar.c;
                if (!kldVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (kldVar.a) {
                        if (!kldVar.u && kldVar.r && kldVar.p == c86Var) {
                            if (str.length() - 14 > 1398112) {
                                kldVar.h();
                                return;
                            } else {
                                kldVar.k.execute(new xjd(kldVar, str, (byte) 5));
                                return;
                            }
                        }
                        return;
                    }
                }
                kldVar.i(str, c86Var);
            } else if (z2) {
                synchronized (kldVar.a) {
                    if (!kldVar.u && (c86Var2 = kldVar.p) != null && c86Var2 == c86Var) {
                        tzVar.a(1);
                        byte[] bArr = (byte[]) tzVar.d;
                        Objects.requireNonNull(bArr);
                        kldVar.k.execute(new xjd(kldVar, bArr, (byte) 6));
                    }
                }
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        vrd vrdVar = (vrd) obj;
        vrdVar.getClass();
        isd isdVar = new isd((TaskCompletionSource) obj2);
        jq jqVar = new jq(new tu2(-1, -1, 0, true), false);
        jqVar.c = false;
        csd csdVar = (csd) ((gsd) vrdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = drd.a;
        obtain.writeStrongBinder(isdVar);
        obtain.writeInt(1);
        ((zrd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        jqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            csdVar.a.transact(3, obtain, obtain2, 0);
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
    public final Object n() {
        fld fldVar = (fld) this.b;
        for (nd0 nd0Var : (Iterable) ((d9a) fldVar.c).d(new ou9((byte) 23))) {
            ((z63) fldVar.d).A(nd0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((ypd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((cfd) this.b).d0.h0();
    }

    @Override
    public final void y(ef efVar, int i) {
        ((pfd) this.b).k0();
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
