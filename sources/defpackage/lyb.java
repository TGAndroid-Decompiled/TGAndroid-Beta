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
public final class lyb implements l8, kb9, g26, ed, yra, vlb, nf9, l0a, Continuation, ocb, nq5, NativeLifecycleLock.NativeDisposer, vv7, OnCompleteListener, owc, r4d, me9 {
    public final byte a;
    public final Object b;

    public lyb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        g9c g9cVar = (g9c) this.b;
        g9cVar.V1 = str;
        g9cVar.a2.O(true);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        uad uadVar = (uad) obj;
        uadVar.getClass();
        hbd hbdVar = new hbd((TaskCompletionSource) obj2);
        ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
        hoVar.c = false;
        bbd bbdVar = (bbd) ((fbd) uadVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = cad.a;
        obtain.writeStrongBinder(hbdVar);
        obtain.writeInt(1);
        ((yad) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            bbdVar.a.transact(3, obtain, obtain2, 0);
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
                ((pwc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, yn2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((gn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        ilc ilcVar;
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
                jlc jlcVar = (jlc) obj;
                ImageReceiver imageReceiver2 = jlcVar.R;
                if (z) {
                    if (jlcVar.O != null || jlcVar.e0 != null) {
                        int M = gl.M(150.0f);
                        ah8 ah8Var = jlcVar.O;
                        if (ah8Var != null) {
                            ArrayList arrayList = ah8Var.w;
                            int indexOf = arrayList.indexOf(ah8Var.b((int) jlcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = ah8Var.getVideoDuration() / 1000;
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
                            ah8 ah8Var2 = jlcVar.O;
                            int i5 = (int) jlcVar.P;
                            int videoDuration2 = ah8Var2.getVideoDuration() / 1000;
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
                            jlcVar.S = (int) ((min % 5) * q);
                            jlcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            jlcVar.U = i;
                            i2 = (int) o;
                            jlcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < jlcVar.e0.size()) {
                                    ilcVar = (ilc) jlcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = ilcVar.a;
                                    }
                                    if (i6 == jlcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((ilc) jlcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = jlcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    ilcVar = null;
                                }
                            }
                            if (ilcVar != null) {
                                jlcVar.S = ilcVar.b;
                                jlcVar.T = ilcVar.c;
                                i = jlcVar.c0;
                                jlcVar.U = i;
                                i2 = jlcVar.d0;
                                jlcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        jlcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = jlcVar.getLayoutParams();
                        if (jlcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            jlcVar.setVisibility(0);
                            jlcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((hyc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((h2c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d() {
        ((qyb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final long get() {
        rkc rkcVar = ((gf8) this.b).a.G2;
        if (rkcVar != null) {
            return rkcVar.S();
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
    public final Object j() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                xw9 xw9Var = (xw9) ((la0) obj).i;
                SQLiteDatabase a = xw9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + xw9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                sda sdaVar = (sda) obj;
                for (db0 db0Var : (Iterable) ((xw9) sdaVar.b).c(new ew9((byte) 14))) {
                    ((un3) sdaVar.c).F(db0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void k(WebView webView, px pxVar, Uri uri, boolean z, ey5 ey5Var) {
        ey5 ey5Var2;
        j4d j4dVar = (j4d) this.b;
        if (webView == j4dVar.o && z && uri != null && j4dVar.f.equals(uri.toString()) && j4dVar.j(webView)) {
            boolean z2 = pxVar.b;
            if (!z2) {
                pxVar.b(0);
                String str = (String) pxVar.c;
                if (!j4dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (j4dVar.a) {
                        if (!j4dVar.u && j4dVar.r && j4dVar.p == ey5Var) {
                            if (str.length() - 14 > 1398112) {
                                j4dVar.h();
                                return;
                            } else {
                                j4dVar.k.execute(new vyc(j4dVar, str, (byte) 13));
                                return;
                            }
                        }
                        return;
                    }
                }
                j4dVar.i(str, ey5Var);
            } else if (z2) {
                synchronized (j4dVar.a) {
                    if (!j4dVar.u && (ey5Var2 = j4dVar.p) != null && ey5Var2 == ey5Var) {
                        pxVar.b(1);
                        byte[] bArr = (byte[]) pxVar.d;
                        Objects.requireNonNull(bArr);
                        j4dVar.k.execute(new vyc(j4dVar, bArr, (byte) 14));
                    }
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        vhc vhcVar = ((hdc) this.b).D;
        if (vhcVar != null) {
            vhcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final void o(int i) {
        hhc hhcVar = (hhc) this.b;
        if (hhcVar.h == null && !hhcVar.f.e()) {
            hhcVar.w.f.e(false, true);
        }
        hhcVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                aod.b((Intent) obj);
                return;
            case 25:
                ((x8d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        int i;
        int i2;
        View fragmentView;
        lm6 lm6Var = (lm6) ((onc) this.b);
        kt5 I0 = gl.I0(f8dVar, false);
        int i3 = I0.a;
        lm6Var.Q = i3;
        int i4 = I0.c;
        lm6Var.R = i4;
        lm6Var.P = I0.d;
        boolean a = lm6Var.H.a();
        if (a) {
            i = gl.M(44.0f);
        } else {
            i = 0;
        }
        lm6Var.H.setPadding(0, 0, 0, lm6Var.P);
        int M = gl.M(72.0f) + lm6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lm6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            lm6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = lm6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) lm6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            lm6Var.c.setLayoutParams(marginLayoutParams2);
        }
        lm6Var.I.setPadding(i3, 0, i4, lm6Var.P);
        if (a) {
            f8dVar = f8dVar.a.m(0, 0, 0, lm6Var.P);
        }
        lm6Var.l0();
        lm6Var.j0();
        SparseArray sparseArray = lm6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            mnc mncVar = (mnc) sparseArray.valueAt(i5);
            if (mncVar != null && (fragmentView = mncVar.a.getFragmentView()) != null) {
                pmc.b(fragmentView, f8dVar);
            }
        }
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((rcc) obj).a.J0(true);
                return;
            default:
                ((syc) obj).d0();
                return;
        }
    }

    @Override
    public final void t(long j, n28 n28Var) {
        g1e.b(j, n28Var, ((j4a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void n() {
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
