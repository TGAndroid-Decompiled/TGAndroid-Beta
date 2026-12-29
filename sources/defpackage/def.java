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
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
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
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class def implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public def(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        d0g d0gVar = (d0g) this.b;
        WebView webView = (WebView) this.c;
        g26 g26Var = (g26) this.d;
        synchronized (d0gVar.a) {
            if (!d0gVar.u && d0gVar.o == webView && d0gVar.p == g26Var && !d0gVar.r) {
                if (d0gVar.s) {
                    ug4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    d0gVar.q();
                    return;
                }
                d0gVar.s = true;
                ug4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                d0gVar.h();
            }
        }
    }

    @Override
    public final void run() {
        rn rnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        rn rnVar2;
        int i;
        boolean z;
        EGLContext rawContext;
        int i2;
        EGLContext eglCreateContext;
        ule uleVar;
        Object obj2;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 1:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 2:
                et4 et4Var = (et4) this.c;
                String str = lbf.a;
                fa4 fa4Var = ((z94) ((lgf) ((uk9) this.b).c)).a;
                fa4Var.S = et4Var;
                jc3 jc3Var = fa4Var.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1017, new fc3(U, et4Var, (bc3) this.d, (byte) 23));
                return;
            case 3:
                final bm8 bm8Var = (bm8) this.b;
                Uri uri = (Uri) this.c;
                dc7 dc7Var = (dc7) this.d;
                bm8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.A(uri.getQueryParameter("account")).intValue();
                    Object obj3 = pg4.I(intValue).K.get(Utilities.A(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.B(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.B(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.B(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.A(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.w(uri.getQueryParameter("reference"));
                    ?? tLObject = new TLObject();
                    tLObject.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tLObject);
                    tL_document.attributes.add(new TLObject());
                    if (pg4.I(intValue).V(pg4.t(null, tL_document))) {
                        File B = pg4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, zt6.r(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        pg4.I(intValue);
                        absolutePath = pg4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    rnVar = new rn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    bm8Var.b = rnVar;
                } else {
                    rnVar = new rn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    bm8Var.b = rnVar;
                }
                bm8Var.c = rnVar.d[4];
                float f = bm8Var.h;
                if (f != 0.0f) {
                    bm8Var.e(dc7Var, f, bm8Var.r);
                    bm8Var.h = 0.0f;
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        bm8 bm8Var2 = bm8Var;
                        switch (b) {
                            case 0:
                                bm8Var2.a = true;
                                bm8Var2.e = null;
                                if (bm8Var2.b != null) {
                                    bm8Var2.s = true;
                                    PhotoViewer photoViewer = bm8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bm8Var2.a = true;
                                bm8Var2.e = null;
                                if (bm8Var2.b != null) {
                                    bm8Var2.s = true;
                                    PhotoViewer photoViewer2 = bm8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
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
            case 4:
                final bm8 bm8Var2 = (bm8) this.b;
                xff xffVar = (xff) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                bm8Var2.getClass();
                if (xffVar.b()) {
                    rnVar2 = new rn(new File(xffVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    bm8Var2.b = rnVar2;
                } else {
                    int i4 = t9f.w0;
                    try {
                        i4 = Utilities.A(xffVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = pg4.I(i5).K.get(Utilities.A(xffVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = xffVar.g;
                    if (pg4.I(i5).V(pg4.t(null, document))) {
                        File B2 = pg4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, zt6.r(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        pg4.I(i5);
                        absolutePath2 = pg4.M(document, null, false, true).getAbsolutePath();
                    }
                    rnVar2 = new rn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    bm8Var2.b = rnVar2;
                }
                bm8Var2.c = rnVar2.d[4];
                float f2 = bm8Var2.h;
                if (f2 != 0.0f) {
                    bm8Var2.e(dc7Var2, f2, bm8Var2.r);
                    bm8Var2.h = 0.0f;
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        bm8 bm8Var22 = bm8Var2;
                        switch (b) {
                            case 0:
                                bm8Var22.a = true;
                                bm8Var22.e = null;
                                if (bm8Var22.b != null) {
                                    bm8Var22.s = true;
                                    PhotoViewer photoViewer = bm8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.m9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bm8Var22.a = true;
                                bm8Var22.e = null;
                                if (bm8Var22.b != null) {
                                    bm8Var22.s = true;
                                    PhotoViewer photoViewer2 = bm8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.m9;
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
            case 5:
                ckf ckfVar = (ckf) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                lde ldeVar = (lde) this.d;
                zff zffVar = ckfVar.f;
                int i6 = ckfVar.b;
                ckf.g = System.currentTimeMillis();
                if (tLObject2 != null) {
                    qkd qkdVar = (qkd) tLObject2;
                    i = 0;
                    mk7.w1(i6).o4(qkdVar.users, false);
                    if (!ckfVar.d(ldeVar.id, qkdVar)) {
                        ckfVar.d = 0;
                        ckfVar.e = false;
                        return;
                    }
                    ex7.f(i6).k(334, new Object[0]);
                } else {
                    i = 0;
                }
                ckfVar.d = i;
                if (ckfVar.e) {
                    nm.r(zffVar);
                    nm.i3(zffVar, 10000L);
                    return;
                }
                return;
            case 6:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (kbe) this.d);
                return;
            case 7:
                ale aleVar = (ale) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                aleVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ej6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                if (context == null) {
                    rawContext = null;
                } else {
                    rawContext = ((EglBase14.Context) context).getRawContext();
                }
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
                                                if (i8 != 4) {
                                                    if (i8 == 64) {
                                                        i2 = 3;
                                                    }
                                                } else {
                                                    i2 = 2;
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
                                        gn4.h("Invalid sharedContext");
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
                                        aleVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                gn4.h("eglChooseConfig returned null");
                                return;
                            }
                            gn4.h("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 9:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((oe2) this.c, (NativeInstance) this.d);
                return;
            case 10:
                ((tmf) this.b).run();
                ((h16) this.c).N((h16) this.d);
                return;
            case 11:
                pbf pbfVar = (pbf) this.b;
                kt7[] kt7VarArr = (kt7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (pbfVar == null) {
                    kt7 kt7Var = kt7VarArr[0];
                    if (kt7Var != null) {
                        kt7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(yv1.ra(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                kt7[] kt7VarArr2 = (kt7[]) this.b;
                kt7VarArr2[0].setOnDismissListener(new yg((k2d) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                kt7VarArr2[0].dismiss();
                return;
            case 13:
                pbf pbfVar2 = (pbf) this.b;
                kt7[] kt7VarArr3 = (kt7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (pbfVar2 == null) {
                    kt7 kt7Var2 = kt7VarArr3[0];
                    if (kt7Var2 != null) {
                        kt7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(yv1.ra(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((nbf) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 15:
                csf csfVar = (csf) this.b;
                yrf yrfVar = (yrf) this.c;
                csfVar.b = yrfVar;
                yrfVar.m(csfVar.c);
                csfVar.k0 = Float.NaN;
                csfVar.b(csfVar.g0, csfVar.j0);
                csfVar.e.setVisibility(0);
                ((zrf) this.d).run();
                x59 x59Var = csfVar.d;
                if (x59Var != null) {
                    csfVar.d = null;
                    x59Var.run();
                    return;
                }
                return;
            case 16:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((tc5) this.c, (ubf) this.d);
                return;
            case 17:
                ((nbf) this.b).a((Long) this.c, (String) this.d);
                return;
            case 18:
                ((nbf) this.b).a((String) this.c, (String) this.d);
                return;
            case 19:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((tc5) this.c, (nbf) this.d);
                return;
            case 20:
                ztf ztfVar = (ztf) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                ztfVar.C = false;
                auf aufVar = ztfVar.d0;
                boolean z3 = aufVar.e1;
                isf isfVar = aufVar.c;
                if (!z3) {
                    if (ztfVar.u == null) {
                        ztfVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (isfVar.isShown() && isfVar.getAlpha() > 0.0f) {
                            ytf ytfVar = ztfVar.r;
                            ytfVar.a(0.0f);
                            ytfVar.b = 1.0f;
                        }
                    }
                    ztfVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && ztfVar.w == null) {
                        ztfVar.w = bitmap;
                    }
                    if (ztfVar.D) {
                        ztfVar.c();
                    }
                    aufVar.h0();
                    return;
                }
                return;
            case 21:
                luf lufVar = (luf) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lufVar.getResourceProvider(), lufVar.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131742539, null);
                alertDialog$Builder.a.X = fj6.M0(2131742542, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131742544, null), new ue8(lufVar, (c) this.c, (ma5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 22:
                vwf vwfVar = (vwf) this.c;
                nm.h3(new uwf((wwf) this.b, vwfVar, zwf.e(vwfVar.a, new cib((File) this.d, (byte) 5))));
                return;
            case 23:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        ug4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    ug4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = zxf.a;
                    ug4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    zxf.d = null;
                    dz0 dz0Var = zxf.c;
                    if (dz0Var != null) {
                        dz0Var.dismiss();
                        zxf.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = nu8.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ug4.b(p.toString());
                BigInteger bigInteger2 = zxf.a;
                if (bArr.length != 272) {
                    ug4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                vn2 vn2Var = zxf.d;
                if (vn2Var != null && Arrays.equals((byte[]) vn2Var.b, copyOfRange)) {
                    ug4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ug4.b("wear-auth: new session " + zxf.c(copyOfRange) + " from " + str3);
                zxf.d = new vn2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        uleVar = T3.getResourceProvider();
                    } else {
                        uleVar = null;
                    }
                    dz0 dz0Var2 = zxf.c;
                    if (dz0Var2 != null) {
                        dz0Var2.dismiss();
                        zxf.c = null;
                    }
                    dz0 h = y69.h(1, uleVar, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    h.Q = frameLayout;
                    int i10 = t9f.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (t9f.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new wxf((byte) 0));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context2);
                        FrameLayout frameLayout3 = new FrameLayout(context2);
                        int M = nm.M(14.0f);
                        int i12 = yle.c5;
                        Drawable Z = yle.Z(M, yle.u0(i12, uleVar));
                        wme M2 = ane.M(i12);
                        frameLayout3.setBackground(Z);
                        ane.j(frameLayout3, Z, M2, null, uleVar);
                        cg0 cg0Var = new cg0(context2);
                        cg0Var.setRoundRadius(nm.M(14.0f));
                        cg0Var.getImageReceiver().E0 = true;
                        sd0 sd0Var = new sd0((ule) null);
                        int[] iArr6 = {t9f.w0};
                        k2d f3 = t9f.h(iArr6[0]).f();
                        sd0Var.p(f3);
                        cg0Var.g(f3, sd0Var);
                        frameLayout3.addView(cg0Var, euh.e(28, 28, 115));
                        ImageView imageView = new ImageView(context2);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        ane.s(imageView, yle.l5, uleVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230877);
                        frameLayout3.addView(imageView, euh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, euh.e(52, 28, 17));
                        frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, euh.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        u0i.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = y69.j(context2, 1);
                        frameLayout.addView(j, euh.e(-1, -1, 119));
                        cg0 cg0Var2 = new cg0(context2);
                        j.addView(cg0Var2, euh.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        zz6.e0(i10).g2(cg0Var2, "Utya3D", "😎", "130_130");
                        int i13 = yle.d5;
                        TextView b = s3i.b(context2, 20.0f, i13, true, uleVar);
                        y69.p(b, 17, null, 2131742255);
                        j.addView(b, euh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = s3i.b(context2, 14.0f, i13, false, null);
                        y69.p(b2, 17, null, 2131742256);
                        j.addView(b2, euh.t(-1, -2, 49, 32, 0, 32, 24));
                        w61 h2 = mob.h(24, uleVar, context2, true);
                        h2.setText(fj6.M0(2131747786, null));
                        j.addView(h2, euh.t(-1, 48, 7, 12, 12, 12, 8));
                        int i14 = yle.U6;
                        h.q0(i14);
                        h.F(i14);
                        frameLayout2.setOnClickListener(new oh(h, frameLayout3, arrayList, iArr6, sd0Var, cg0Var, (byte) 5));
                        h2.setOnClickListener(new hge(h2, iArr6, (byte) 26));
                        zxf.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                fzf fzfVar = (fzf) this.b;
                ezf ezfVar = (ezf) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                fzfVar.getClass();
                if (fzf.f != null) {
                    if ((ezfVar.d > 0 && ezfVar.e > 0) || bitmap2 == null) {
                        z2 = false;
                    }
                    if (bitmap2 != null) {
                        fzfVar.d.put(ezfVar.b, bitmap2);
                        if (z2) {
                            int i15 = ezfVar.d;
                            int i16 = ezfVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    ezfVar.d = bitmap2.getWidth();
                                    ezfVar.e = bitmap2.getHeight();
                                } else {
                                    ezfVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * ezfVar.e);
                                }
                            } else if (i16 == 0) {
                                ezfVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * ezfVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) fzf.f.remove(ezfVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj5 = arrayList2.get(i3);
                            i3++;
                            Pair pair = (Pair) obj5;
                            ((ImageReceiver) pair.first).d0(bitmap2);
                            if (z2 && (obj2 = pair.second) != null) {
                                ((Runnable) obj2).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                a();
                return;
            default:
                ((x) this.b).q((c2g) this.c, (String) this.d);
                return;
        }
    }
}
