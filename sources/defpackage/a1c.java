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
public final class a1c implements n8, sd9, q36, td, mua, job, th9, t2a, Continuation, ffb, xr5, NativeLifecycleLock.NativeDisposer, by7, OnCompleteListener, izc, l7d, rg9 {
    public final byte a;
    public final Object b;

    public a1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final void a(String str) {
        tbc tbcVar = (tbc) this.b;
        tbcVar.V1 = str;
        tbcVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ndd nddVar = (ndd) obj;
        nddVar.getClass();
        aed aedVar = new aed((TaskCompletionSource) obj2);
        ap apVar = new ap(new xr2(-1, -1, 0, true), false);
        apVar.c = false;
        udd uddVar = (udd) ((ydd) nddVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = vcd.a;
        obtain.writeStrongBinder(aedVar);
        obtain.writeInt(1);
        ((rdd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        apVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            uddVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((f1c) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((jzc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, qo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((zn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ((v4c) this.b).K.d(i, view);
        return true;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final Object f() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                fz9 fz9Var = (fz9) ((eb0) obj).i;
                SQLiteDatabase a = fz9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + fz9Var.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                zfa zfaVar = (zfa) obj;
                for (wb0 wb0Var : (Iterable) ((fz9) zfaVar.b).c(new kw9((byte) 17))) {
                    ((uo3) zfaVar.c).E(wb0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final long get() {
        inc incVar = ((kh8) this.b).a.G2;
        if (incVar != null) {
            return incVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(WebView webView, jy jyVar, Uri uri, boolean z, pz5 pz5Var) {
        pz5 pz5Var2;
        d7d d7dVar = (d7d) this.b;
        if (webView == d7dVar.o && z && uri != null && d7dVar.f.equals(uri.toString()) && d7dVar.j(webView)) {
            boolean z2 = jyVar.b;
            if (!z2) {
                jyVar.b(0);
                String str = (String) jyVar.c;
                if (!d7dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (d7dVar.a) {
                        if (!d7dVar.u && d7dVar.r && d7dVar.p == pz5Var) {
                            if (str.length() - 14 > 1398112) {
                                d7dVar.h();
                                return;
                            } else {
                                d7dVar.k.execute(new pxc(d7dVar, str, (byte) 24));
                                return;
                            }
                        }
                        return;
                    }
                }
                d7dVar.i(str, pz5Var);
            } else if (z2) {
                synchronized (d7dVar.a) {
                    if (!d7dVar.u && (pz5Var2 = d7dVar.p) != null && pz5Var2 == pz5Var) {
                        jyVar.b(1);
                        byte[] bArr = (byte[]) jyVar.d;
                        Objects.requireNonNull(bArr);
                        d7dVar.k.execute(new pxc(d7dVar, bArr, (byte) 25));
                    }
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        mkc mkcVar = ((yfc) this.b).D;
        if (mkcVar != null) {
            mkcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream l(String str) {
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
    public final void m(long j, r48 r48Var) {
        a4e.b(j, r48Var, ((r6a) this.b).c);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                tqd.b((Intent) obj);
                return;
            case 25:
                ((qbd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void p(int i) {
        yjc yjcVar = (yjc) this.b;
        if (yjcVar.h == null && !yjcVar.f.e()) {
            yjcVar.w.f.e(false, true);
        }
        yjcVar.f();
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((ifc) obj).a.J0(true);
                return;
            default:
                ((j1d) obj).d0();
                return;
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        int i;
        int i2;
        View fragmentView;
        wn6 wn6Var = (wn6) ((fqc) this.b);
        uu5 I0 = ul.I0(zadVar, false);
        int i3 = I0.a;
        wn6Var.Q = i3;
        int i4 = I0.c;
        wn6Var.R = i4;
        wn6Var.P = I0.d;
        boolean a = wn6Var.H.a();
        if (a) {
            i = ul.M(44.0f);
        } else {
            i = 0;
        }
        wn6Var.H.setPadding(0, 0, 0, wn6Var.P);
        int M = ul.M(72.0f) + wn6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wn6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            wn6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = wn6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) wn6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            wn6Var.c.setLayoutParams(marginLayoutParams2);
        }
        wn6Var.I.setPadding(i3, 0, i4, wn6Var.P);
        if (a) {
            zadVar = zadVar.a.m(0, 0, 0, wn6Var.P);
        }
        wn6Var.l0();
        wn6Var.j0();
        SparseArray sparseArray = wn6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            dqc dqcVar = (dqc) sparseArray.valueAt(i5);
            if (dqcVar != null && (fragmentView = dqcVar.a.getFragmentView()) != null) {
                gpc.b(fragmentView, zadVar);
            }
        }
        return zad.b;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        aoc aocVar;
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
                boc bocVar = (boc) obj;
                ImageReceiver imageReceiver2 = bocVar.R;
                if (z) {
                    if (bocVar.O != null || bocVar.e0 != null) {
                        int M = ul.M(150.0f);
                        fj8 fj8Var = bocVar.O;
                        if (fj8Var != null) {
                            ArrayList arrayList = fj8Var.w;
                            int indexOf = arrayList.indexOf(fj8Var.b((int) bocVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = fj8Var.getVideoDuration() / 1000;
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
                            fj8 fj8Var2 = bocVar.O;
                            int i5 = (int) bocVar.P;
                            int videoDuration2 = fj8Var2.getVideoDuration() / 1000;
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
                            bocVar.S = (int) ((min % 5) * q);
                            bocVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            bocVar.U = i;
                            i2 = (int) o;
                            bocVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < bocVar.e0.size()) {
                                    aocVar = (aoc) bocVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = aocVar.a;
                                    }
                                    if (i6 == bocVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((aoc) bocVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = bocVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    aocVar = null;
                                }
                            }
                            if (aocVar != null) {
                                bocVar.S = aocVar.b;
                                bocVar.T = aocVar.c;
                                i = bocVar.c0;
                                bocVar.U = i;
                                i2 = bocVar.d0;
                                bocVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        bocVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = bocVar.getLayoutParams();
                        if (bocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            bocVar.setVisibility(0);
                            bocVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((z0d) obj).d0.h0();
                return;
        }
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }

    @Override
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
