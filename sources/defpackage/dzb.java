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
public final class dzb implements l8, bc9, a36, md, qsa, nmb, cg9, a1a, Continuation, gdb, hr5, NativeLifecycleLock.NativeDisposer, kw7, OnCompleteListener, jxc, o5d, bf9 {
    public final byte a;
    public final Object b;

    public dzb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        cmc cmcVar;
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
                dmc dmcVar = (dmc) obj;
                ImageReceiver imageReceiver2 = dmcVar.R;
                if (z) {
                    if (dmcVar.O != null || dmcVar.e0 != null) {
                        int M = ol.M(150.0f);
                        ph8 ph8Var = dmcVar.O;
                        if (ph8Var != null) {
                            ArrayList arrayList = ph8Var.w;
                            int indexOf = arrayList.indexOf(ph8Var.b((int) dmcVar.P));
                            if (indexOf != -1) {
                                if (indexOf == arrayList.size() - 1) {
                                    int videoDuration = ph8Var.getVideoDuration() / 1000;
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
                            ph8 ph8Var2 = dmcVar.O;
                            int i5 = (int) dmcVar.P;
                            int videoDuration2 = ph8Var2.getVideoDuration() / 1000;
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
                            dmcVar.S = (int) ((min % 5) * q);
                            dmcVar.T = (int) ((min / 5) * o);
                            i = (int) q;
                            dmcVar.U = i;
                            i2 = (int) o;
                            dmcVar.V = i2;
                        } else {
                            z4 = true;
                            int i6 = 0;
                            while (true) {
                                if (i6 < dmcVar.e0.size()) {
                                    cmcVar = (cmc) dmcVar.e0.get(i6);
                                    if (i6 == 0) {
                                        d = 0.0d;
                                    } else {
                                        d = cmcVar.a;
                                    }
                                    if (i6 == dmcVar.e0.size() - 1) {
                                        d2 = 9.9999999E7d;
                                    } else {
                                        d2 = ((cmc) dmcVar.e0.get(i6 + 1)).a;
                                    }
                                    double d3 = dmcVar.P;
                                    if (d3 < d || d3 > d2) {
                                        i6++;
                                    }
                                } else {
                                    cmcVar = null;
                                }
                            }
                            if (cmcVar != null) {
                                dmcVar.S = cmcVar.b;
                                dmcVar.T = cmcVar.c;
                                i = dmcVar.c0;
                                dmcVar.U = i;
                                i2 = dmcVar.d0;
                                dmcVar.V = i2;
                            } else {
                                return;
                            }
                        }
                        dmcVar.Q = z4;
                        float f = i / i2;
                        if (f > 1.0f) {
                            i3 = (int) (M / f);
                        } else {
                            M = (int) (M * f);
                            i3 = M;
                        }
                        ViewGroup.LayoutParams layoutParams = dmcVar.getLayoutParams();
                        if (dmcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i3) {
                            layoutParams.width = M;
                            layoutParams.height = i3;
                            dmcVar.setVisibility(0);
                            dmcVar.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((czc) obj).d0.h0();
                return;
        }
    }

    @Override
    public final void H(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        y9c y9cVar = (y9c) this.b;
        y9cVar.V1 = str;
        y9cVar.a2.O(true);
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sbd sbdVar = (sbd) obj;
        sbdVar.getClass();
        fcd fcdVar = new fcd((TaskCompletionSource) obj2);
        uo uoVar = new uo(new sr2(-1, -1, 0, true), false);
        uoVar.c = false;
        zbd zbdVar = (zbd) ((dcd) sbdVar.k());
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = abd.a;
        obtain.writeStrongBinder(fcdVar);
        obtain.writeInt(1);
        ((wbd) this.b).writeToParcel(obtain, 0);
        obtain.writeInt(1);
        uoVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            zbdVar.a.transact(3, obtain, obtain2, 0);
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
                ((kxc) obj).J.setShadowLayer(f * 2.0f, f2, -0.0f, lo2.o(i, Math.round(Color.alpha(i) * 0.5f)));
                return;
            default:
                ((tn) obj).s(f, f2, i);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ((z2c) this.b).K.c(i, view);
        return true;
    }

    @Override
    public final void d() {
        ((izb) this.b).e();
    }

    @Override
    public final void dispose(long j) {
        ((VideoTrack) this.b).lambda$dispose$2(j);
    }

    @Override
    public final long get() {
        llc llcVar = ((uf8) this.b).a.G2;
        if (llcVar != null) {
            return llcVar.S();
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
    public final void j(WebView webView, dy dyVar, Uri uri, boolean z, yy5 yy5Var) {
        yy5 yy5Var2;
        g5d g5dVar = (g5d) this.b;
        if (webView == g5dVar.o && z && uri != null && g5dVar.f.equals(uri.toString()) && g5dVar.j(webView)) {
            boolean z2 = dyVar.b;
            if (!z2) {
                dyVar.b(0);
                String str = (String) dyVar.c;
                if (!g5dVar.q && str != null && str.startsWith("tproxy-base64:")) {
                    synchronized (g5dVar.a) {
                        if (!g5dVar.u && g5dVar.r && g5dVar.p == yy5Var) {
                            if (str.length() - 14 > 1398112) {
                                g5dVar.h();
                                return;
                            } else {
                                g5dVar.k.execute(new pzc(g5dVar, str, (byte) 13));
                                return;
                            }
                        }
                        return;
                    }
                }
                g5dVar.i(str, yy5Var);
            } else if (z2) {
                synchronized (g5dVar.a) {
                    if (!g5dVar.u && (yy5Var2 = g5dVar.p) != null && yy5Var2 == yy5Var) {
                        dyVar.b(1);
                        byte[] bArr = (byte[]) dyVar.d;
                        Objects.requireNonNull(bArr);
                        g5dVar.k.execute(new pzc(g5dVar, bArr, (byte) 14));
                    }
                }
            }
        }
    }

    @Override
    public final void k(int i) {
        pic picVar = ((bec) this.b).D;
        if (picVar != null) {
            picVar.a(Integer.valueOf(i));
        }
    }

    @Override
    public final Object m() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                mx9 mx9Var = (mx9) ((ya0) obj).i;
                SQLiteDatabase a = mx9Var.a();
                a.beginTransaction();
                try {
                    a.compileStatement("DELETE FROM log_event_dropped").execute();
                    a.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + mx9Var.b.e()).execute();
                    a.setTransactionSuccessful();
                    return null;
                } finally {
                    a.endTransaction();
                }
            default:
                gea geaVar = (gea) obj;
                for (qb0 qb0Var : (Iterable) ((mx9) geaVar.b).c(new cx9((byte) 13))) {
                    ((no3) geaVar.c).F(qb0Var, 1, false);
                }
                return null;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((ldc) obj).a.J0(true);
                return;
            default:
                ((mzc) obj).d0();
                return;
        }
    }

    @Override
    public final void o(int i) {
        bic bicVar = (bic) this.b;
        if (bicVar.h == null && !bicVar.f.e()) {
            bicVar.w.f.e(false, true);
        }
        bicVar.f();
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                zod.b((Intent) obj);
                return;
            case 25:
                ((v9d) obj).b.trySetResult(null);
                return;
            default:
                ((ScheduledFuture) obj).cancel(false);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        int i;
        int i2;
        View fragmentView;
        en6 en6Var = (en6) ((ioc) this.b);
        eu5 I0 = ol.I0(d9dVar, false);
        int i3 = I0.a;
        en6Var.Q = i3;
        int i4 = I0.c;
        en6Var.R = i4;
        en6Var.P = I0.d;
        boolean a = en6Var.H.a();
        if (a) {
            i = ol.M(44.0f);
        } else {
            i = 0;
        }
        en6Var.H.setPadding(0, 0, 0, en6Var.P);
        int M = ol.M(72.0f) + en6Var.P + i;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) en6Var.L.getLayoutParams();
        if (marginLayoutParams.height != M) {
            marginLayoutParams.height = M;
            en6Var.L.setLayoutParams(marginLayoutParams);
        }
        if (a) {
            i2 = en6Var.P + i;
        } else {
            i2 = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) en6Var.c.getLayoutParams();
        if (marginLayoutParams2.bottomMargin != i2 || marginLayoutParams2.leftMargin != i3 || marginLayoutParams2.rightMargin != i4) {
            marginLayoutParams2.leftMargin = i3;
            marginLayoutParams2.rightMargin = i4;
            marginLayoutParams2.bottomMargin = i2;
            en6Var.c.setLayoutParams(marginLayoutParams2);
        }
        en6Var.I.setPadding(i3, 0, i4, en6Var.P);
        if (a) {
            d9dVar = d9dVar.a.m(0, 0, 0, en6Var.P);
        }
        en6Var.l0();
        en6Var.j0();
        SparseArray sparseArray = en6Var.a;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            goc gocVar = (goc) sparseArray.valueAt(i5);
            if (gocVar != null && (fragmentView = gocVar.a.getFragmentView()) != null) {
                jnc.b(fragmentView, d9dVar);
            }
        }
        return d9d.b;
    }

    @Override
    public final void q(long j, c38 c38Var) {
        f2e.b(j, c38Var, ((y4a) this.b).c);
    }

    @Override
    public final Object then(Task task) {
        ((CountDownLatch) this.b).countDown();
        return null;
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void p() {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
