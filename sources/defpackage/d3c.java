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
public final class d3c implements vmc, n8, tf9, r56, vd, owa, tqb, sj9, o4a, Continuation, ohb, xt5, NativeLifecycleLock.NativeDisposer, vz7, OnCompleteListener, t1d, aad, ri9 {
    public final byte a;
    public final Object b;

    public d3c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void a(String str) {
        hec hecVar = (hec) this.b;
        hecVar.V1 = str;
        hecVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        agd agdVar = (agd) obj;
        agdVar.getClass();
        ngd ngdVar = new ngd((TaskCompletionSource) obj2);
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        hgd hgdVar = (hgd) ((lgd) agdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = ifd.a;
        obtain.writeStrongBinder(ngdVar);
        obtain.writeInt(1);
        ((egd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            hgdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((s3c) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        ((j7c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((u1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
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
        tpc tpcVar = ((kj8) this.b).a.G2;
        if (tpcVar != null) {
            return tpcVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, p16 p16Var) {
        p16 p16Var2;
        s9d s9dVar = (s9d) this.b;
        if (webView == s9dVar.o && z && uri != null && s9dVar.f.equals(uri.toString()) && s9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (!z2) {
                oyVar.b(0);
                String str = (String) oyVar.c;
                if (!s9dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (s9dVar.a) {
                        if (!s9dVar.u && s9dVar.r && s9dVar.p == p16Var) {
                            if (str.length() - 14 > 1398112) {
                                s9dVar.h();
                                return;
                            } else {
                                s9dVar.k.execute(new r8d(s9dVar, str, (byte) 4));
                                return;
                            }
                        }
                        return;
                    }
                }
                s9dVar.i(str, p16Var);
            } else if (z2) {
                synchronized (s9dVar.a) {
                    if (!s9dVar.u && (p16Var2 = s9dVar.p) != null && p16Var2 == p16Var) {
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        s9dVar.k.execute(new r8d(s9dVar, bArr, (byte) 5));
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
        ((e3c) this.b).b0((gic) obj, (View) obj2);
    }

    @Override
    public final void k(int i) {
        xmc xmcVar = ((gic) this.b).D;
        if (xmcVar != null) {
            xmcVar.a(Integer.valueOf(i));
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
                a1a a1aVar = (a1a) ((kb0) obj).i;
                SQLiteDatabase a = a1aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + a1aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                o9d o9dVar = (o9d) obj;
                for (cc0 cc0Var : (Iterable) ((a1a) o9dVar.b).c(new gy9((byte) 18))) {
                    ((lp3) o9dVar.c).C(cc0Var, 1, false);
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
                ((rhc) obj).a.F0(true);
                return;
            default:
                ((x3d) obj).e0();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                htd.b((Intent) obj);
                return;
            case 26:
                ((ded) obj).b.trySetResult(null);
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
    public final ndd r1(View view, ndd nddVar) {
        int i;
        int i2;
        View fragmentView;
        yp6 yp6Var = (yp6) ((qsc) this.b);
        uw5 I0 = bm.I0(nddVar, false);
        int i3 = I0.a;
        yp6Var.Q = i3;
        int i4 = I0.c;
        yp6Var.R = i4;
        yp6Var.P = I0.d;
        boolean a = yp6Var.H.a();
        if (a) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        yp6Var.H.setPadding(0, 0, 0, yp6Var.P);
        int M = bm.M(72.0f) + yp6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            yp6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = yp6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) yp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            yp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        yp6Var.I.setPadding(i3, 0, i4, yp6Var.P);
        if (a) {
            nddVar = nddVar.a.m(0, 0, 0, yp6Var.P);
        }
        yp6Var.m0();
        yp6Var.k0();
        SparseArray sparseArray = yp6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            osc oscVar = (osc) sparseArray.valueAt(i5);
            if (oscVar != null && (fragmentView = oscVar.a.getFragmentView()) != null) {
                rrc.b(fragmentView, nddVar);
            }
        }
        return ndd.b;
    }

    @Override
    public final void s(int i) {
        imc imcVar = (imc) this.b;
        if (imcVar.h == null && !imcVar.f.e()) {
            imcVar.w.f.e(false, true);
        }
        imcVar.f();
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        lqc lqcVar;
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
                mqc mqcVar = (mqc) obj;
                ImageReceiver imageReceiver2 = mqcVar.R;
                if (z) {
                    if (mqcVar.O != null || mqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        fl8 fl8Var = mqcVar.O;
                        if (fl8Var != null) {
                            ArrayList arrayList = fl8Var.w;
                            int indexOf = arrayList.indexOf(fl8Var.b((int) mqcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = fl8Var.getVideoDuration() / 1000;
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
                            fl8 fl8Var2 = mqcVar.O;
                            int i5 = (int) mqcVar.P;
                            int videoDuration2 = fl8Var2.getVideoDuration() / 1000;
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
                            mqcVar.S = (int) ((min % 5) * q);
                            mqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            mqcVar.U = i;
                            i2 = (int) o;
                            mqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < mqcVar.e0.size()) {
                                    lqcVar = (lqc) mqcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = lqcVar.a;
                                    }
                                    if (i6 == mqcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((lqc) mqcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = mqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    lqcVar = null;
                                }
                            }
                            if (lqcVar != null) {
                                mqcVar.S = lqcVar.b;
                                mqcVar.T = lqcVar.c;
                                i = mqcVar.c0;
                                mqcVar.U = i;
                                i2 = mqcVar.d0;
                                mqcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        mqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = mqcVar.getLayoutParams();
                        if (mqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            mqcVar.setVisibility(0);
                            mqcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((m3d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void u(long j, s68 s68Var) {
        o6e.b(j, s68Var, ((m8a) this.b).c);
    }

    @Override
    public final to6 u1() {
        return null;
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
