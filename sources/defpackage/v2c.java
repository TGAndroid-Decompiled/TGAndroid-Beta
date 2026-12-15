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
public final class v2c implements omc, n8, qf9, p56, vd, lwa, mqb, pj9, l4a, Continuation, hhb, vt5, NativeLifecycleLock.NativeDisposer, sz7, OnCompleteListener, k1d, r9d, oi9 {
    public final byte a;
    public final Object b;

    public v2c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final ro6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void a(String str) {
        aec aecVar = (aec) this.b;
        aecVar.V1 = str;
        aecVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        rfd rfdVar = (rfd) obj;
        rfdVar.getClass();
        egd egdVar = new egd((TaskCompletionSource) obj2);
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        yfd yfdVar = (yfd) ((cgd) rfdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = zed.a;
        obtain.writeStrongBinder(egdVar);
        obtain.writeInt(1);
        ((vfd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            yfdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((l3c) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        ((c7c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((l1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((io) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final long get() {
        mpc mpcVar = ((hj8) this.b).a.G2;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, n16 n16Var) {
        n16 n16Var2;
        j9d j9dVar = (j9d) this.b;
        if (webView == j9dVar.o && z && uri != null && j9dVar.f.equals(uri.toString()) && j9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (!z2) {
                oyVar.b(0);
                String str = (String) oyVar.c;
                if (!j9dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (j9dVar.a) {
                        if (!j9dVar.u && j9dVar.r && j9dVar.p == n16Var) {
                            if (str.length() - 14 > 1398112) {
                                j9dVar.h();
                                return;
                            } else {
                                j9dVar.k.execute(new i8d(j9dVar, str, (byte) 4));
                                return;
                            }
                        }
                        return;
                    }
                }
                j9dVar.i(str, n16Var);
            } else if (z2) {
                synchronized (j9dVar.a) {
                    if (!j9dVar.u && (n16Var2 = j9dVar.p) != null && n16Var2 == n16Var) {
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        j9dVar.k.execute(new i8d(j9dVar, bArr, (byte) 5));
                    }
                }
            }
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((w2c) this.b).b0((zhc) obj, (View) obj2);
    }

    @Override
    public final void k(int i) {
        qmc qmcVar = ((zhc) this.b).D;
        if (qmcVar != null) {
            qmcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream l(String str) {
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
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                x0a x0aVar = (x0a) ((kb0) obj).i;
                SQLiteDatabase a = x0aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + x0aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                f9d f9dVar = (f9d) obj;
                for (cc0 cc0Var : (Iterable) ((x0a) f9dVar.b).c(new dy9((byte) 18))) {
                    ((jp3) f9dVar.c).C(cc0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((khc) obj).a.F0(true);
                return;
            default:
                ((n3d) obj).e0();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                xsd.b((Intent) obj);
                return;
            case 26:
                ((udd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        int i;
        int i2;
        View fragmentView;
        wp6 wp6Var = (wp6) ((isc) this.b);
        sw5 I0 = bm.I0(eddVar, false);
        int i3 = I0.a;
        wp6Var.Q = i3;
        int i4 = I0.c;
        wp6Var.R = i4;
        wp6Var.P = I0.d;
        boolean a = wp6Var.H.a();
        if (a) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        wp6Var.H.setPadding(0, 0, 0, wp6Var.P);
        int M = bm.M(72.0f) + wp6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            wp6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = wp6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) wp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            wp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        wp6Var.I.setPadding(i3, 0, i4, wp6Var.P);
        if (a) {
            eddVar = eddVar.a.m(0, 0, 0, wp6Var.P);
        }
        wp6Var.m0();
        wp6Var.k0();
        SparseArray sparseArray = wp6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            gsc gscVar = (gsc) sparseArray.valueAt(i5);
            if (gscVar != null && (fragmentView = gscVar.a.getFragmentView()) != null) {
                jrc.b(fragmentView, eddVar);
            }
        }
        return edd.b;
    }

    @Override
    public final void s(int i) {
        bmc bmcVar = (bmc) this.b;
        if (bmcVar.h == null && !bmcVar.f.e()) {
            bmcVar.w.f.e(false, true);
        }
        bmcVar.f();
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        dqc dqcVar;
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
                eqc eqcVar = (eqc) obj;
                ImageReceiver imageReceiver2 = eqcVar.R;
                if (z) {
                    if (eqcVar.O != null || eqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        cl8 cl8Var = eqcVar.O;
                        if (cl8Var != null) {
                            ArrayList arrayList = cl8Var.w;
                            int indexOf = arrayList.indexOf(cl8Var.b((int) eqcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = cl8Var.getVideoDuration() / 1000;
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
                            cl8 cl8Var2 = eqcVar.O;
                            int i5 = (int) eqcVar.P;
                            int videoDuration2 = cl8Var2.getVideoDuration() / 1000;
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
                            eqcVar.S = (int) ((min % 5) * q);
                            eqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            eqcVar.U = i;
                            i2 = (int) o;
                            eqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < eqcVar.e0.size()) {
                                    dqcVar = (dqc) eqcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = dqcVar.a;
                                    }
                                    if (i6 == eqcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((dqc) eqcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = eqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    dqcVar = null;
                                }
                            }
                            if (dqcVar != null) {
                                eqcVar.S = dqcVar.b;
                                eqcVar.T = dqcVar.c;
                                i = eqcVar.c0;
                                eqcVar.U = i;
                                i2 = eqcVar.d0;
                                eqcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        eqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = eqcVar.getLayoutParams();
                        if (eqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            eqcVar.setVisibility(0);
                            eqcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((d3d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final ro6 u1() {
        return null;
    }

    @Override
    public final void v(long j, p68 p68Var) {
        e6e.b(j, p68Var, ((j8a) this.b).c);
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
