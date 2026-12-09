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
public final class j1c implements elc, n8, xe9, w46, vd, jva, fpb, wi9, o3a, Continuation, agb, bt5, NativeLifecycleLock.NativeDisposer, gz7, OnCompleteListener, a0d, f8d, vh9 {
    public final byte a;
    public final Object b;

    public j1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final void a(String str) {
        ncc nccVar = (ncc) this.b;
        nccVar.V1 = str;
        nccVar.a2.O(true);
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        uoc uocVar;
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
                voc vocVar = (voc) obj;
                ImageReceiver imageReceiver2 = vocVar.R;
                if (z) {
                    if (vocVar.O != null || vocVar.e0 != null) {
                        int M = bm.M(150.0f);
                        lk8 lk8Var = vocVar.O;
                        if (lk8Var != null) {
                            ArrayList arrayList = lk8Var.w;
                            int indexOf = arrayList.indexOf(lk8Var.b((int) vocVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = lk8Var.getVideoDuration() / 1000;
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
                            lk8 lk8Var2 = vocVar.O;
                            int i5 = (int) vocVar.P;
                            int videoDuration2 = lk8Var2.getVideoDuration() / 1000;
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
                            vocVar.S = (int) ((min % 5) * q);
                            vocVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            vocVar.U = i;
                            i2 = (int) o;
                            vocVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < vocVar.e0.size()) {
                                    uocVar = (uoc) vocVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = uocVar.a;
                                    }
                                    if (i6 == vocVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((uoc) vocVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = vocVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    uocVar = null;
                                }
                            }
                            if (uocVar != null) {
                                vocVar.S = uocVar.b;
                                vocVar.T = uocVar.c;
                                i = vocVar.c0;
                                vocVar.U = i;
                                i2 = vocVar.d0;
                                vocVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        vocVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = vocVar.getLayoutParams();
                        if (vocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            vocVar.setVisibility(0);
                            vocVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((s1d) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ged gedVar = (ged) obj;
        gedVar.getClass();
        ted tedVar = new ted((TaskCompletionSource) obj2);
        hp hpVar = new hp(new cs2(-1, -1, 0, true), false);
        hpVar.c = false;
        ned nedVar = (ned) ((red) gedVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = odd.a;
        obtain.writeStrongBinder(tedVar);
        obtain.writeInt(1);
        ((ked) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hpVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            nedVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final void b() {
        ((z1c) this.b).e();
    }

    @Override
    public final void c(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((b0d) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, vo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((ho) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ((p5c) this.b).K.d(i, view);
        return true;
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        int i;
        int i2;
        View fragmentView;
        cp6 cp6Var = (cp6) ((zqc) this.b);
        yv5 I0 = bm.I0(sbdVar, false);
        int i3 = I0.a;
        cp6Var.Q = i3;
        int i4 = I0.c;
        cp6Var.R = i4;
        cp6Var.P = I0.d;
        boolean a = cp6Var.H.a();
        if (a) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        cp6Var.H.setPadding(0, 0, 0, cp6Var.P);
        int M = bm.M(72.0f) + cp6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cp6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            cp6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = cp6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) cp6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            cp6Var.c.setLayoutParams(marginLayoutParams2);
        }
        cp6Var.I.setPadding(i3, 0, i4, cp6Var.P);
        if (a) {
            sbdVar = sbdVar.a.m(0, 0, 0, cp6Var.P);
        }
        cp6Var.l0();
        cp6Var.j0();
        SparseArray sparseArray = cp6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            xqc xqcVar = (xqc) sparseArray.valueAt(i5);
            if (xqcVar != null && (fragmentView = xqcVar.a.getFragmentView()) != null) {
                aqc.b(fragmentView, sbdVar);
            }
        }
        return sbd.b;
    }

    @Override
    public final long get() {
        doc docVar = ((pi8) this.b).a.G2;
        if (docVar != null) {
            return docVar.S();
        }
        return 0L;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        ((k1c) this.b).a0((sgc) obj, (View) obj2);
    }

    @Override
    public final void j(WebView webView, oy oyVar, Uri uri, boolean z, t06 t06Var) {
        t06 t06Var2;
        x7d x7dVar = (x7d) this.b;
        if (webView == x7dVar.o && z && uri != null && x7dVar.f.equals(uri.toString()) && x7dVar.j(webView)) {
            boolean z2 = oyVar.b;
            if (!z2) {
                oyVar.a(0);
                String str = (String) oyVar.c;
                if (!x7dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (x7dVar.a) {
                        if (!x7dVar.u && x7dVar.r && x7dVar.p == t06Var) {
                            if (str.length() - 14 > 1398112) {
                                x7dVar.h();
                                return;
                            } else {
                                x7dVar.k.execute(new w6d(x7dVar, str, (byte) 4));
                                return;
                            }
                        }
                        return;
                    }
                }
                x7dVar.i(str, t06Var);
            } else if (z2) {
                synchronized (x7dVar.a) {
                    if (!x7dVar.u && (t06Var2 = x7dVar.p) != null && t06Var2 == t06Var) {
                        oyVar.a(1);
                        byte[] bArr = (byte[]) oyVar.d;
                        Objects.requireNonNull(bArr);
                        x7dVar.k.execute(new w6d(x7dVar, bArr, (byte) 5));
                    }
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        glc glcVar = ((sgc) this.b).D;
        if (glcVar != null) {
            glcVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final Object l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                a0a a0aVar = (a0a) ((jb0) obj).i;
                SQLiteDatabase a = a0aVar.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + a0aVar.b.d()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                t7d t7dVar = (t7d) obj;
                for (bc0 bc0Var : (Iterable) ((a0a) t7dVar.b).c(new gx9((byte) 17))) {
                    ((xo3) t7dVar.c).E(bc0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ((cgc) obj).a.J0(true);
                return;
            default:
                ((c2d) obj).d0();
                return;
        }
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
                mrd.b((Intent) obj);
                return;
            case 26:
                ((jcd) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final void p(int i) {
        rkc rkcVar = (rkc) this.b;
        if (rkcVar.h == null && !rkcVar.f.e()) {
            rkcVar.w.f.e(false, true);
        }
        rkcVar.f();
    }

    @Override
    public final void q(long j, z58 z58Var) {
        t4e.b(j, z58Var, ((l7a) this.b).c);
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
    public final void n() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
