package defpackage;

import android.content.Intent;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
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
public final class cyb implements ud, vkc, n8, oe9, t46, dva, bpb, ni9, f3a, Continuation, vfb, at5, NativeLifecycleLock.NativeDisposer, ty7, OnCompleteListener, szc, w7d {
    public final byte a;
    public final Object b;

    public cyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        int i;
        int i2;
        View fragmentView;
        bp6 bp6Var = (bp6) ((pqc) this.b);
        xv5 I0 = am.I0(kbdVar, false);
        int i3 = I0.a;
        bp6Var.Q = i3;
        int i4 = I0.c;
        bp6Var.R = i4;
        bp6Var.P = I0.d;
        boolean a = bp6Var.H.a();
        if (a) {
            i = am.M(44.0f);
        } else {
            i = 0;
        }
        bp6Var.H.setPadding(0, 0, 0, bp6Var.P);
        int M = am.M(72.0f) + bp6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            bp6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = bp6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) bp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            bp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        bp6Var.I.setPadding(i3, 0, i4, bp6Var.P);
        if (a) {
            kbdVar = kbdVar.a.m(0, 0, 0, bp6Var.P);
        }
        bp6Var.m0();
        bp6Var.k0();
        SparseArray sparseArray = bp6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            nqc nqcVar = (nqc) sparseArray.valueAt(i5);
            if (nqcVar != null && (fragmentView = nqcVar.a.getFragmentView()) != null) {
                qpc.b(fragmentView, kbdVar);
            }
        }
        return kbd.b;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final void a(String str) {
        hcc hccVar = (hcc) this.b;
        hccVar.V1 = str;
        hccVar.a2.O(true);
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        koc kocVar;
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
            case 13:
                loc locVar = (loc) obj;
                ImageReceiver imageReceiver2 = locVar.R;
                if (z) {
                    if (locVar.O != null || locVar.e0 != null) {
                        int M = am.M(150.0f);
                        ck8 ck8Var = locVar.O;
                        if (ck8Var != null) {
                            ArrayList arrayList = ck8Var.w;
                            int indexOf = arrayList.indexOf(ck8Var.b((int) locVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = ck8Var.getVideoDuration() / 1000;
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
                            ck8 ck8Var2 = locVar.O;
                            int i5 = (int) locVar.P;
                            int videoDuration2 = ck8Var2.getVideoDuration() / 1000;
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
                            locVar.S = (int) ((min % 5) * q);
                            locVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            locVar.U = i;
                            i2 = (int) o;
                            locVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < locVar.e0.size()) {
                                    kocVar = (koc) locVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = kocVar.a;
                                    }
                                    if (i6 == locVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((koc) locVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = locVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    kocVar = null;
                                }
                            }
                            if (kocVar != null) {
                                locVar.S = kocVar.b;
                                locVar.T = kocVar.c;
                                i = locVar.c0;
                                locVar.U = i;
                                i2 = locVar.d0;
                                locVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        locVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = locVar.getLayoutParams();
                        if (locVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            locVar.setVisibility(0);
                            locVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((j1d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void b() {
        ((t1c) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((tzc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, vo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((ho) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ((j5c) this.b).K.d(i, view);
        return true;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final long get() {
        tnc tncVar = ((gi8) this.b).a.G2;
        if (tncVar != null) {
            return tncVar.S();
        }
        return 0L;
    }

    @Override
    public final void h(WebView webView, ny nyVar, Uri uri, boolean z, r06 r06Var) {
        r06 r06Var2;
        o7d o7dVar = (o7d) this.b;
        if (webView == o7dVar.o && z && uri != null && o7dVar.f.equals(uri.toString()) && o7dVar.j(webView)) {
            boolean z2 = nyVar.b;
            if (!z2) {
                nyVar.a(0);
                String str = (String) nyVar.c;
                if (!o7dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (o7dVar.a) {
                        if (!o7dVar.u && o7dVar.r && o7dVar.p == r06Var) {
                            if (str.length() - 14 > 1398112) {
                                o7dVar.h();
                                return;
                            } else {
                                o7dVar.k.execute(new m6d(o7dVar, str, (byte) 4));
                                return;
                            }
                        }
                        return;
                    }
                }
                o7dVar.i(str, r06Var);
            } else if (z2) {
                synchronized (o7dVar.a) {
                    if (!o7dVar.u && (r06Var2 = o7dVar.p) != null && r06Var2 == r06Var) {
                        nyVar.a(1);
                        byte[] bArr = (byte[]) nyVar.d;
                        Objects.requireNonNull(bArr);
                        o7dVar.k.execute(new m6d(o7dVar, bArr, (byte) 5));
                    }
                }
            }
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((e1c) this.b).b0((ggc) obj, (View) obj2);
    }

    @Override
    public final Object j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                rz9 rz9Var = (rz9) ((jb0) obj).i;
                SQLiteDatabase a = rz9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + rz9Var.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                k7d k7dVar = (k7d) obj;
                for (bc0 bc0Var : (Iterable) ((rz9) k7dVar.b).c(new xw9((byte) 17))) {
                    ((wo3) k7dVar.c).E(bc0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void k(int i) {
        xkc xkcVar = ((ggc) this.b).D;
        if (xkcVar != null) {
            xkcVar.a(Integer.valueOf(i));
        }
    }

    public final InputStream m(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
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
    public final void o(int i) {
        ikc ikcVar = (ikc) this.b;
        if (ikcVar.h == null && !ikcVar.f.e()) {
            ikcVar.w.f.e(false, true);
        }
        ikcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                frd.b((Intent) obj);
                return;
            case 27:
                ((bcd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zyb zybVar = ((dyb) obj).a;
                iwb iwbVar = zybVar.g0;
                jwb.j0(iwbVar, zybVar.w, true);
                jwb.o();
                jwb.t1(false, false);
                ru7.e().k(276, iwbVar, Boolean.valueOf(zybVar.h0), null, -1);
                zybVar.finishFragment();
                return;
            case 5:
                ((rfc) obj).a.F0(true);
                return;
            default:
                ((t1d) obj).e0();
                return;
        }
    }

    @Override
    public final void q(long j, o58 o58Var) {
        m4e.b(j, o58Var, ((f7a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
