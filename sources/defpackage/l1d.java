package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.Pair;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_phone_saveCallDebug;
import org.telegram.tlgen.TLMethod_stories_getStoriesViews;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
public final class l1d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public l1d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        kld kldVar = (kld) this.b;
        WebView webView = (WebView) this.c;
        c86 c86Var = (c86) this.d;
        synchronized (kldVar.a) {
            if (!kldVar.u && kldVar.o == webView && kldVar.p == c86Var && !kldVar.r) {
                if (kldVar.s) {
                    rk4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    kldVar.q();
                    return;
                }
                kldVar.s = true;
                rk4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                kldVar.h();
            }
        }
    }

    @Override
    public final void run() {
        ho hoVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        ho hoVar2;
        int i;
        int i2;
        EGLContext eglCreateContext;
        Object obj2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                gx4 gx4Var = (gx4) this.c;
                String str = swc.a;
                yd4 yd4Var = ((sd4) ((m1d) ((t7b) this.b).c)).a;
                yd4Var.S = gx4Var;
                lf3 lf3Var = yd4Var.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1017, new hf3(U, gx4Var, (df3) this.d, (byte) 23));
                return;
            case 1:
                final xr8 xr8Var = (xr8) this.b;
                Uri uri = (Uri) this.c;
                qh7 qh7Var = (qh7) this.d;
                xr8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = mk4.I(intValue).K.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter("reference"));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (mk4.I(intValue).V(mk4.t(null, tL_document))) {
                        File B = mk4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, jz6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        mk4.I(intValue);
                        absolutePath = mk4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    hoVar = new ho(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    xr8Var.b = hoVar;
                } else {
                    hoVar = new ho(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    xr8Var.b = hoVar;
                }
                xr8Var.c = hoVar.d[4];
                float f = xr8Var.h;
                if (f != 0.0f) {
                    xr8Var.e(qh7Var, f, xr8Var.r);
                    xr8Var.h = 0.0f;
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xr8 xr8Var2 = xr8Var;
                        switch (b) {
                            case 0:
                                xr8Var2.a = true;
                                xr8Var2.e = null;
                                if (xr8Var2.b != null) {
                                    xr8Var2.s = true;
                                    PhotoViewer photoViewer = xr8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xr8Var2.a = true;
                                xr8Var2.e = null;
                                if (xr8Var2.b != null) {
                                    xr8Var2.s = true;
                                    PhotoViewer photoViewer2 = xr8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 2:
                final xr8 xr8Var2 = (xr8) this.b;
                z0d z0dVar = (z0d) this.c;
                qh7 qh7Var2 = (qh7) this.d;
                xr8Var2.getClass();
                if (z0dVar.b()) {
                    hoVar2 = new ho(new File(z0dVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    xr8Var2.b = hoVar2;
                } else {
                    int i4 = yuc.w0;
                    try {
                        i4 = Utilities.z(z0dVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = mk4.I(i5).K.get(Utilities.z(z0dVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = z0dVar.g;
                    if (mk4.I(i5).V(mk4.t(null, document))) {
                        File B2 = mk4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, jz6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        mk4.I(i5);
                        absolutePath2 = mk4.M(document, null, false, true).getAbsolutePath();
                    }
                    hoVar2 = new ho(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    xr8Var2.b = hoVar2;
                }
                xr8Var2.c = hoVar2.d[4];
                float f2 = xr8Var2.h;
                if (f2 != 0.0f) {
                    xr8Var2.e(qh7Var2, f2, xr8Var2.r);
                    xr8Var2.h = 0.0f;
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xr8 xr8Var22 = xr8Var2;
                        switch (b) {
                            case 0:
                                xr8Var22.a = true;
                                xr8Var22.e = null;
                                if (xr8Var22.b != null) {
                                    xr8Var22.s = true;
                                    PhotoViewer photoViewer = xr8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xr8Var22.a = true;
                                xr8Var22.e = null;
                                if (xr8Var22.b != null) {
                                    xr8Var22.s = true;
                                    PhotoViewer photoViewer2 = xr8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                a5d a5dVar = (a5d) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_stories_getStoriesViews tLMethod_stories_getStoriesViews = (TLMethod_stories_getStoriesViews) this.d;
                ulc ulcVar = a5dVar.f;
                int i6 = a5dVar.b;
                a5d.g = System.currentTimeMillis();
                if (tLObject != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject;
                    i = 0;
                    cq7.w1(i6).p4(tL_stories_storyViews.users, false);
                    if (!a5dVar.d(tLMethod_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        a5dVar.d = 0;
                        a5dVar.e = false;
                        return;
                    }
                    v28.f(i6).k(334, new Object[0]);
                } else {
                    i = 0;
                }
                a5dVar.d = i;
                if (a5dVar.e) {
                    cn.r(ulcVar);
                    cn.h3(ulcVar, 10000L);
                    return;
                }
                return;
            case 4:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (TLMethod_phone_saveCallDebug) this.d);
                return;
            case 5:
                f6c f6cVar = (f6c) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                f6cVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    to6.k("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context == null ? null : ((EglBase14.Context) context).getRawContext();
                ?? obj4 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj4.d = eGLSurface;
                obj4.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr2 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                        obj4.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr3 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                            if (iArr3[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj4.b = eGLConfig;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < iArr.length - 1) {
                                            if (iArr[i7] == 12352) {
                                                int i8 = iArr[i7 + 1];
                                                if (i8 == 4) {
                                                    i2 = 2;
                                                } else if (i8 == 64) {
                                                    i2 = 3;
                                                }
                                            } else {
                                                i7++;
                                            }
                                        }
                                    }
                                    i2 = 1;
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i2);
                                    EGLDisplay eGLDisplay = obj4.c;
                                    EGLConfig eGLConfig2 = obj4.b;
                                    if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                                        hr4.g("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr4 = {12440, i2, 12344};
                                    if (rawContext == null) {
                                        rawContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr4, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj4.a = eglCreateContext;
                                        f6cVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                hr4.g("eglChooseConfig returned null");
                                return;
                            }
                            hr4.g("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 6:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 7:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((dh2) this.c, (NativeInstance) this.d);
                return;
            case 8:
                ((u7d) this.b).run();
                ((d76) this.c).N((d76) this.d);
                return;
            case 9:
                xwc xwcVar = (xwc) this.b;
                az7[] az7VarArr = (az7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (xwcVar == null) {
                    az7 az7Var = az7VarArr[0];
                    if (az7Var != null) {
                        az7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(wx1.oa(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 10:
                az7[] az7VarArr2 = (az7[]) this.b;
                az7VarArr2[0].setOnDismissListener(new ch((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                az7VarArr2[0].dismiss();
                return;
            case 11:
                xwc xwcVar2 = (xwc) this.b;
                az7[] az7VarArr3 = (az7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (xwcVar2 == null) {
                    az7 az7Var2 = az7VarArr3[0];
                    if (az7Var2 != null) {
                        az7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(wx1.oa(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((vwc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 13:
                edd eddVar = (edd) this.b;
                add addVar = (add) this.c;
                eddVar.b = addVar;
                addVar.m(eddVar.c);
                eddVar.k0 = Float.NaN;
                eddVar.b(eddVar.g0, eddVar.j0);
                eddVar.e.setVisibility(0);
                ((bdd) this.d).run();
                gc9 gc9Var = eddVar.d;
                if (gc9Var != null) {
                    eddVar.d = null;
                    gc9Var.run();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((ah5) this.c, (cxc) this.d);
                return;
            case 15:
                ((vwc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 16:
                ((vwc) this.b).a((String) this.c, (String) this.d);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((ah5) this.c, (vwc) this.d);
                return;
            case 18:
                cfd cfdVar = (cfd) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                cfdVar.C = false;
                dfd dfdVar = cfdVar.d0;
                boolean z = dfdVar.e1;
                kdd kddVar = dfdVar.c;
                if (z) {
                    return;
                }
                if (cfdVar.u == null) {
                    cfdVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                    if (kddVar.isShown() && kddVar.getAlpha() > 0.0f) {
                        afd afdVar = cfdVar.r;
                        afdVar.a(0.0f);
                        afdVar.b = 1.0f;
                    }
                }
                cfdVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                if (bitmap != null && cfdVar.w == null) {
                    cfdVar.w = bitmap;
                }
                if (cfdVar.D) {
                    cfdVar.c();
                }
                dfdVar.h0();
                return;
            case 19:
                pfd pfdVar = (pfd) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pfdVar.getResourceProvider(), pfdVar.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131742574, null);
                alertDialog$Builder.a.X = uo6.M0(2131742577, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131742579, null), new jk8(pfdVar, (c) this.c, (re5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                zhd zhdVar = (zhd) this.c;
                cn.g3(new yhd((aid) this.b, zhdVar, did.e(zhdVar.a, new zqb((File) this.d, (byte) 5))));
                return;
            case 21:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        rk4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    rk4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = cjd.a;
                    rk4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    cjd.d = null;
                    h01 h01Var = cjd.c;
                    if (h01Var != null) {
                        h01Var.dismiss();
                        cjd.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = k09.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                rk4.b(p.toString());
                BigInteger bigInteger2 = cjd.a;
                if (bArr.length != 272) {
                    rk4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                pq2 pq2Var = cjd.d;
                if (pq2Var != null && Arrays.equals((byte[]) pq2Var.b, copyOfRange)) {
                    rk4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                rk4.b("wear-auth: new session " + cjd.c(copyOfRange) + " from " + str3);
                cjd.d = new pq2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    z6c resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    h01 h01Var2 = cjd.c;
                    if (h01Var2 != null) {
                        h01Var2.dismiss();
                        cjd.c = null;
                    }
                    h01 h = hd9.h(1, resourceProvider, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    h.Q = frameLayout;
                    int i10 = yuc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (yuc.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new zea((byte) 24));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = cn.M(14.0f);
                    int i12 = d7c.c5;
                    Drawable Z = d7c.Z(M, d7c.u0(i12, resourceProvider));
                    b8c M2 = f8c.M(i12);
                    frameLayout3.setBackground(Z);
                    f8c.j(frameLayout3, Z, M2, null, resourceProvider);
                    yg0 yg0Var = new yg0(context2);
                    yg0Var.setRoundRadius(cn.M(14.0f));
                    yg0Var.getImageReceiver().E0 = true;
                    le0 le0Var = new le0((z6c) null);
                    int[] iArr6 = {yuc.w0};
                    TLRPC.User f3 = yuc.h(iArr6[0]).f();
                    le0Var.q(f3);
                    yg0Var.g(f3, le0Var);
                    frameLayout3.addView(yg0Var, eff.e(28, 28, 115));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    f8c.s(imageView, d7c.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(2131230877);
                    frameLayout3.addView(imageView, eff.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout2.addView(frameLayout3, eff.e(52, 28, 17));
                    frameLayout2.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                    frameLayout.addView(frameLayout2, eff.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    slf.a(frameLayout2);
                    if (arrayList.size() <= 1) {
                        frameLayout2.setVisibility(8);
                    }
                    LinearLayout j = hd9.j(context2, 1);
                    frameLayout.addView(j, eff.e(-1, -1, 119));
                    yg0 yg0Var2 = new yg0(context2);
                    j.addView(yg0Var2, eff.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    i57.e0(i10).g2(yg0Var2, "Utya3D", "😎", "130_130");
                    int i13 = d7c.d5;
                    TextView b = eof.b(context2, 20.0f, i13, true, resourceProvider);
                    hd9.p(b, 17, null, 2131742290);
                    j.addView(b, eff.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = eof.b(context2, 14.0f, i13, false, null);
                    hd9.p(b2, 17, null, 2131742291);
                    j.addView(b2, eff.t(-1, -2, 49, 32, 0, 32, 24));
                    d81 g = bxb.g(24, resourceProvider, context2, true);
                    g.setText(uo6.M0(2131747819, null));
                    j.addView(g, eff.t(-1, 48, 7, 12, 12, 12, 8));
                    int i14 = d7c.U6;
                    h.p0(i14);
                    h.H(i14);
                    frameLayout2.setOnClickListener(new sh(h, frameLayout3, arrayList, iArr6, le0Var, yg0Var, (byte) 5));
                    g.setOnClickListener(new i1c(g, iArr6, (byte) 25));
                    cjd.c = h;
                    h.show();
                    return;
                }
                return;
            case 22:
                jkd jkdVar = (jkd) this.b;
                ikd ikdVar = (ikd) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                jkdVar.getClass();
                if (jkd.f != null) {
                    boolean z2 = (ikdVar.d <= 0 || ikdVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        jkdVar.d.put(ikdVar.b, bitmap2);
                        if (z2) {
                            int i15 = ikdVar.d;
                            int i16 = ikdVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    ikdVar.d = bitmap2.getWidth();
                                    ikdVar.e = bitmap2.getHeight();
                                } else {
                                    ikdVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * ikdVar.e);
                                }
                            } else if (i16 == 0) {
                                ikdVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * ikdVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) jkd.f.remove(ikdVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj5 = arrayList2.get(i3);
                            i3++;
                            Pair pair = (Pair) obj5;
                            ((ImageReceiver) pair.first).e0(bitmap2);
                            if (z2 && (obj2 = pair.second) != null) {
                                ((Runnable) obj2).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 23:
                a();
                return;
            default:
                ((x) this.b).q((jnd) this.c, (String) this.d);
                return;
        }
    }
}
