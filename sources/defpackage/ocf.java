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
public final class ocf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ocf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        iwf iwfVar = (iwf) this.b;
        WebView webView = (WebView) this.c;
        f26 f26Var = (f26) this.d;
        synchronized (iwfVar.a) {
            if (!iwfVar.u && iwfVar.o == webView && iwfVar.p == f26Var && !iwfVar.r) {
                if (iwfVar.s) {
                    tg4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    iwfVar.q();
                    return;
                }
                iwfVar.s = true;
                tg4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                iwfVar.h();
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
        wie wieVar;
        Object obj2;
        boolean z2 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                dt4 dt4Var = (dt4) this.c;
                String str = t7f.a;
                ea4 ea4Var = ((y94) ((pcf) ((cj9) this.b).c)).a;
                ea4Var.S = dt4Var;
                ic3 ic3Var = ea4Var.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1017, new ec3(U, dt4Var, (ac3) this.d, (byte) 23));
                return;
            case 1:
                final jk8 jk8Var = (jk8) this.b;
                Uri uri = (Uri) this.c;
                xa7 xa7Var = (xa7) this.d;
                jk8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.A(uri.getQueryParameter("account")).intValue();
                    Object obj3 = og4.I(intValue).K.get(Utilities.A(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.B(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.B(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.B(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.A(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.w(uri.getQueryParameter("reference"));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (og4.I(intValue).V(og4.t(null, tL_document))) {
                        File B = og4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, ss6.r(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        og4.I(intValue);
                        absolutePath = og4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    rnVar = new rn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    jk8Var.b = rnVar;
                } else {
                    rnVar = new rn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    jk8Var.b = rnVar;
                }
                jk8Var.c = rnVar.d[4];
                float f = jk8Var.h;
                if (f != 0.0f) {
                    jk8Var.e(xa7Var, f, jk8Var.r);
                    jk8Var.h = 0.0f;
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jk8 jk8Var2 = jk8Var;
                        switch (b) {
                            case 0:
                                jk8Var2.a = true;
                                jk8Var2.e = null;
                                if (jk8Var2.b != null) {
                                    jk8Var2.s = true;
                                    PhotoViewer photoViewer = jk8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jk8Var2.a = true;
                                jk8Var2.e = null;
                                if (jk8Var2.b != null) {
                                    jk8Var2.s = true;
                                    PhotoViewer photoViewer2 = jk8Var2.Q.a;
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
                final jk8 jk8Var2 = (jk8) this.b;
                bcf bcfVar = (bcf) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                jk8Var2.getClass();
                if (bcfVar.b()) {
                    rnVar2 = new rn(new File(bcfVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    jk8Var2.b = rnVar2;
                } else {
                    int i4 = b6f.w0;
                    try {
                        i4 = Utilities.A(bcfVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = og4.I(i5).K.get(Utilities.A(bcfVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = bcfVar.g;
                    if (og4.I(i5).V(og4.t(null, document))) {
                        File B2 = og4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, ss6.r(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        og4.I(i5);
                        absolutePath2 = og4.M(document, null, false, true).getAbsolutePath();
                    }
                    rnVar2 = new rn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    jk8Var2.b = rnVar2;
                }
                jk8Var2.c = rnVar2.d[4];
                float f2 = jk8Var2.h;
                if (f2 != 0.0f) {
                    jk8Var2.e(xa7Var2, f2, jk8Var2.r);
                    jk8Var2.h = 0.0f;
                }
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jk8 jk8Var22 = jk8Var2;
                        switch (b) {
                            case 0:
                                jk8Var22.a = true;
                                jk8Var22.e = null;
                                if (jk8Var22.b != null) {
                                    jk8Var22.s = true;
                                    PhotoViewer photoViewer = jk8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jk8Var22.a = true;
                                jk8Var22.e = null;
                                if (jk8Var22.b != null) {
                                    jk8Var22.s = true;
                                    PhotoViewer photoViewer2 = jk8Var22.Q.a;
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
                fgf fgfVar = (fgf) this.b;
                TLObject tLObject = (TLObject) this.c;
                oae oaeVar = (oae) this.d;
                dwe dweVar = fgfVar.f;
                int i6 = fgfVar.b;
                fgf.g = System.currentTimeMillis();
                if (tLObject != null) {
                    whd whdVar = (whd) tLObject;
                    i = 0;
                    gj7.w1(i6).q4(whdVar.users, false);
                    if (!fgfVar.d(oaeVar.id, whdVar)) {
                        fgfVar.d = 0;
                        fgfVar.e = false;
                        return;
                    }
                    yv7.f(i6).k(334, new Object[0]);
                } else {
                    i = 0;
                }
                fgfVar.d = i;
                if (fgfVar.e) {
                    nm.r(dweVar);
                    nm.i3(dweVar, 10000L);
                    return;
                }
                return;
            case 4:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (n8e) this.d);
                return;
            case 5:
                cie cieVar = (cie) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                cieVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ji6.l("Only an EGL 1.4 context can be shared");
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
                                        fn4.g("Invalid sharedContext");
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
                                        cieVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                fn4.g("eglChooseConfig returned null");
                                return;
                            }
                            fn4.g("Unable to find any matching EGL config");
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
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((ne2) this.c, (NativeInstance) this.d);
                return;
            case 8:
                ((djf) this.b).run();
                ((g16) this.c).N((g16) this.d);
                return;
            case 9:
                y7f y7fVar = (y7f) this.b;
                fs7[] fs7VarArr = (fs7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (y7fVar == null) {
                    fs7 fs7Var = fs7VarArr[0];
                    if (fs7Var != null) {
                        fs7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(yv1.ra(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 10:
                fs7[] fs7VarArr2 = (fs7[]) this.b;
                fs7VarArr2[0].setOnDismissListener(new yg((qzc) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                fs7VarArr2[0].dismiss();
                return;
            case 11:
                y7f y7fVar2 = (y7f) this.b;
                fs7[] fs7VarArr3 = (fs7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (y7fVar2 == null) {
                    fs7 fs7Var2 = fs7VarArr3[0];
                    if (fs7Var2 != null) {
                        fs7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(yv1.ra(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((w7f) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 13:
                iof iofVar = (iof) this.b;
                eof eofVar = (eof) this.c;
                iofVar.b = eofVar;
                eofVar.m(iofVar.c);
                iofVar.k0 = Float.NaN;
                iofVar.b(iofVar.g0, iofVar.j0);
                iofVar.e.setVisibility(0);
                ((fof) this.d).run();
                f49 f49Var = iofVar.d;
                if (f49Var != null) {
                    iofVar.d = null;
                    f49Var.run();
                    return;
                }
                return;
            case 14:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((rc5) this.c, (d8f) this.d);
                return;
            case 15:
                ((w7f) this.b).a((Long) this.c, (String) this.d);
                return;
            case 16:
                ((w7f) this.b).a((String) this.c, (String) this.d);
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((rc5) this.c, (w7f) this.d);
                return;
            case 18:
                gqf gqfVar = (gqf) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                gqfVar.C = false;
                hqf hqfVar = gqfVar.d0;
                boolean z3 = hqfVar.e1;
                oof oofVar = hqfVar.c;
                if (!z3) {
                    if (gqfVar.u == null) {
                        gqfVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (oofVar.isShown() && oofVar.getAlpha() > 0.0f) {
                            eqf eqfVar = gqfVar.r;
                            eqfVar.a(0.0f);
                            eqfVar.b = 1.0f;
                        }
                    }
                    gqfVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && gqfVar.w == null) {
                        gqfVar.w = bitmap;
                    }
                    if (gqfVar.D) {
                        gqfVar.c();
                    }
                    hqfVar.h0();
                    return;
                }
                return;
            case 19:
                sqf sqfVar = (sqf) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar.getResourceProvider(), sqfVar.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131742574, null);
                alertDialog$Builder.a.X = ki6.M0(2131742577, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131742579, null), new bd8(sqfVar, (c) this.c, (la5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                btf btfVar = (btf) this.c;
                nm.h3(new atf((ctf) this.b, btfVar, etf.e(btfVar.a, new hgb((File) this.d, (byte) 5))));
                return;
            case 21:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        tg4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    tg4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = cuf.a;
                    tg4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    cuf.d = null;
                    dz0 dz0Var = cuf.c;
                    if (dz0Var != null) {
                        dz0Var.dismiss();
                        cuf.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = vs8.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                tg4.b(p.toString());
                BigInteger bigInteger2 = cuf.a;
                if (bArr.length != 272) {
                    tg4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                un2 un2Var = cuf.d;
                if (un2Var != null && Arrays.equals((byte[]) un2Var.b, copyOfRange)) {
                    tg4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                tg4.b("wear-auth: new session " + cuf.c(copyOfRange) + " from " + str3);
                cuf.d = new un2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        wieVar = T3.getResourceProvider();
                    } else {
                        wieVar = null;
                    }
                    dz0 dz0Var2 = cuf.c;
                    if (dz0Var2 != null) {
                        dz0Var2.dismiss();
                        cuf.c = null;
                    }
                    dz0 h = g59.h(1, wieVar, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    h.Q = frameLayout;
                    int i10 = b6f.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (b6f.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new v5a((byte) 25));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context2);
                        FrameLayout frameLayout3 = new FrameLayout(context2);
                        int M = nm.M(14.0f);
                        int i12 = aje.c5;
                        Drawable Z = aje.Z(M, aje.u0(i12, wieVar));
                        yje M2 = cke.M(i12);
                        frameLayout3.setBackground(Z);
                        cke.j(frameLayout3, Z, M2, null, wieVar);
                        cg0 cg0Var = new cg0(context2);
                        cg0Var.setRoundRadius(nm.M(14.0f));
                        cg0Var.getImageReceiver().E0 = true;
                        sd0 sd0Var = new sd0((wie) null);
                        int[] iArr6 = {b6f.w0};
                        qzc f3 = b6f.h(iArr6[0]).f();
                        sd0Var.p(f3);
                        cg0Var.g(f3, sd0Var);
                        frameLayout3.addView(cg0Var, nqh.e(28, 28, 115));
                        ImageView imageView = new ImageView(context2);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        cke.s(imageView, aje.l5, wieVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230877);
                        frameLayout3.addView(imageView, nqh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, nqh.e(52, 28, 17));
                        frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, nqh.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        cxh.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = g59.j(context2, 1);
                        frameLayout.addView(j, nqh.e(-1, -1, 119));
                        cg0 cg0Var2 = new cg0(context2);
                        j.addView(cg0Var2, nqh.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        sy6.e0(i10).g2(cg0Var2, "Utya3D", "😎", "130_130");
                        int i13 = aje.d5;
                        TextView b = c0i.b(context2, 20.0f, i13, true, wieVar);
                        g59.p(b, 17, null, 2131742290);
                        j.addView(b, nqh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = c0i.b(context2, 14.0f, i13, false, null);
                        g59.p(b2, 17, null, 2131742291);
                        j.addView(b2, nqh.t(-1, -2, 49, 32, 0, 32, 24));
                        v61 h2 = emb.h(24, wieVar, context2, true);
                        h2.setText(ki6.M0(2131747819, null));
                        j.addView(h2, nqh.t(-1, 48, 7, 12, 12, 12, 8));
                        int i14 = aje.U6;
                        h.q0(i14);
                        h.F(i14);
                        frameLayout2.setOnClickListener(new oh(h, frameLayout3, arrayList, iArr6, sd0Var, cg0Var, (byte) 5));
                        h2.setOnClickListener(new lde(h2, iArr6, (byte) 25));
                        cuf.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                jvf jvfVar = (jvf) this.b;
                ivf ivfVar = (ivf) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                jvfVar.getClass();
                if (jvf.f != null) {
                    if ((ivfVar.d > 0 && ivfVar.e > 0) || bitmap2 == null) {
                        z2 = false;
                    }
                    if (bitmap2 != null) {
                        jvfVar.d.put(ivfVar.b, bitmap2);
                        if (z2) {
                            int i15 = ivfVar.d;
                            int i16 = ivfVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    ivfVar.d = bitmap2.getWidth();
                                    ivfVar.e = bitmap2.getHeight();
                                } else {
                                    ivfVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * ivfVar.e);
                                }
                            } else if (i16 == 0) {
                                ivfVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * ivfVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) jvf.f.remove(ivfVar.b);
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
                ((x) this.b).q((iyf) this.c, (String) this.d);
                return;
        }
    }
}
