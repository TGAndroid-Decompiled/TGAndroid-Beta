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
public final class red implements ued, b06, we, and, OnCompleteListener, c1c, ir9 {
    public final byte a;
    public final Object b;

    public red(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, f86 f86Var) {
        f86 f86Var2;
        smd smdVar = (smd) this.b;
        if (webView == smdVar.o && z && uri != null && smdVar.f.equals(uri.toString()) && smdVar.j(webView)) {
            boolean z2 = tzVar.b;
            if (!z2) {
                tzVar.a(0);
                String str = (String) tzVar.c;
                if (!smdVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (smdVar.a) {
                        if (!smdVar.u && smdVar.r && smdVar.p == f86Var) {
                            if (str.length() - 14 > 1398112) {
                                smdVar.h();
                                return;
                            } else {
                                smdVar.k.execute(new ykd(smdVar, str, (byte) 7));
                                return;
                            }
                        }
                        return;
                    }
                }
                smdVar.i(str, f86Var);
            } else if (z2) {
                synchronized (smdVar.a) {
                    if (!smdVar.u && (f86Var2 = smdVar.p) != null && f86Var2 == f86Var) {
                        tzVar.a(1);
                        byte[] bArr = (byte[]) tzVar.d;
                        Objects.requireNonNull(bArr);
                        smdVar.k.execute(new ykd(smdVar, bArr, (byte) 8));
                    }
                }
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        etd etdVar = (etd) obj;
        etdVar.getClass();
        rtd rtdVar = new rtd((TaskCompletionSource) obj2);
        jq jqVar = new jq(new vu2(-1, -1, 0, true), false);
        jqVar.c = false;
        ltd ltdVar = (ltd) ((ptd) etdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = msd.a;
        obtain.writeStrongBinder(rtdVar);
        obtain.writeInt(1);
        ((itd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        jqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            ltdVar.a.transact(3, obtain, obtain2, 0);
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
            case 5:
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
    public final void c(float f, float f2, int i) {
        ((jp) this.b).s(f, f2, i);
    }

    @Override
    public final Object n() {
        omd omdVar = (omd) this.b;
        for (nd0 nd0Var : (Iterable) ((daa) omdVar.c).d(new ov9((byte) 23))) {
            ((b73) omdVar.d).A(nd0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((hrd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((lgd) this.b).d0.h0();
    }

    @Override
    public final void y(ef efVar, int i) {
        ((wgd) this.b).k0();
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
