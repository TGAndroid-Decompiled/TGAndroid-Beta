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
public final class f3c implements xmc, n8, uf9, s56, vd, pwa, xqb, tj9, p4a, Continuation, rhb, yt5, NativeLifecycleLock.NativeDisposer, wz7, OnCompleteListener, v1d, cad, si9 {
    public final byte a;
    public final Object b;

    public f3c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final uo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void a(String str) {
        jec jecVar = (jec) this.b;
        jecVar.V1 = str;
        jecVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cgd cgdVar = (cgd) obj;
        cgdVar.getClass();
        pgd pgdVar = new pgd((TaskCompletionSource) obj2);
        ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
        ipVar.c = false;
        jgd jgdVar = (jgd) ((ngd) cgdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = kfd.a;
        obtain.writeStrongBinder(pgdVar);
        obtain.writeInt(1);
        ((ggd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        ipVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            jgdVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((u3c) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        ((l7c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((w1d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, hp2.o(i, Math.round(Color.alpha(i) * 0.5f)));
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
        vpc vpcVar = ((lj8) this.b).a.G2;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, oy oyVar, Uri uri, boolean z, q16 q16Var) {
        q16 q16Var2;
        u9d u9dVar = (u9d) this.b;
        if (webView == u9dVar.o && z && uri != null && u9dVar.f.equals(uri.toString()) && u9dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (!z2) {
                oyVar.b(0);
                String str = (String) oyVar.c;
                if (!u9dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (u9dVar.a) {
                        if (!u9dVar.u && u9dVar.r && u9dVar.p == q16Var) {
                            if (str.length() - 14 > 1398112) {
                                u9dVar.h();
                                return;
                            } else {
                                u9dVar.k.execute(new j8d(u9dVar, str, (byte) 5));
                                return;
                            }
                        }
                        return;
                    }
                }
                u9dVar.i(str, q16Var);
            } else if (z2) {
                synchronized (u9dVar.a) {
                    if (!u9dVar.u && (q16Var2 = u9dVar.p) != null && q16Var2 == q16Var) {
                        oyVar.b(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        u9dVar.k.execute(new j8d(u9dVar, bArr, (byte) 6));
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
        ((g3c) this.b).b0((iic) obj, (View) obj2);
    }

    @Override
    public final void k(int i) {
        zmc zmcVar = ((iic) this.b).D;
        if (zmcVar != null) {
            zmcVar.a(Integer.valueOf(i));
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
                b1a b1aVar = (b1a) ((kb0) obj).i;
                SQLiteDatabase a = b1aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + b1aVar.b.c()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                q9d q9dVar = (q9d) obj;
                for (cc0 cc0Var : (Iterable) ((b1a) q9dVar.b).c(new hy9((byte) 18))) {
                    ((lp3) q9dVar.c).C(cc0Var, 1, false);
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
                ((thc) obj).a.F0(true);
                return;
            default:
                ((z3d) obj).e0();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                jtd.b((Intent) obj);
                return;
            case 26:
                ((fed) obj).b.trySetResult(null);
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
    public final pdd r1(View view, pdd pddVar) {
        int i;
        int i2;
        View fragmentView;
        zp6 zp6Var = (zp6) ((ssc) this.b);
        vw5 I0 = bm.I0(pddVar, false);
        int i3 = I0.a;
        zp6Var.Q = i3;
        int i4 = I0.c;
        zp6Var.R = i4;
        zp6Var.P = I0.d;
        boolean a = zp6Var.H.a();
        if (a) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        zp6Var.H.setPadding(0, 0, 0, zp6Var.P);
        int M = bm.M(72.0f) + zp6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            zp6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = zp6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) zp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            zp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        zp6Var.I.setPadding(i3, 0, i4, zp6Var.P);
        if (a) {
            pddVar = pddVar.a.m(0, 0, 0, zp6Var.P);
        }
        zp6Var.m0();
        zp6Var.k0();
        SparseArray sparseArray = zp6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            qsc qscVar = (qsc) sparseArray.valueAt(i5);
            if (qscVar != null && (fragmentView = qscVar.a.getFragmentView()) != null) {
                trc.b(fragmentView, pddVar);
            }
        }
        return pdd.b;
    }

    @Override
    public final void s(int i) {
        kmc kmcVar = (kmc) this.b;
        if (kmcVar.h == null && !kmcVar.f.e()) {
            kmcVar.w.f.e(false, true);
        }
        kmcVar.f();
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        nqc nqcVar;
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
                oqc oqcVar = (oqc) obj;
                ImageReceiver imageReceiver2 = oqcVar.R;
                if (z) {
                    if (oqcVar.O != null || oqcVar.e0 != null) {
                        int M = bm.M(150.0f);
                        gl8 gl8Var = oqcVar.O;
                        if (gl8Var != null) {
                            ArrayList arrayList = gl8Var.w;
                            int indexOf = arrayList.indexOf(gl8Var.b((int) oqcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = gl8Var.getVideoDuration() / 1000;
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
                            gl8 gl8Var2 = oqcVar.O;
                            int i5 = (int) oqcVar.P;
                            int videoDuration2 = gl8Var2.getVideoDuration() / 1000;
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
                            oqcVar.S = (int) ((min % 5) * q);
                            oqcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            oqcVar.U = i;
                            i2 = (int) o;
                            oqcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < oqcVar.e0.size()) {
                                    nqcVar = (nqc) oqcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = nqcVar.a;
                                    }
                                    if (i6 == oqcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((nqc) oqcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = oqcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    nqcVar = null;
                                }
                            }
                            if (nqcVar != null) {
                                oqcVar.S = nqcVar.b;
                                oqcVar.T = nqcVar.c;
                                i = oqcVar.c0;
                                oqcVar.U = i;
                                i2 = oqcVar.d0;
                                oqcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        oqcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = oqcVar.getLayoutParams();
                        if (oqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            oqcVar.setVisibility(0);
                            oqcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((o3d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void u(long j, t68 t68Var) {
        q6e.b(j, t68Var, ((n8a) this.b).c);
    }

    @Override
    public final uo6 u1() {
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
