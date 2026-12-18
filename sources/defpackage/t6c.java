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
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ThemeActivity;
import org.telegram.utils.twidget.WidgetEngineService;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoTrack;
public final class t6c implements wd, wvc, n8, rm9, yj6, kx2, za6, n4b, qm9, azb, sq9, hca, Continuation, lpb, uy5, NativeLifecycleLock.NativeDisposer, i68, OnCompleteListener, gcd, lkd {
    public final byte a;
    public final Object b;

    public t6c(d99 d99Var, wd4 wd4Var) {
        this.a = (byte) 6;
        this.b = d99Var;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        int i;
        int i2;
        View fragmentView;
        iv6 iv6Var = (iv6) ((c3d) this.b);
        u16 I0 = cm.I0(codVar, false);
        int i3 = I0.a;
        iv6Var.T = i3;
        int i4 = I0.c;
        iv6Var.U = i4;
        iv6Var.S = I0.d;
        boolean a = iv6Var.K.a();
        if (a) {
            i = cm.M(44.0f);
        } else {
            i = 0;
        }
        iv6Var.K.setPadding(0, 0, 0, iv6Var.S);
        int M = cm.M(72.0f) + iv6Var.S + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iv6Var.O.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            iv6Var.O.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = iv6Var.S + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) iv6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            iv6Var.c.setLayoutParams(marginLayoutParams2);
        }
        iv6Var.L.setPadding(i3, 0, i4, iv6Var.S);
        if (a) {
            codVar = codVar.a.m(0, 0, 0, iv6Var.S);
        }
        iv6Var.s0();
        iv6Var.q0();
        SparseArray sparseArray = iv6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            a3d a3dVar = (a3d) sparseArray.valueAt(i5);
            if (a3dVar != null && (fragmentView = a3dVar.a.getFragmentView()) != null) {
                c2d.b(fragmentView, codVar);
            }
        }
        return cod.b;
    }

    @Override
    public final void a(String str) {
        bnc bncVar = (bnc) this.b;
        bncVar.Y1 = str;
        bncVar.d2.O(true);
    }

    @Override
    public final void accept(Object obj) {
        ((xlc) this.b).a((td4) obj);
    }

    @Override
    public final void b() {
        ((ecc) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((hcd) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, lq2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((jo) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final boolean d(int i, View view) {
        ((ufc) this.b).N.d(i, view);
        return true;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        wsc wscVar = (wsc) this.b;
        zqc G = wscVar.V1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                TL_stars.StarGift starGift = savedStarGift.gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    pcb pcbVar = new pcb(wscVar.getContext(), wscVar.a, wscVar.R1, wscVar.K0, null);
                    pcbVar.P2 = wscVar.T1.b.contains(savedStarGift);
                    pcbVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                    pcbVar.show();
                }
            }
        }
    }

    @Override
    public final long get() {
        b0d b0dVar = ((dq8) this.b).a.J2;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        return 0L;
    }

    @Override
    public final void h(WebView webView, ty tyVar, Uri uri, boolean z, x66 x66Var) {
        x66 x66Var2;
        dkd dkdVar = (dkd) this.b;
        if (webView == dkdVar.o && z && uri != null && dkdVar.f.equals(uri.toString()) && dkdVar.j(webView)) {
            boolean z2 = tyVar.b;
            if (!z2) {
                tyVar.a(0);
                String str = (String) tyVar.c;
                if (!dkdVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (dkdVar.a) {
                        if (!dkdVar.u && dkdVar.r && dkdVar.p == x66Var) {
                            if (str.length() - 14 > 1398112) {
                                dkdVar.h();
                                return;
                            } else {
                                dkdVar.k.execute(new mad(dkdVar, str, (byte) 26));
                                return;
                            }
                        }
                        return;
                    }
                }
                dkdVar.i(str, x66Var);
            } else if (z2) {
                synchronized (dkdVar.a) {
                    if (!dkdVar.u && (x66Var2 = dkdVar.p) != null && x66Var2 == x66Var) {
                        tyVar.a(1);
                        byte[] bArr = (byte[]) tyVar.d;
                        Objects.requireNonNull(bArr);
                        dkdVar.k.execute(new mad(dkdVar, bArr, (byte) 27));
                    }
                }
            }
        }
    }

    @Override
    public final Object i() {
        p8a p8aVar = (p8a) ((vb0) this.b).i;
        SQLiteDatabase a = p8aVar.a();
        a.beginTransaction();
        try {
            a.compileStatement("DELETE FROM log_event_dropped").execute();
            a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + p8aVar.b.u()).execute();
            a.setTransactionSuccessful();
            a.endTransaction();
            return null;
        } catch (Throwable th) {
            a.endTransaction();
            throw th;
        }
    }

    @Override
    public final void invoke(Object obj) {
        y3a y3aVar = (y3a) obj;
        ((ulc) ((d99) this.b).b).p.getClass();
        y3aVar.a[0] = true;
        y3aVar.b.countDown();
    }

    @Override
    public final void j(long j, jd8 jd8Var) {
        khe.b(j, jd8Var, ((jga) this.b).c);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((qbc) this.b).h0((zqc) obj, (View) obj2);
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void n(int i) {
        yvc yvcVar = ((zqc) this.b).D;
        if (yvcVar != null) {
            yvcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void o(int i) {
        jvc jvcVar = (jvc) this.b;
        if (jvcVar.h == null && !jvcVar.f.e()) {
            jvcVar.w.f.e(false, true);
        }
        jvcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        s3e.b((Intent) this.b);
    }

    @Override
    public final void p(ee eeVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ThemeActivity themeActivity = ((u6c) obj).a;
                if (cm.R1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean M0 = themeActivity.M0(i2);
                if (themeActivity.L0(17, true)) {
                    M0 = true;
                }
                if (M0) {
                    themeActivity.a.h(ThemeActivity.t0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.j0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    i6c O0 = j6c.O0("Blue");
                    i6c A0 = j6c.A0();
                    SparseArray sparseArray = O0.e0;
                    byte b2 = j6c.n;
                    h6c h6cVar = (h6c) sparseArray.get(b2);
                    if (h6cVar != null) {
                        e6c e6cVar = new e6c();
                        e6cVar.c = "d";
                        e6cVar.a = "Blue_99_wp.jpg";
                        e6cVar.b = "Blue_99_wp.jpg";
                        h6cVar.y = e6cVar;
                        O0.v(e6cVar);
                    }
                    if (O0 != A0) {
                        O0.u(b2);
                        j6c.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.E0(0);
                        return;
                    } else if (O0.c0 != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        j6c.J1(A0, z, b2, null);
                        themeActivity.a.g(themeActivity.y0);
                        return;
                    } else {
                        j6c.s1(true);
                        return;
                    }
                }
                return;
            case 1:
                f9c f9cVar = ((j8c) obj).a;
                i6c i6cVar = f9cVar.j0;
                j6c.h0(i6cVar, f9cVar.w, true);
                j6c.o();
                j6c.r1(false, false);
                v18.e().k(276, i6cVar, Boolean.valueOf(f9cVar.k0), null, -1);
                f9cVar.finishFragment();
                return;
            case 9:
                ((kqc) obj).a.M0(true);
                return;
            default:
                ((jed) obj).k0();
                return;
        }
    }

    public final InputStream s(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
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
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        v0d v0dVar;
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
            case 18:
                w0d w0dVar = (w0d) obj;
                ImageReceiver imageReceiver2 = w0dVar.U;
                if (z) {
                    if (w0dVar.R != null || w0dVar.h0 != null) {
                        int M = cm.M(150.0f);
                        yr8 yr8Var = w0dVar.R;
                        if (yr8Var != null) {
                            ArrayList arrayList = yr8Var.w;
                            int indexOf = arrayList.indexOf(yr8Var.b((int) w0dVar.S));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = yr8Var.getVideoDuration() / 1000;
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
                            float p = imageReceiver2.p() / Math.min(i4, 5);
                            float n = imageReceiver2.n() / ((int) Math.ceil(i4 / 5.0f));
                            yr8 yr8Var2 = w0dVar.R;
                            int i5 = (int) w0dVar.S;
                            int videoDuration2 = yr8Var2.getVideoDuration() / 1000;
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
                            w0dVar.V = (int) ((min % 5) * p);
                            w0dVar.W = (int) ((min / 5) * n);
                            i = (int) p;
                            w0dVar.a0 = i;
                            i2 = (int) n;
                            w0dVar.b0 = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < w0dVar.h0.size()) {
                                    v0dVar = (v0d) w0dVar.h0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = v0dVar.a;
                                    }
                                    if (i6 == w0dVar.h0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((v0d) w0dVar.h0.get(i6 + 1)).a;
                                    }
                                    double d3 = w0dVar.S;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    v0dVar = null;
                                }
                            }
                            if (v0dVar != null) {
                                w0dVar.V = v0dVar.b;
                                w0dVar.W = v0dVar.c;
                                i = w0dVar.f0;
                                w0dVar.a0 = i;
                                i2 = w0dVar.g0;
                                w0dVar.b0 = i2;
                            } else {
                                return;
                            }
                        }
                        w0dVar.T = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = w0dVar.getLayoutParams();
                        if (w0dVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            w0dVar.setVisibility(0);
                            w0dVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ydd) obj).d0.h0();
                return;
        }
    }

    public t6c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void q() {
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void g(int i, Drawable drawable) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
