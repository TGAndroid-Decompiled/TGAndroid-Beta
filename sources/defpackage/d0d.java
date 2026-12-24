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
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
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
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class d0d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d0d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        smd smdVar = (smd) this.b;
        WebView webView = (WebView) this.c;
        f86 f86Var = (f86) this.d;
        synchronized (smdVar.a) {
            if (!smdVar.u && smdVar.o == webView && smdVar.p == f86Var && !smdVar.r) {
                if (smdVar.s) {
                    tk4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    smdVar.q();
                    return;
                }
                smdVar.s = true;
                tk4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                smdVar.h();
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
                ((VideoAds) this.b).lambda$show$5((w51) this.c, (boolean[]) this.d);
                return;
            case 1:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 2:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 3:
                ix4 ix4Var = (ix4) this.c;
                String str = ayc.a;
                ae4 ae4Var = ((ud4) ((x2d) ((s8b) this.b).c)).a;
                ae4Var.S = ix4Var;
                nf3 nf3Var = ae4Var.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1017, new jf3(U, ix4Var, (ff3) this.d, (byte) 23));
                return;
            case 4:
                final xs8 xs8Var = (xs8) this.b;
                Uri uri = (Uri) this.c;
                fi7 fi7Var = (fi7) this.d;
                xs8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = ok4.I(intValue).K.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (ok4.I(intValue).V(ok4.t(null, tL_document))) {
                        File B = ok4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, yz6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        ok4.I(intValue);
                        absolutePath = ok4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    hoVar = new ho(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    xs8Var.b = hoVar;
                } else {
                    hoVar = new ho(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    xs8Var.b = hoVar;
                }
                xs8Var.c = hoVar.d[4];
                float f = xs8Var.h;
                if (f != 0.0f) {
                    xs8Var.e(fi7Var, f, xs8Var.r);
                    xs8Var.h = 0.0f;
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xs8 xs8Var2 = xs8Var;
                        switch (b) {
                            case 0:
                                xs8Var2.a = true;
                                xs8Var2.e = null;
                                if (xs8Var2.b != null) {
                                    xs8Var2.s = true;
                                    PhotoViewer photoViewer = xs8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xs8Var2.a = true;
                                xs8Var2.e = null;
                                if (xs8Var2.b != null) {
                                    xs8Var2.s = true;
                                    PhotoViewer photoViewer2 = xs8Var2.Q.a;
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
            case 5:
                final xs8 xs8Var2 = (xs8) this.b;
                l2d l2dVar = (l2d) this.c;
                fi7 fi7Var2 = (fi7) this.d;
                xs8Var2.getClass();
                if (l2dVar.b()) {
                    hoVar2 = new ho(new File(l2dVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    xs8Var2.b = hoVar2;
                } else {
                    int i4 = hwc.w0;
                    try {
                        i4 = Utilities.z(l2dVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = ok4.I(i5).K.get(Utilities.z(l2dVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = l2dVar.g;
                    if (ok4.I(i5).V(ok4.t(null, document))) {
                        File B2 = ok4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, yz6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        ok4.I(i5);
                        absolutePath2 = ok4.M(document, null, false, true).getAbsolutePath();
                    }
                    hoVar2 = new ho(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    xs8Var2.b = hoVar2;
                }
                xs8Var2.c = hoVar2.d[4];
                float f2 = xs8Var2.h;
                if (f2 != 0.0f) {
                    xs8Var2.e(fi7Var2, f2, xs8Var2.r);
                    xs8Var2.h = 0.0f;
                }
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xs8 xs8Var22 = xs8Var2;
                        switch (b) {
                            case 0:
                                xs8Var22.a = true;
                                xs8Var22.e = null;
                                if (xs8Var22.b != null) {
                                    xs8Var22.s = true;
                                    PhotoViewer photoViewer = xs8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xs8Var22.a = true;
                                xs8Var22.e = null;
                                if (xs8Var22.b != null) {
                                    xs8Var22.s = true;
                                    PhotoViewer photoViewer2 = xs8Var22.Q.a;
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
            case 6:
                l6d l6dVar = (l6d) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLMethod_stories_getStoriesViews tLMethod_stories_getStoriesViews = (TLMethod_stories_getStoriesViews) this.d;
                bpc bpcVar = l6dVar.f;
                int i6 = l6dVar.b;
                l6d.g = System.currentTimeMillis();
                if (tLObject != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject;
                    i = 0;
                    pq7.v1(i6).o4(tL_stories_storyViews.users, false);
                    if (!l6dVar.d(tLMethod_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        l6dVar.d = 0;
                        l6dVar.e = false;
                        return;
                    }
                    j38.f(i6).k(334, new Object[0]);
                } else {
                    i = 0;
                }
                l6dVar.d = i;
                if (l6dVar.e) {
                    cn.r(bpcVar);
                    cn.h3(bpcVar, 10000L);
                    return;
                }
                return;
            case 7:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (TLMethod_phone_saveCallDebug) this.d);
                return;
            case 8:
                m7c m7cVar = (m7c) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                m7cVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    wo6.j("Only an EGL 1.4 context can be shared");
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
                                        jr4.h("Invalid sharedContext");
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
                                        m7cVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                jr4.h("eglChooseConfig returned null");
                                return;
                            }
                            jr4.h("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 9:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 10:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((fh2) this.c, (NativeInstance) this.d);
                return;
            case 11:
                ((h9d) this.b).run();
                ((g76) this.c).N((g76) this.d);
                return;
            case 12:
                fyc fycVar = (fyc) this.b;
                oz7[] oz7VarArr = (oz7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (fycVar == null) {
                    oz7 oz7Var = oz7VarArr[0];
                    if (oz7Var != null) {
                        oz7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(yx1.na(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                oz7[] oz7VarArr2 = (oz7[]) this.b;
                oz7VarArr2[0].setOnDismissListener(new ch((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                oz7VarArr2[0].dismiss();
                return;
            case 14:
                fyc fycVar2 = (fyc) this.b;
                oz7[] oz7VarArr3 = (oz7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (fycVar2 == null) {
                    oz7 oz7Var2 = oz7VarArr3[0];
                    if (oz7Var2 != null) {
                        oz7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(yx1.na(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((dyc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 16:
                oed oedVar = (oed) this.b;
                ked kedVar = (ked) this.c;
                oedVar.b = kedVar;
                kedVar.m(oedVar.c);
                oedVar.k0 = Float.NaN;
                oedVar.b(oedVar.g0, oedVar.j0);
                oedVar.e.setVisibility(0);
                ((led) this.d).run();
                gd9 gd9Var = oedVar.d;
                if (gd9Var != null) {
                    oedVar.d = null;
                    gd9Var.run();
                    return;
                }
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((eh5) this.c, (kyc) this.d);
                return;
            case 18:
                ((dyc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 19:
                ((dyc) this.b).a((String) this.c, (String) this.d);
                return;
            case 20:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((eh5) this.c, (dyc) this.d);
                return;
            case 21:
                lgd lgdVar = (lgd) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                lgdVar.C = false;
                mgd mgdVar = lgdVar.d0;
                boolean z = mgdVar.e1;
                ved vedVar = mgdVar.c;
                if (z) {
                    return;
                }
                if (lgdVar.u == null) {
                    lgdVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                    if (vedVar.isShown() && vedVar.getAlpha() > 0.0f) {
                        kgd kgdVar = lgdVar.r;
                        kgdVar.a(0.0f);
                        kgdVar.b = 1.0f;
                    }
                }
                lgdVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                if (bitmap != null && lgdVar.w == null) {
                    lgdVar.w = bitmap;
                }
                if (lgdVar.D) {
                    lgdVar.c();
                }
                mgdVar.h0();
                return;
            case 22:
                wgd wgdVar = (wgd) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wgdVar.getResourceProvider(), wgdVar.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131742571, null);
                alertDialog$Builder.a.X = xo6.M0(2131742574, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131742576, null), new kl8(wgdVar, (c) this.c, (ve5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 23:
                jjd jjdVar = (jjd) this.c;
                cn.g3(new ijd((kjd) this.b, jjdVar, mjd.e(jjdVar.a, new yrb((File) this.d, (byte) 5))));
                return;
            case 24:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        tk4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    tk4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = lkd.a;
                    tk4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    lkd.d = null;
                    i01 i01Var = lkd.c;
                    if (i01Var != null) {
                        i01Var.dismiss();
                        lkd.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = j19.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                tk4.b(p.toString());
                BigInteger bigInteger2 = lkd.a;
                if (bArr.length != 272) {
                    tk4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                rq2 rq2Var = lkd.d;
                if (rq2Var != null && Arrays.equals((byte[]) rq2Var.b, copyOfRange)) {
                    tk4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                tk4.b("wear-auth: new session " + lkd.c(copyOfRange) + " from " + str3);
                lkd.d = new rq2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.O1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    h8c resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    i01 i01Var2 = lkd.c;
                    if (i01Var2 != null) {
                        i01Var2.dismiss();
                        lkd.c = null;
                    }
                    i01 h = dg9.h(1, resourceProvider, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    h.Q = frameLayout;
                    int i10 = hwc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (hwc.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new zfa((byte) 26));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = cn.M(14.0f);
                    int i12 = l8c.c5;
                    Drawable Z = l8c.Z(M, l8c.u0(i12, resourceProvider));
                    j9c M2 = n9c.M(i12);
                    frameLayout3.setBackground(Z);
                    n9c.j(frameLayout3, Z, M2, null, resourceProvider);
                    yg0 yg0Var = new yg0(context2);
                    yg0Var.setRoundRadius(cn.M(14.0f));
                    yg0Var.getImageReceiver().E0 = true;
                    le0 le0Var = new le0((h8c) null);
                    int[] iArr6 = {hwc.w0};
                    TLRPC.User f3 = hwc.h(iArr6[0]).f();
                    le0Var.q(f3);
                    yg0Var.g(f3, le0Var);
                    frameLayout3.addView(yg0Var, mgf.e(28, 28, 115));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    n9c.s(imageView, l8c.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(2131230877);
                    frameLayout3.addView(imageView, mgf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout2.addView(frameLayout3, mgf.e(52, 28, 17));
                    frameLayout2.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                    frameLayout.addView(frameLayout2, mgf.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    anf.a(frameLayout2);
                    if (arrayList.size() <= 1) {
                        frameLayout2.setVisibility(8);
                    }
                    LinearLayout j = dg9.j(context2, 1);
                    frameLayout.addView(j, mgf.e(-1, -1, 119));
                    yg0 yg0Var2 = new yg0(context2);
                    j.addView(yg0Var2, mgf.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    x57.e0(i10).g2(yg0Var2, "Utya3D", "😎", "130_130");
                    int i13 = l8c.d5;
                    TextView b = lpf.b(context2, 20.0f, i13, true, resourceProvider);
                    dg9.q(b, 17, null, 2131742287);
                    j.addView(b, mgf.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = lpf.b(context2, 14.0f, i13, false, null);
                    dg9.q(b2, 17, null, 2131742288);
                    j.addView(b2, mgf.t(-1, -2, 49, 32, 0, 32, 24));
                    f81 g = xyb.g(24, resourceProvider, context2, true);
                    g.setText(xo6.M0(2131747816, null));
                    j.addView(g, mgf.t(-1, 48, 7, 12, 12, 12, 8));
                    int i14 = l8c.U6;
                    h.p0(i14);
                    h.H(i14);
                    frameLayout2.setOnClickListener(new sh(h, frameLayout3, arrayList, iArr6, le0Var, yg0Var, (byte) 5));
                    g.setOnClickListener(new o2c(g, iArr6, (byte) 25));
                    lkd.c = h;
                    h.show();
                    return;
                }
                return;
            case 25:
                sld sldVar = (sld) this.b;
                rld rldVar = (rld) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                sldVar.getClass();
                if (sld.f != null) {
                    boolean z2 = (rldVar.d <= 0 || rldVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        sldVar.d.put(rldVar.b, bitmap2);
                        if (z2) {
                            int i15 = rldVar.d;
                            int i16 = rldVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    rldVar.d = bitmap2.getWidth();
                                    rldVar.e = bitmap2.getHeight();
                                } else {
                                    rldVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * rldVar.e);
                                }
                            } else if (i16 == 0) {
                                rldVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * rldVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) sld.f.remove(rldVar.b);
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
            case 26:
                a();
                return;
            default:
                ((x) this.b).q((sod) this.c, (String) this.d);
                return;
        }
    }
}
