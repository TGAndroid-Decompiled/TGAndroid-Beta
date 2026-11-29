package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class c9c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c9c(jmc jmcVar, TLObject tLObject, TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews) {
        this.a = (byte) 12;
        this.b = jmcVar;
        this.d = tLObject;
        this.c = tL_stories_getStoriesViews;
    }

    @Override
    public final void run() {
        int i;
        ln lnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        ln lnVar2;
        boolean z;
        EGLContext eglCreateContext;
        EGLContext eGLContext = null;
        int i2 = 1;
        switch (this.a) {
            case 0:
                d9c d9cVar = (d9c) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                SparseArray sparseArray = d9cVar.f;
                ArrayList arrayList = d9cVar.e;
                ArrayList arrayList2 = d9cVar.n;
                SparseArray sparseArray2 = d9cVar.d;
                d9cVar.r = false;
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_featuredStickers)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList3 = ((TLRPC.TL_messages_featuredStickers) tLObject).sets;
                    if (arrayList3.size() < 40) {
                        d9cVar.s = true;
                    }
                    if (!arrayList3.isEmpty()) {
                        if (arrayList2.isEmpty()) {
                            int i3 = d9cVar.x;
                            d9cVar.x = i3 + 1;
                            sparseArray2.put(i3, -1);
                        }
                        arrayList2.addAll(arrayList3);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList3.get(i4);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList.add(stickerSetCovered);
                                sparseArray.put(d9cVar.x, stickerSetCovered);
                                int i5 = d9cVar.x;
                                d9cVar.x = i5 + 1;
                                int i6 = size + 1;
                                sparseArray2.put(i5, Integer.valueOf(size));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i = (int) Math.ceil(stickerSetCovered.covers.size() / d9cVar.w);
                                    for (int i7 = 0; i7 < stickerSetCovered.covers.size(); i7++) {
                                        sparseArray2.put(d9cVar.x + i7, stickerSetCovered.covers.get(i7));
                                    }
                                } else {
                                    sparseArray2.put(d9cVar.x, stickerSetCovered.cover);
                                    i = 1;
                                }
                                int i8 = 0;
                                while (true) {
                                    int i9 = d9cVar.w * i;
                                    int i10 = d9cVar.x;
                                    if (i8 < i9) {
                                        sparseArray.put(i10 + i8, stickerSetCovered);
                                        i8++;
                                    } else {
                                        d9cVar.x = i9 + i10;
                                        size = i6;
                                    }
                                }
                            }
                        }
                        d9cVar.f();
                        return;
                    }
                    return;
                }
                d9cVar.s = true;
                return;
            case 1:
                dfc dfcVar = (dfc) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ky9 ky9Var = dfcVar.f;
                if (dfcVar.n) {
                    dfcVar.h = null;
                    dfcVar.d = arrayList4;
                    dfcVar.e = arrayList5;
                    ky9Var.f(arrayList4, null);
                    if (dfcVar.n && !ky9Var.e()) {
                        dfcVar.w.f.e(false, true);
                    }
                    dfcVar.f();
                    return;
                }
                return;
            case 2:
                v96 v96Var = (v96) this.b;
                zda zdaVar = (zda) this.c;
                try {
                    try {
                        zdaVar.n(((ny) this.d).apply(pqe.a(v96Var)));
                        return;
                    } catch (Throwable th) {
                        zdaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    zdaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    zdaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    zdaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    zdaVar.m(e);
                    return;
                }
            case 3:
                zda zdaVar2 = (zda) this.b;
                mp6 mp6Var = (mp6) this.c;
                zca zcaVar = (zca) this.d;
                try {
                    if (!(zdaVar2.a instanceof i2)) {
                        mp6Var.run();
                        zdaVar2.l(zcaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    zdaVar2.m(th2);
                    return;
                }
            case 4:
                int[] iArr = (int[]) this.b;
                Runnable runnable = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i11 = iArr[0] + 1;
                iArr[0] = i11;
                if (i11 == ((rfc[]) this.c).length) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                ((VideoAds) this.b).lambda$show$3((v31) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 6:
                ((VideoAds) this.b).lambda$show$5((v31) this.c, (boolean[]) this.d);
                return;
            case 7:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 8:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 9:
                np4 np4Var = (np4) this.c;
                String str = ifc.a;
                v74 v74Var = ((q74) ((xic) ((ufb) this.b).c)).a;
                v74Var.S = np4Var;
                mb3 mb3Var = v74Var.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1017, new ib3(U, np4Var, (eb3) this.d, (byte) 19));
                return;
            case 10:
                final je8 je8Var = (je8) this.b;
                Uri uri = (Uri) this.c;
                s67 s67Var = (s67) this.d;
                je8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj2 = ad4.G(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (ad4.G(intValue).S(ad4.r(null, tL_document))) {
                        File z2 = ad4.z(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(z2, ow6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        ad4.G(intValue);
                        absolutePath = ad4.J(tL_document, null, false, true).getAbsolutePath();
                    }
                    lnVar = new ln(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj2, 0L, intValue, true);
                    je8Var.b = lnVar;
                } else {
                    ln lnVar3 = new ln(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    je8Var.b = lnVar3;
                    lnVar = lnVar3;
                }
                je8Var.c = lnVar.d[4];
                float f = je8Var.h;
                if (f != 0.0f) {
                    je8Var.e(s67Var, f, je8Var.r);
                    je8Var.h = 0.0f;
                }
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        je8 je8Var2 = je8Var;
                        switch (b) {
                            case 0:
                                je8Var2.a = true;
                                je8Var2.e = null;
                                if (je8Var2.b != null) {
                                    je8Var2.s = true;
                                    PhotoViewer photoViewer = je8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                je8Var2.a = true;
                                je8Var2.e = null;
                                if (je8Var2.b != null) {
                                    je8Var2.s = true;
                                    PhotoViewer photoViewer2 = je8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 11:
                final je8 je8Var2 = (je8) this.b;
                lic licVar = (lic) this.c;
                s67 s67Var2 = (s67) this.d;
                je8Var2.getClass();
                if (licVar.b()) {
                    lnVar2 = new ln(new File(licVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    je8Var2.b = lnVar2;
                } else {
                    int i12 = aec.t0;
                    try {
                        i12 = Utilities.z(licVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        fd4.g(e4, true);
                    }
                    int i13 = i12;
                    try {
                        obj = ad4.G(i13).H.get(Utilities.z(licVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        fd4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = licVar.g;
                    if (ad4.G(i13).S(ad4.r(null, document))) {
                        File z3 = ad4.z(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(z3, ow6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        ad4.G(i13);
                        absolutePath2 = ad4.J(document, null, false, true).getAbsolutePath();
                    }
                    ln lnVar4 = new ln(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i13, true);
                    je8Var2.b = lnVar4;
                    lnVar2 = lnVar4;
                }
                je8Var2.c = lnVar2.d[4];
                float f2 = je8Var2.h;
                if (f2 != 0.0f) {
                    je8Var2.e(s67Var2, f2, je8Var2.r);
                    je8Var2.h = 0.0f;
                }
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        je8 je8Var22 = je8Var2;
                        switch (b) {
                            case 0:
                                je8Var22.a = true;
                                je8Var22.e = null;
                                if (je8Var22.b != null) {
                                    je8Var22.s = true;
                                    PhotoViewer photoViewer = je8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.e9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                je8Var22.a = true;
                                je8Var22.e = null;
                                if (je8Var22.b != null) {
                                    je8Var22.s = true;
                                    PhotoViewer photoViewer2 = je8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.e9;
                                    if (photoViewer2.u3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 12:
                jmc jmcVar = (jmc) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.c;
                l0c l0cVar = jmcVar.f;
                int i14 = jmcVar.b;
                jmc.g = System.currentTimeMillis();
                if (tLObject2 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject2;
                    ye7.t1(i14).k4(tL_stories_storyViews.users, false);
                    if (!jmcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        jmcVar.d = 0;
                        jmcVar.e = false;
                        return;
                    }
                    op7.f(i14).k(328, new Object[0]);
                }
                jmcVar.d = 0;
                if (jmcVar.e) {
                    hm.r(l0cVar);
                    hm.d3(l0cVar, 10000L);
                    return;
                }
                return;
            case 13:
                VoIPDebugToSend.c((VoIPDebugToSend) this.b, (File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 14:
                bqb bqbVar = (bqb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                bqbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    no5.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                if (context != null) {
                    eGLContext = ((EglBase14.Context) context).getRawContext();
                }
                ?? obj3 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj3.d = eGLSurface;
                obj3.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr3 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                        obj3.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr4 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                            if (iArr4[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj3.b = eGLConfig;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < iArr2.length - 1) {
                                            if (iArr2[i15] == 12352) {
                                                int i16 = iArr2[i15 + 1];
                                                if (i16 != 4) {
                                                    if (i16 == 64) {
                                                        i2 = 3;
                                                    }
                                                } else {
                                                    i2 = 2;
                                                }
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i2);
                                    EGLDisplay eGLDisplay = obj3.c;
                                    EGLConfig eGLConfig2 = obj3.b;
                                    if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
                                        qj4.k("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr5 = {12440, i2, 12344};
                                    if (eGLContext == null) {
                                        eGLContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, eGLContext, iArr5, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj3.a = eglCreateContext;
                                        bqbVar.r = obj3;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                qj4.k("eglChooseConfig returned null");
                                return;
                            }
                            qj4.k("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 15:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 16:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((be2) this.c, (NativeInstance) this.d);
                return;
            case 17:
                ((gwa) this.b).run();
                ((bw5) this.c).L((bw5) this.d);
                return;
            case 18:
                mfc mfcVar = (mfc) this.b;
                pn7[] pn7VarArr = (pn7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (mfcVar == null) {
                    pn7 pn7Var = pn7VarArr[0];
                    if (pn7Var != null) {
                        pn7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(zv1.ha(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                pn7[] pn7VarArr2 = (pn7[]) this.b;
                pn7VarArr2[0].setOnDismissListener(new hg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                pn7VarArr2[0].dismiss();
                return;
            case 20:
                mfc mfcVar2 = (mfc) this.b;
                pn7[] pn7VarArr3 = (pn7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (mfcVar2 == null) {
                    pn7 pn7Var2 = pn7VarArr3[0];
                    if (pn7Var2 != null) {
                        pn7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(zv1.ha(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((kfc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 22:
                euc eucVar = (euc) this.b;
                auc aucVar = (auc) this.c;
                eucVar.b = aucVar;
                aucVar.m(eucVar.c);
                eucVar.h0 = Float.NaN;
                eucVar.b(eucVar.d0, eucVar.g0);
                eucVar.e.setVisibility(0);
                ((buc) this.d).run();
                dy8 dy8Var = eucVar.d;
                if (dy8Var != null) {
                    eucVar.d = null;
                    dy8Var.run();
                    return;
                }
                return;
            case 23:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((r65) this.c, (rfc) this.d);
                return;
            case 24:
                ((kfc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 25:
                ((kfc) this.b).a((String) this.c, (String) this.d);
                return;
            case 26:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((r65) this.c, (kfc) this.d);
                return;
            case 27:
                bwc bwcVar = (bwc) this.b;
                int[] iArr6 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                bwcVar.C = false;
                cwc cwcVar = bwcVar.d0;
                boolean z4 = cwcVar.b1;
                kuc kucVar = cwcVar.c;
                if (!z4) {
                    if (bwcVar.u == null) {
                        bwcVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (kucVar.isShown() && kucVar.getAlpha() > 0.0f) {
                            awc awcVar = bwcVar.r;
                            awcVar.a(0.0f);
                            awcVar.b = 1.0f;
                        }
                    }
                    bwcVar.u.setPixels(iArr6, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && bwcVar.w == null) {
                        bwcVar.w = bitmap;
                    }
                    if (bwcVar.D) {
                        bwcVar.c();
                    }
                    cwcVar.h0();
                    return;
                }
                return;
            case 28:
                mwc mwcVar = (mwc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mwcVar.getResourceProvider(), mwcVar.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131742750, null);
                alertDialog$Builder.a.U = nd6.M0(2131742753, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131742755, null), new w68(mwcVar, (c) this.c, (s45) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            default:
                pyc pycVar = (pyc) this.c;
                hm.c3(new oyc((qyc) this.b, pycVar, syc.e(pycVar.a, new wab((File) this.d, (byte) 5))));
                return;
        }
    }

    public c9c(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
