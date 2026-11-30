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
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class lvb implements efc, l8, b99, g06, ed, lpa, ijb, bd9, by9, Continuation, cab, no5, NativeLifecycleLock.NativeDisposer, it7, OnCompleteListener, ztc, v1d, ac9 {
    public final byte a;
    public final Object b;

    public lvb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        int i;
        int i2;
        View fragmentView;
        kk6 kk6Var = (kk6) ((zkc) this.b);
        lr5 I0 = gl.I0(i5dVar, false);
        int i3 = I0.a;
        kk6Var.Q = i3;
        int i4 = I0.c;
        kk6Var.R = i4;
        kk6Var.P = I0.d;
        boolean a = kk6Var.H.a();
        if (a) {
            i = gl.M(44.0f);
        } else {
            i = 0;
        }
        kk6Var.H.setPadding(0, 0, 0, kk6Var.P);
        int M = gl.M(72.0f) + kk6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kk6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            kk6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = kk6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) kk6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            kk6Var.c.setLayoutParams(marginLayoutParams2);
        }
        kk6Var.I.setPadding(i3, 0, i4, kk6Var.P);
        if (a) {
            i5dVar = i5dVar.a.m(0, 0, 0, kk6Var.P);
        }
        kk6Var.j0();
        kk6Var.h0();
        SparseArray sparseArray = kk6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            xkc xkcVar = (xkc) sparseArray.valueAt(i5);
            if (xkcVar != null && (fragmentView = xkcVar.a.getFragmentView()) != null) {
                zjc.b(fragmentView, i5dVar);
            }
        }
        return i5d.b;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void a(String str) {
        s6c s6cVar = (s6c) this.b;
        s6cVar.Z1 = str;
        s6cVar.e2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        y7d y7dVar = (y7d) obj;
        y7dVar.getClass();
        l8d l8dVar = new l8d((TaskCompletionSource) obj2);
        ho hoVar = new ho(new lq2(-1, -1, 0, true), false);
        hoVar.c = false;
        f8d f8dVar = (f8d) ((j8d) y7dVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = g7d.a;
        obtain.writeStrongBinder(l8dVar);
        obtain.writeInt(1);
        ((c8d) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            f8dVar.a.transact(3, obtain, obtain2, 0);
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
            case 16:
                ((auc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, en2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((gn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void c() {
        ((bwb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final boolean e(int i, View view) {
        ((rzb) this.b).K.e(i, view);
        return true;
    }

    @Override
    public final long get() {
        bic bicVar = ((tc8) this.b).a.G2;
        if (bicVar != null) {
            return bicVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((mvb) this.b).Y((tac) obj, (View) obj2);
    }

    @Override
    public final Object j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                mu9 mu9Var = (mu9) ((ba0) obj).i;
                SQLiteDatabase a = mu9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + mu9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                hba hbaVar = (hba) obj;
                for (ta0 ta0Var : (Iterable) ((mu9) hbaVar.b).c(new eu9((byte) 3))) {
                    ((zm3) hbaVar.c).E(ta0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void k(WebView webView, qx qxVar, Uri uri, boolean z, dw5 dw5Var) {
        dw5 dw5Var2;
        m1d m1dVar = (m1d) this.b;
        if (webView == m1dVar.o && z && uri != null && m1dVar.f.equals(uri.toString()) && m1dVar.j(webView)) {
            boolean z2 = qxVar.b;
            if (!z2) {
                qxVar.b(0);
                String str = (String) qxVar.c;
                if (!m1dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (m1dVar.a) {
                        if (!m1dVar.u && m1dVar.r && m1dVar.p == dw5Var) {
                            if (str.length() - 14 > 1398112) {
                                m1dVar.h();
                                return;
                            } else {
                                m1dVar.k.execute(new ryc(m1dVar, str, (byte) 11));
                                return;
                            }
                        }
                        return;
                    }
                }
                m1dVar.i(str, dw5Var);
            } else if (z2) {
                synchronized (m1dVar.a) {
                    if (!m1dVar.u && (dw5Var2 = m1dVar.p) != null && dw5Var2 == dw5Var) {
                        qxVar.b(1);
                        byte[] bArr = (byte[]) qxVar.d;
                        Objects.requireNonNull(bArr);
                        m1dVar.k.execute(new ryc(m1dVar, bArr, (byte) 12));
                    }
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        gfc gfcVar = ((tac) this.b).D;
        if (gfcVar != null) {
            gfcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void m(long j, b08 b08Var) {
        fyd.b(j, b08Var, ((z1a) this.b).c);
    }

    public final InputStream o(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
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
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                zkd.b((Intent) obj);
                return;
            case 26:
                ((a6d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void p(int i) {
        sec secVar = (sec) this.b;
        if (secVar.h == null && !secVar.f.e()) {
            secVar.w.f.e(false, true);
        }
        secVar.f();
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        sic sicVar;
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
            case 12:
                tic ticVar = (tic) obj;
                ImageReceiver imageReceiver2 = ticVar.R;
                if (z) {
                    if (ticVar.O != null || ticVar.e0 != null) {
                        int M = gl.M(150.0f);
                        ne8 ne8Var = ticVar.O;
                        if (ne8Var != null) {
                            ArrayList arrayList = ne8Var.w;
                            int indexOf = arrayList.indexOf(ne8Var.b((int) ticVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = ne8Var.getVideoDuration() / 1000;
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
                            ne8 ne8Var2 = ticVar.O;
                            int i5 = (int) ticVar.P;
                            int videoDuration2 = ne8Var2.getVideoDuration() / 1000;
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
                            ticVar.S = (int) ((min % 5) * q);
                            ticVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            ticVar.U = i;
                            i2 = (int) o;
                            ticVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < ticVar.e0.size()) {
                                    sicVar = (sic) ticVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = sicVar.a;
                                    }
                                    if (i6 == ticVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((sic) ticVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = ticVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    sicVar = null;
                                }
                            }
                            if (sicVar != null) {
                                ticVar.S = sicVar.b;
                                ticVar.T = sicVar.c;
                                i = ticVar.c0;
                                ticVar.U = i;
                                i2 = ticVar.d0;
                                ticVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        ticVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = ticVar.getLayoutParams();
                        if (ticVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            ticVar.setVisibility(0);
                            ticVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((svc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((dac) obj).a.I0(true);
                return;
            default:
                ((cwc) obj).b0();
                return;
        }
    }

    @Override
    public final void z(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void n() {
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
