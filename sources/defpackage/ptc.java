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
public final class ptc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ptc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        bdd bddVar = (bdd) this.b;
        WebView webView = (WebView) this.c;
        d26 d26Var = (d26) this.d;
        synchronized (bddVar.a) {
            if (!bddVar.u && bddVar.o == webView && bddVar.p == d26Var && !bddVar.r) {
                if (bddVar.s) {
                    zf4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    bddVar.q();
                    return;
                }
                bddVar.s = true;
                zf4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                bddVar.h();
            }
        }
    }

    @Override
    public final void run() {
        fn fnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fn fnVar2;
        int i;
        int i2;
        EGLContext eglCreateContext;
        Object obj2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                is4 is4Var = (is4) this.c;
                String str = spc.a;
                o94 o94Var = ((j94) ((qtc) ((zob) this.b).c)).a;
                o94Var.S = is4Var;
                uc3 uc3Var = o94Var.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1017, new qc3(U, is4Var, (mc3) this.d, (byte) 19));
                return;
            case 1:
                final km8 km8Var = (km8) this.b;
                Uri uri = (Uri) this.c;
                fc7 fc7Var = (fc7) this.d;
                km8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = uf4.I(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (uf4.I(intValue).V(uf4.t(null, tL_document))) {
                        File B = uf4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, j47.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        uf4.I(intValue);
                        absolutePath = uf4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    fnVar = new fn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    km8Var.b = fnVar;
                } else {
                    fnVar = new fn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    km8Var.b = fnVar;
                }
                km8Var.c = fnVar.d[4];
                float f = km8Var.h;
                if (f != 0.0f) {
                    km8Var.e(fc7Var, f, km8Var.r);
                    km8Var.h = 0.0f;
                }
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        km8 km8Var2 = km8Var;
                        switch (b) {
                            case 0:
                                km8Var2.a = true;
                                km8Var2.e = null;
                                if (km8Var2.b != null) {
                                    km8Var2.s = true;
                                    PhotoViewer photoViewer = km8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                km8Var2.a = true;
                                km8Var2.e = null;
                                if (km8Var2.b != null) {
                                    km8Var2.s = true;
                                    PhotoViewer photoViewer2 = km8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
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
                final km8 km8Var2 = (km8) this.b;
                btc btcVar = (btc) this.c;
                fc7 fc7Var2 = (fc7) this.d;
                km8Var2.getClass();
                if (btcVar.b()) {
                    fnVar2 = new fn(new File(btcVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    km8Var2.b = fnVar2;
                } else {
                    int i4 = znc.t0;
                    try {
                        i4 = Utilities.z(btcVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = uf4.I(i5).H.get(Utilities.z(btcVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = btcVar.g;
                    if (uf4.I(i5).V(uf4.t(null, document))) {
                        File B2 = uf4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, j47.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        uf4.I(i5);
                        absolutePath2 = uf4.M(document, null, false, true).getAbsolutePath();
                    }
                    fnVar2 = new fn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    km8Var2.b = fnVar2;
                }
                km8Var2.c = fnVar2.d[4];
                float f2 = km8Var2.h;
                if (f2 != 0.0f) {
                    km8Var2.e(fc7Var2, f2, km8Var2.r);
                    km8Var2.h = 0.0f;
                }
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        km8 km8Var22 = km8Var2;
                        switch (b) {
                            case 0:
                                km8Var22.a = true;
                                km8Var22.e = null;
                                if (km8Var22.b != null) {
                                    km8Var22.s = true;
                                    PhotoViewer photoViewer = km8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                km8Var22.a = true;
                                km8Var22.e = null;
                                if (km8Var22.b != null) {
                                    km8Var22.s = true;
                                    PhotoViewer photoViewer2 = km8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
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
                axc axcVar = (axc) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_stories_getStoriesViews tLMethod_stories_getStoriesViews = (TLMethod_stories_getStoriesViews) this.d;
                hsc hscVar = axcVar.f;
                int i6 = axcVar.b;
                axc.g = System.currentTimeMillis();
                if (tLObject != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject;
                    i = 0;
                    pk7.u1(i6).m4(tL_stories_storyViews.users, false);
                    if (!axcVar.d(tLMethod_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        axcVar.d = 0;
                        axcVar.e = false;
                        return;
                    }
                    xw7.f(i6).k(333, new Object[0]);
                } else {
                    i = 0;
                }
                axcVar.d = i;
                if (axcVar.e) {
                    bm.r(hscVar);
                    bm.h3(hscVar, 10000L);
                    return;
                }
                return;
            case 4:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (TLMethod_phone_saveCallDebug) this.d);
                return;
            case 5:
                pzb pzbVar = (pzb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                pzbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    vi6.i("Only an EGL 1.4 context can be shared");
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
                                        nm4.j("Invalid sharedContext");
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
                                        pzbVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                nm4.j("eglChooseConfig returned null");
                                return;
                            }
                            nm4.j("Unable to find any matching EGL config");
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
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ze2) this.c, (NativeInstance) this.d);
                return;
            case 8:
                ((wzc) this.b).run();
                ((g16) this.c).N((g16) this.d);
                return;
            case 9:
                xpc xpcVar = (xpc) this.b;
                ct7[] ct7VarArr = (ct7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (xpcVar == null) {
                    ct7 ct7Var = ct7VarArr[0];
                    if (ct7Var != null) {
                        ct7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(zv1.fa(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ct7[] ct7VarArr2 = (ct7[]) this.b;
                ct7VarArr2[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                ct7VarArr2[0].dismiss();
                return;
            case 11:
                xpc xpcVar2 = (xpc) this.b;
                ct7[] ct7VarArr3 = (ct7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (xpcVar2 == null) {
                    ct7 ct7Var2 = ct7VarArr3[0];
                    if (ct7Var2 != null) {
                        ct7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(zv1.fa(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((vpc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 13:
                y4d y4dVar = (y4d) this.b;
                u4d u4dVar = (u4d) this.c;
                y4dVar.b = u4dVar;
                u4dVar.m(y4dVar.c);
                y4dVar.h0 = Float.NaN;
                y4dVar.b(y4dVar.d0, y4dVar.g0);
                y4dVar.e.setVisibility(0);
                ((v4d) this.d).run();
                q69 q69Var = y4dVar.d;
                if (q69Var != null) {
                    y4dVar.d = null;
                    q69Var.run();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((ob5) this.c, (cqc) this.d);
                return;
            case 15:
                ((vpc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 16:
                ((vpc) this.b).a((String) this.c, (String) this.d);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((ob5) this.c, (vpc) this.d);
                return;
            case 18:
                w6d w6dVar = (w6d) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                w6dVar.C = false;
                x6d x6dVar = w6dVar.d0;
                boolean z = x6dVar.b1;
                f5d f5dVar = x6dVar.c;
                if (z) {
                    return;
                }
                if (w6dVar.u == null) {
                    w6dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                    if (f5dVar.isShown() && f5dVar.getAlpha() > 0.0f) {
                        v6d v6dVar = w6dVar.r;
                        v6dVar.a(0.0f);
                        v6dVar.b = 1.0f;
                    }
                }
                w6dVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                if (bitmap != null && w6dVar.w == null) {
                    w6dVar.w = bitmap;
                }
                if (w6dVar.D) {
                    w6dVar.c();
                }
                x6dVar.h0();
                return;
            case 19:
                h7d h7dVar = (h7d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h7dVar.getResourceProvider(), h7dVar.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131742602, null);
                alertDialog$Builder.a.U = wi6.M0(2131742605, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131742607, null), new ve8(h7dVar, (c) this.c, (g95) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                t9d t9dVar = (t9d) this.c;
                bm.g3(new s9d((u9d) this.b, t9dVar, w9d.e(t9dVar.a, new ekb((File) this.d, (byte) 5))));
                return;
            case 21:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        zf4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    zf4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = xad.a;
                    zf4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    xad.d = null;
                    ry0 ry0Var = xad.c;
                    if (ry0Var != null) {
                        ry0Var.dismiss();
                        xad.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = vu8.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                zf4.b(p.toString());
                BigInteger bigInteger2 = xad.a;
                if (bArr.length != 272) {
                    zf4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                ko2 ko2Var = xad.d;
                if (ko2Var != null && Arrays.equals((byte[]) ko2Var.b, copyOfRange)) {
                    zf4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                zf4.b("wear-auth: new session " + xad.c(copyOfRange) + " from " + str3);
                xad.d = new ko2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.L1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    k0c resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    ry0 ry0Var2 = xad.c;
                    if (ry0Var2 != null) {
                        ry0Var2.dismiss();
                        xad.c = null;
                    }
                    ry0 g = nu9.g(1, resourceProvider, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    g.N = frameLayout;
                    int i10 = znc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (znc.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new jla((byte) 22));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = bm.M(14.0f);
                    int i12 = p0c.c5;
                    Drawable Z = p0c.Z(M, p0c.u0(i12, resourceProvider));
                    n1c M2 = r1c.M(i12);
                    frameLayout3.setBackground(Z);
                    r1c.j(frameLayout3, Z, M2, null, resourceProvider);
                    mf0 mf0Var = new mf0(context2);
                    mf0Var.setRoundRadius(bm.M(14.0f));
                    mf0Var.getImageReceiver().B0 = true;
                    ad0 ad0Var = new ad0((k0c) null);
                    int[] iArr6 = {znc.t0};
                    TLRPC.User f3 = znc.h(iArr6[0]).f();
                    ad0Var.q(f3);
                    mf0Var.g(f3, ad0Var);
                    frameLayout3.addView(mf0Var, n6f.e(28, 28, 115));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    r1c.s(imageView, p0c.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(2131230876);
                    frameLayout3.addView(imageView, n6f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout2.addView(frameLayout3, n6f.e(52, 28, 17));
                    frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                    frameLayout.addView(frameLayout2, n6f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    bdf.a(frameLayout2);
                    if (arrayList.size() <= 1) {
                        frameLayout2.setVisibility(8);
                    }
                    LinearLayout i13 = nu9.i(context2, 1);
                    frameLayout.addView(i13, n6f.e(-1, -1, 119));
                    mf0 mf0Var2 = new mf0(context2);
                    i13.addView(mf0Var2, n6f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    uz6.e0(i10).g2(mf0Var2, "Utya3D", "😎", "130_130");
                    int i14 = p0c.d5;
                    TextView b = sef.b(context2, 20.0f, i14, true, resourceProvider);
                    nu9.q(b, 17, null, 2131742318);
                    i13.addView(b, n6f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = sef.b(context2, 14.0f, i14, false, null);
                    nu9.q(b2, 17, null, 2131742319);
                    i13.addView(b2, n6f.t(-1, -2, 49, 32, 0, 32, 24));
                    l61 i15 = m0c.i(24, resourceProvider, context2, true);
                    i15.setText(wi6.M0(2131747847, null));
                    i13.addView(i15, n6f.t(-1, 48, 7, 12, 12, 12, 8));
                    int i16 = p0c.U6;
                    g.q0(i16);
                    g.H(i16);
                    frameLayout2.setOnClickListener(new rg(g, frameLayout3, arrayList, iArr6, ad0Var, mf0Var, (byte) 5));
                    i15.setOnClickListener(new sub(i15, iArr6, (byte) 25));
                    xad.c = g;
                    g.show();
                    return;
                }
                return;
            case 22:
                dcd dcdVar = (dcd) this.b;
                ccd ccdVar = (ccd) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                dcdVar.getClass();
                if (dcd.f != null) {
                    boolean z2 = (ccdVar.d <= 0 || ccdVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        dcdVar.d.put(ccdVar.b, bitmap2);
                        if (z2) {
                            int i17 = ccdVar.d;
                            int i18 = ccdVar.e;
                            if (i17 == 0) {
                                if (i18 == 0) {
                                    ccdVar.d = bitmap2.getWidth();
                                    ccdVar.e = bitmap2.getHeight();
                                } else {
                                    ccdVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * ccdVar.e);
                                }
                            } else if (i18 == 0) {
                                ccdVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * ccdVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) dcd.f.remove(ccdVar.b);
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
            case 23:
                a();
                return;
            default:
                ((x) this.b).q((cfd) this.c, (String) this.d);
                return;
        }
    }
}
