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
import org.telegram.ui.ThemeActivity;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class lrb implements fe, pfc, l8, k99, b16, tpa, sjb, ld9, jy9, Continuation, kab, jp5, NativeLifecycleLock.NativeDisposer, st7, OnCompleteListener, juc, f2d {
    public final byte a;
    public final Object b;

    public lrb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zj6 D0() {
        return null;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        int i;
        int i2;
        View fragmentView;
        fl6 fl6Var = (fl6) ((klc) this.b);
        gs5 H0 = hm.H0(t5dVar, false);
        int i3 = H0.a;
        fl6Var.P = i3;
        int i4 = H0.c;
        fl6Var.Q = i4;
        fl6Var.O = H0.d;
        boolean a = fl6Var.G.a();
        if (a) {
            i = hm.L(44.0f);
        } else {
            i = 0;
        }
        fl6Var.G.setPadding(0, 0, 0, fl6Var.O);
        int L = hm.L(72.0f) + fl6Var.O + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fl6Var.K.getLayoutParams();
        if (marginLayoutParams.height != L) {
            marginLayoutParams.height = L;
            fl6Var.K.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = fl6Var.O + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fl6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            fl6Var.c.setLayoutParams(marginLayoutParams2);
        }
        fl6Var.H.setPadding(i3, 0, i4, fl6Var.O);
        if (a) {
            t5dVar = t5dVar.a.m(0, 0, 0, fl6Var.O);
        }
        fl6Var.l0();
        fl6Var.j0();
        SparseArray sparseArray = fl6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            ilc ilcVar = (ilc) sparseArray.valueAt(i5);
            if (ilcVar != null && (fragmentView = ilcVar.a.getFragmentView()) != null) {
                lkc.b(fragmentView, t5dVar);
            }
        }
        return t5d.b;
    }

    @Override
    public final void a(String str) {
        c7c c7cVar = (c7c) this.b;
        c7cVar.Z1 = str;
        c7cVar.e2.O(true);
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final void b(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((kuc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, co2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((io) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void c() {
        ((lwb) this.b).e();
    }

    @Override
    public final boolean d(int i, View view) {
        ((b0c) this.b).K.d(i, view);
        return true;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final void e(WebView webView, ry ryVar, Uri uri, boolean z, yw5 yw5Var) {
        yw5 yw5Var2;
        x1d x1dVar = (x1d) this.b;
        if (webView == x1dVar.o && z && uri != null && x1dVar.f.equals(uri.toString()) && x1dVar.j(webView)) {
            boolean z2 = ryVar.b;
            if (!z2) {
                ryVar.b(0);
                String str = (String) ryVar.c;
                if (!x1dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (x1dVar.a) {
                        if (!x1dVar.u && x1dVar.r && x1dVar.p == yw5Var) {
                            if (str.length() - 14 > 1398112) {
                                x1dVar.h();
                                return;
                            } else {
                                x1dVar.k.execute(new hzc(x1dVar, str, (byte) 9));
                                return;
                            }
                        }
                        return;
                    }
                }
                x1dVar.i(str, yw5Var);
            } else if (z2) {
                synchronized (x1dVar.a) {
                    if (!x1dVar.u && (yw5Var2 = x1dVar.p) != null && yw5Var2 == yw5Var) {
                        ryVar.b(1);
                        byte[] bArr = (byte[]) ryVar.d;
                        Objects.requireNonNull(bArr);
                        x1dVar.k.execute(new hzc(x1dVar, bArr, (byte) 10));
                    }
                }
            }
        }
    }

    @Override
    public final long get() {
        mic micVar = ((dd8) this.b).a.G2;
        if (micVar != null) {
            return micVar.S();
        }
        return 0L;
    }

    public final InputStream j(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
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
    public final Object k() {
        wu9 wu9Var = (wu9) ((bb0) this.b).i;
        SQLiteDatabase a = wu9Var.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + wu9Var.b.e()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final void l(int i) {
        rfc rfcVar = ((ebc) this.b).D;
        if (rfcVar != null) {
            rfcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((xvb) this.b).a0((ebc) obj, (View) obj2);
    }

    @Override
    public final void o(long j, n08 n08Var) {
        tyd.b(j, n08Var, ((h2a) this.b).c);
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                mld.b((Intent) obj);
                return;
            case 28:
                ((l6d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void p(int i) {
        dfc dfcVar = (dfc) this.b;
        if (dfcVar.h == null && !dfcVar.f.e()) {
            dfcVar.w.f.e(false, true);
        }
        dfcVar.f();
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
    public final void v(ie ieVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ThemeActivity themeActivity = ((mrb) obj).a;
                if (hm.O1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean D0 = themeActivity.D0(i2);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    themeActivity.a.h(ThemeActivity.m0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.c0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    arb O0 = brb.O0("Blue");
                    arb B0 = brb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = brb.n;
                    zqb zqbVar = (zqb) sparseArray.get(b2);
                    if (zqbVar != null) {
                        vqb vqbVar = new vqb();
                        vqbVar.c = "d";
                        vqbVar.a = "Blue_99_wp.jpg";
                        vqbVar.b = "Blue_99_wp.jpg";
                        zqbVar.y = vqbVar;
                        O0.v(vqbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        brb.x1(O0, true, false, true, false, false);
                        themeActivity.c.D1(O0, null);
                        themeActivity.c.A0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        brb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        brb.s1(true);
                        return;
                    }
                }
                return;
            case 1:
                stb stbVar = ((wsb) obj).a;
                arb arbVar = stbVar.g0;
                brb.j0(arbVar, stbVar.w, true);
                brb.o();
                brb.r1(false, false);
                op7.e().k(274, arbVar, Boolean.valueOf(stbVar.h0), null, -1);
                stbVar.finishFragment();
                return;
            case 6:
                ((oac) obj).a.J0(true);
                return;
            default:
                ((mwc) obj).d0();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        djc djcVar;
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
            case 14:
                ejc ejcVar = (ejc) obj;
                ImageReceiver imageReceiver2 = ejcVar.R;
                if (z) {
                    if (ejcVar.O != null || ejcVar.e0 != null) {
                        int L = hm.L(150.0f);
                        xe8 xe8Var = ejcVar.O;
                        if (xe8Var != null) {
                            ArrayList arrayList = xe8Var.w;
                            int indexOf = arrayList.indexOf(xe8Var.b((int) ejcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = xe8Var.getVideoDuration() / 1000;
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
                            xe8 xe8Var2 = ejcVar.O;
                            int i5 = (int) ejcVar.P;
                            int videoDuration2 = xe8Var2.getVideoDuration() / 1000;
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
                            ejcVar.S = (int) ((min % 5) * q);
                            ejcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            ejcVar.U = i;
                            i2 = (int) o;
                            ejcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < ejcVar.e0.size()) {
                                    djcVar = (djc) ejcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = djcVar.a;
                                    }
                                    if (i6 == ejcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((djc) ejcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = ejcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    djcVar = null;
                                }
                            }
                            if (djcVar != null) {
                                ejcVar.S = djcVar.b;
                                ejcVar.T = djcVar.c;
                                i = ejcVar.c0;
                                ejcVar.U = i;
                                i2 = ejcVar.d0;
                                ejcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        ejcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (L / f);
                        } else {
                            L = (int) (L * f);
                            i3 = L;
                        }
                        ViewGroup.LayoutParams layoutParams = ejcVar.getLayoutParams();
                        if (ejcVar.getVisibility() != 0 || layoutParams.width != L || layoutParams.height != i3) {
                            layoutParams.width = L;
                            layoutParams.height = i3;
                            ejcVar.setVisibility(0);
                            ejcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((bwc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void n() {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }
}
