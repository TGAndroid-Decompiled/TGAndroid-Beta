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
public final class t0c implements m8, jd9, l36, nd, dua, bob, ih9, i2a, Continuation, web, qr5, NativeLifecycleLock.NativeDisposer, ux7, OnCompleteListener, bzc, e7d, hg9 {
    public final byte a;
    public final Object b;

    public t0c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        int i;
        int i2;
        View fragmentView;
        qn6 qn6Var = (qn6) ((ypc) this.b);
        nu5 I0 = pl.I0(tadVar, false);
        int i3 = I0.a;
        qn6Var.Q = i3;
        int i4 = I0.c;
        qn6Var.R = i4;
        qn6Var.P = I0.d;
        boolean a = qn6Var.H.a();
        if (a) {
            i = pl.M(44.0f);
        } else {
            i = 0;
        }
        qn6Var.H.setPadding(0, 0, 0, qn6Var.P);
        int M = pl.M(72.0f) + qn6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qn6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            qn6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = qn6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            qn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        qn6Var.I.setPadding(i3, 0, i4, qn6Var.P);
        if (a) {
            tadVar = tadVar.a.m(0, 0, 0, qn6Var.P);
        }
        qn6Var.l0();
        qn6Var.j0();
        SparseArray sparseArray = qn6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            wpc wpcVar = (wpc) sparseArray.valueAt(i5);
            if (wpcVar != null && (fragmentView = wpcVar.a.getFragmentView()) != null) {
                zoc.b(fragmentView, tadVar);
            }
        }
        return tad.b;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        nbc nbcVar = (nbc) this.b;
        nbcVar.V1 = str;
        nbcVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hdd hddVar = (hdd) obj;
        hddVar.getClass();
        udd uddVar = new udd((TaskCompletionSource) obj2);
        vo voVar = new vo(new tr2(-1, -1, 0, true), false);
        voVar.c = false;
        odd oddVar = (odd) ((sdd) hddVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = pcd.a;
        obtain.writeStrongBinder(uddVar);
        obtain.writeInt(1);
        ((ldd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        voVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            oddVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((y0c) this.b).e();
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        tnc tncVar;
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
                unc uncVar = (unc) obj;
                ImageReceiver imageReceiver2 = uncVar.R;
                if (z) {
                    if (uncVar.O != null || uncVar.e0 != null) {
                        int M = pl.M(150.0f);
                        xi8 xi8Var = uncVar.O;
                        if (xi8Var != null) {
                            ArrayList arrayList = xi8Var.w;
                            int indexOf = arrayList.indexOf(xi8Var.b((int) uncVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = xi8Var.getVideoDuration() / 1000;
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
                            xi8 xi8Var2 = uncVar.O;
                            int i5 = (int) uncVar.P;
                            int videoDuration2 = xi8Var2.getVideoDuration() / 1000;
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
                            uncVar.S = (int) ((min % 5) * q);
                            uncVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            uncVar.U = i;
                            i2 = (int) o;
                            uncVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < uncVar.e0.size()) {
                                    tncVar = (tnc) uncVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = tncVar.a;
                                    }
                                    if (i6 == uncVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((tnc) uncVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = uncVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    tncVar = null;
                                }
                            }
                            if (tncVar != null) {
                                uncVar.S = tncVar.b;
                                uncVar.T = tncVar.c;
                                i = uncVar.c0;
                                uncVar.U = i;
                                i2 = uncVar.d0;
                                uncVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        uncVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = uncVar.getLayoutParams();
                        if (uncVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            uncVar.setVisibility(0);
                            uncVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((s0d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((o4c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void d(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((czc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, mo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((un) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final long get() {
        bnc bncVar = ((dh8) this.b).a.G2;
        if (bncVar != null) {
            return bncVar.S();
        }
        return 0L;
    }

    @Override
    public final Object i() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                uy9 uy9Var = (uy9) ((za0) obj).i;
                SQLiteDatabase a = uy9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + uy9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                ofa ofaVar = (ofa) obj;
                for (rb0 rb0Var : (Iterable) ((uy9) ofaVar.b).c(new zv9((byte) 18))) {
                    ((oo3) ofaVar.c).E(rb0Var, 1, false);
                }
                return null;
        }
    }

    public final InputStream j(String str) {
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
    public final void k(WebView webView, ey eyVar, Uri uri, boolean z, kz5 kz5Var) {
        kz5 kz5Var2;
        w6d w6dVar = (w6d) this.b;
        if (webView == w6dVar.o && z && uri != null && w6dVar.f.equals(uri.toString()) && w6dVar.j(webView)) {
            boolean z2 = eyVar.b;
            if (!z2) {
                eyVar.b(0);
                String str = (String) eyVar.c;
                if (!w6dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (w6dVar.a) {
                        if (!w6dVar.u && w6dVar.r && w6dVar.p == kz5Var) {
                            if (str.length() - 14 > 1398112) {
                                w6dVar.h();
                                return;
                            } else {
                                w6dVar.k.execute(new ixc(w6dVar, str, (byte) 24));
                                return;
                            }
                        }
                        return;
                    }
                }
                w6dVar.i(str, kz5Var);
            } else if (z2) {
                synchronized (w6dVar.a) {
                    if (!w6dVar.u && (kz5Var2 = w6dVar.p) != null && kz5Var2 == kz5Var) {
                        eyVar.b(1);
                        byte[] bArr = (byte[]) eyVar.d;
                        Objects.requireNonNull(bArr);
                        w6dVar.k.execute(new ixc(w6dVar, bArr, (byte) 25));
                    }
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        fkc fkcVar = ((rfc) this.b).D;
        if (fkcVar != null) {
            fkcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((bfc) obj).a.J0(true);
                return;
            default:
                ((c1d) obj).d0();
                return;
        }
    }

    @Override
    public final void o(int i) {
        rjc rjcVar = (rjc) this.b;
        if (rjcVar.h == null && !rjcVar.f.e()) {
            rjcVar.w.f.e(false, true);
        }
        rjcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                pqd.b((Intent) obj);
                return;
            case 25:
                ((kbd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void q(long j, l48 l48Var) {
        v3e.b(j, l48Var, ((h6a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
