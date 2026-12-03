package defpackage;

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class dzb implements l8, cc9, c36, nd, rsa, omb, dg9, b1a, Continuation, hdb, jr5, NativeLifecycleLock.NativeDisposer, lw7, OnCompleteListener, kxc, p5d, cf9 {
    public final byte a;
    public final Object b;

    public dzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final bm6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        dmc dmcVar;
        int i;
        int i2;
        double d;
        double d2;
        int i3;
        int i4;
        int ceil;
        double ceil2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                emc emcVar = (emc) obj;
                ImageReceiver imageReceiver2 = emcVar.R;
                if (z) {
                    if (emcVar.O != null || emcVar.e0 != null) {
                        int M = pl.M(150.0f);
                        qh8 qh8Var = emcVar.O;
                        if (qh8Var != null) {
                            ArrayList arrayList = qh8Var.w;
                            int indexOf = arrayList.indexOf(qh8Var.b((int) emcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = qh8Var.getVideoDuration() / 1000;
                                    z4 = true;
                                    if (videoDuration <= 100) {
                                        ceil2 = Math.ceil(videoDuration);
                                    } else if (videoDuration <= 250) {
                                        ceil2 = Math.ceil(videoDuration / 2.0f);
                                    } else if (videoDuration <= 500) {
                                        ceil2 = Math.ceil(videoDuration / 4.0f);
                                    } else if (videoDuration <= 1000) {
                                        ceil2 = Math.ceil(videoDuration / 5.0f);
                                    } else {
                                        ceil2 = Math.ceil(videoDuration / 10.0f);
                                    }
                                    i4 = Math.min(25, (((int) ceil2) - ((arrayList.size() - 1) * 25)) + 1);
                                } else {
                                    z4 = true;
                                    i4 = 25;
                                }
                            } else {
                                z4 = true;
                                i4 = 0;
                            }
                            float q = imageReceiver2.q() / Math.min(i4, 5);
                            float o = imageReceiver2.o() / ((int) Math.ceil(i4 / 5.0f));
                            qh8 qh8Var2 = emcVar.O;
                            int i5 = (int) emcVar.P;
                            int videoDuration2 = qh8Var2.getVideoDuration() / 1000;
                            if (videoDuration2 <= 100) {
                                ceil = ((int) Math.ceil(i5)) % 25;
                            } else if (videoDuration2 <= 250) {
                                ceil = ((int) Math.ceil(i5 / 2.0f)) % 25;
                            } else if (videoDuration2 <= 500) {
                                ceil = ((int) Math.ceil(i5 / 4.0f)) % 25;
                            } else if (videoDuration2 <= 1000) {
                                ceil = ((int) Math.ceil(i5 / 5.0f)) % 25;
                            } else {
                                ceil = ((int) Math.ceil(i5 / 10.0f)) % 25;
                            }
                            int min = Math.min(ceil, i4 - 1);
                            emcVar.S = (int) ((min % 5) * q);
                            emcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            emcVar.U = i;
                            i2 = (int) o;
                            emcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < emcVar.e0.size()) {
                                    dmcVar = (dmc) emcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = dmcVar.a;
                                    }
                                    if (i6 == emcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((dmc) emcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = emcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    dmcVar = null;
                                }
                            }
                            if (dmcVar != null) {
                                emcVar.S = dmcVar.b;
                                emcVar.T = dmcVar.c;
                                i = emcVar.c0;
                                emcVar.U = i;
                                i2 = emcVar.d0;
                                emcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        emcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = emcVar.getLayoutParams();
                        if (emcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            emcVar.setVisibility(0);
                            emcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((dzc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        z9c z9cVar = (z9c) this.b;
        z9cVar.V1 = str;
        z9cVar.a2.O(true);
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sbd sbdVar = (sbd) obj;
        sbdVar.getClass();
        fcd fcdVar = new fcd((TaskCompletionSource) obj2);
        vo voVar = new vo(new tr2(-1, -1, 0, true), false);
        voVar.c = false;
        zbd zbdVar = (zbd) ((dcd) sbdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = abd.a;
        obtain.writeStrongBinder(fcdVar);
        obtain.writeInt(1);
        ((wbd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        voVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            zbdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((lxc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, mo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((un) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((a3c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d() {
        ((izb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final long get() {
        mlc mlcVar = ((vf8) this.b).a.G2;
        if (mlcVar != null) {
            return mlcVar.S();
        }
        return 0L;
    }

    public final InputStream i(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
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
    public final void j(WebView webView, ey eyVar, Uri uri, boolean z, az5 az5Var) {
        az5 az5Var2;
        h5d h5dVar = (h5d) this.b;
        if (webView == h5dVar.o && z && uri != null && h5dVar.f.equals(uri.toString()) && h5dVar.j(webView)) {
            boolean z2 = eyVar.b;
            if (!z2) {
                eyVar.b(0);
                String str = (String) eyVar.c;
                if (!h5dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (h5dVar.a) {
                        if (!h5dVar.u && h5dVar.r && h5dVar.p == az5Var) {
                            if (str.length() - 14 > 1398112) {
                                h5dVar.h();
                                return;
                            } else {
                                h5dVar.k.execute(new qzc(h5dVar, str, (byte) 13));
                                return;
                            }
                        }
                        return;
                    }
                }
                h5dVar.i(str, az5Var);
            } else if (z2) {
                synchronized (h5dVar.a) {
                    if (!h5dVar.u && (az5Var2 = h5dVar.p) != null && az5Var2 == az5Var) {
                        eyVar.b(1);
                        byte[] bArr = (byte[]) eyVar.d;
                        Objects.requireNonNull(bArr);
                        h5dVar.k.execute(new qzc(h5dVar, bArr, (byte) 14));
                    }
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        qic qicVar = ((cec) this.b).D;
        if (qicVar != null) {
            qicVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                nx9 nx9Var = (nx9) ((za0) obj).i;
                SQLiteDatabase a = nx9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + nx9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                hea heaVar = (hea) obj;
                for (rb0 rb0Var : (Iterable) ((nx9) heaVar.b).c(new dx9((byte) 13))) {
                    ((oo3) heaVar.c).F(rb0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((mdc) obj).a.J0(true);
                return;
            default:
                ((nzc) obj).d0();
                return;
        }
    }

    @Override
    public final void o(int i) {
        cic cicVar = (cic) this.b;
        if (cicVar.h == null && !cicVar.f.e()) {
            cicVar.w.f.e(false, true);
        }
        cicVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                zod.b((Intent) obj);
                return;
            case 25:
                ((v9d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i;
        int i2;
        View fragmentView;
        gn6 gn6Var = (gn6) ((joc) this.b);
        gu5 I0 = pl.I0(d9dVar, false);
        int i3 = I0.a;
        gn6Var.Q = i3;
        int i4 = I0.c;
        gn6Var.R = i4;
        gn6Var.P = I0.d;
        boolean a = gn6Var.H.a();
        if (a) {
            i = pl.M(44.0f);
        } else {
            i = 0;
        }
        gn6Var.H.setPadding(0, 0, 0, gn6Var.P);
        int M = pl.M(72.0f) + gn6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gn6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            gn6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = gn6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) gn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            gn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        gn6Var.I.setPadding(i3, 0, i4, gn6Var.P);
        if (a) {
            d9dVar = d9dVar.a.m(0, 0, 0, gn6Var.P);
        }
        gn6Var.l0();
        gn6Var.j0();
        SparseArray sparseArray = gn6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            hoc hocVar = (hoc) sparseArray.valueAt(i5);
            if (hocVar != null && (fragmentView = hocVar.a.getFragmentView()) != null) {
                knc.b(fragmentView, d9dVar);
            }
        }
        return d9d.b;
    }

    @Override
    public final void q(long j, d38 d38Var) {
        f2e.b(j, d38Var, ((z4a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
