package defpackage;

import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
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
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class nhf implements NativeLifecycleLock.NativeDisposer, t18, OnCompleteListener, hsf, fu5, re, l0g, frb, pj9 {
    public final byte a;
    public final Object b;

    public nhf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((ztf) this.b).d0.h0();
    }

    @Override
    public final void a(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((isf) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, so2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((uo) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        o6g o6gVar = (o6g) obj;
        o6gVar.getClass();
        b7g b7gVar = new b7g((TaskCompletionSource) obj2);
        up upVar = new up(new zr2(-1, -1, 0, true), false);
        upVar.c = false;
        v6g v6gVar = (v6g) ((z6g) o6gVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = w5g.a;
        obtain.writeStrongBinder(b7gVar);
        obtain.writeInt(1);
        ((s6g) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        upVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            v6gVar.a.transact(3, obtain, obtain2, 0);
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
            case 9:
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
    public final void d(WebView webView, cz czVar, Uri uri, boolean z, g26 g26Var) {
        g26 g26Var2;
        d0g d0gVar = (d0g) this.b;
        if (webView == d0gVar.o && z && uri != null && d0gVar.f.equals(uri.toString()) && d0gVar.j(webView)) {
            boolean z2 = czVar.b;
            if (!z2) {
                czVar.a(0);
                String str = (String) czVar.c;
                if (!d0gVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (d0gVar.a) {
                        if (!d0gVar.u && d0gVar.r && d0gVar.p == g26Var) {
                            if (str.length() - 14 > 1398112) {
                                d0gVar.h();
                                return;
                            } else {
                                d0gVar.k.execute(new jxf(d0gVar, str, (byte) 11));
                                return;
                            }
                        }
                        return;
                    }
                }
                d0gVar.i(str, g26Var);
            } else if (z2) {
                synchronized (d0gVar.a) {
                    if (!d0gVar.u && (g26Var2 = d0gVar.p) != null && g26Var2 == g26Var) {
                        czVar.a(1);
                        byte[] bArr = (byte[]) czVar.d;
                        Objects.requireNonNull(bArr);
                        d0gVar.k.execute(new jxf(d0gVar, bArr, (byte) 12));
                    }
                }
            }
        }
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final Object h() {
        zzf zzfVar = (zzf) this.b;
        for (vc0 vc0Var : (Iterable) ((a2a) zzfVar.c).d(new yu9((byte) 22))) {
            ((cl2) zzfVar.d).I(vc0Var, 1, false);
        }
        return null;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                qjg.b((Intent) obj);
                return;
            case 13:
                ((r4g) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        ((luf) this.b).l0();
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        int i;
        int i2;
        View fragmentView;
        yq6 yq6Var = (yq6) ((djf) this.b);
        ex5 J0 = nm.J0(b4gVar, false);
        int i3 = J0.a;
        yq6Var.T = i3;
        int i4 = J0.c;
        yq6Var.U = i4;
        yq6Var.S = J0.d;
        boolean a = yq6Var.K.a();
        if (a) {
            i = nm.M(44.0f);
        } else {
            i = 0;
        }
        yq6Var.K.setPadding(0, 0, 0, yq6Var.S);
        int M = nm.M(72.0f) + yq6Var.S + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yq6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            yq6Var.O.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = yq6Var.S + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) yq6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            yq6Var.c.setLayoutParams(marginLayoutParams2);
        }
        yq6Var.L.setPadding(i3, 0, i4, yq6Var.S);
        if (a) {
            b4gVar = b4gVar.a.m(0, 0, 0, yq6Var.S);
        }
        yq6Var.t0();
        yq6Var.r0();
        SparseArray sparseArray = yq6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            bjf bjfVar = (bjf) sparseArray.valueAt(i5);
            if (bjfVar != null && (fragmentView = bjfVar.a.getFragmentView()) != null) {
                cif.b(fragmentView, b4gVar);
            }
        }
        return b4g.b;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
