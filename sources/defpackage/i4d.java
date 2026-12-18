package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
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
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
public final class i4d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public i4d(ydd yddVar, int[] iArr, Bitmap bitmap) {
        this.a = (byte) 13;
        this.b = yddVar;
        this.d = iArr;
        this.c = bitmap;
    }

    private final void a() {
        dkd dkdVar = (dkd) this.b;
        WebView webView = (WebView) this.c;
        x66 x66Var = (x66) this.d;
        synchronized (dkdVar.a) {
            if (!dkdVar.u && dkdVar.o == webView && dkdVar.p == x66Var && !dkdVar.r) {
                if (dkdVar.s) {
                    pj4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    dkdVar.q();
                    return;
                }
                dkdVar.s = true;
                pj4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                dkdVar.h();
            }
        }
    }

    @Override
    public final void run() {
        boolean z;
        EGLContext rawContext;
        int i;
        EGLContext eglCreateContext;
        f6c f6cVar;
        Object obj;
        boolean z2 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                k5c k5cVar = (k5c) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                k5cVar.c(sb.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    nn6.k("Only an EGL 1.4 context can be shared");
                    return;
                }
                if (context == null) {
                    rawContext = null;
                } else {
                    rawContext = ((EglBase14.Context) context).getRawContext();
                }
                ?? obj2 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj2.d = eGLSurface;
                obj2.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr2 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                        obj2.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr3 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                            if (iArr3[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj2.b = eGLConfig;
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < iArr.length - 1) {
                                            if (iArr[i3] == 12352) {
                                                int i4 = iArr[i3 + 1];
                                                if (i4 != 4) {
                                                    if (i4 == 64) {
                                                        i = 3;
                                                    }
                                                } else {
                                                    i = 2;
                                                }
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                    i = 1;
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i);
                                    EGLDisplay eGLDisplay = obj2.c;
                                    EGLConfig eGLConfig2 = obj2.b;
                                    if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                                        cq4.i("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr4 = {12440, i, 12344};
                                    if (rawContext == null) {
                                        rawContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr4, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj2.a = eglCreateContext;
                                        k5cVar.r = obj2;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                cq4.i("eglChooseConfig returned null");
                                return;
                            }
                            cq4.i("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 1:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 2:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((bg2) this.c, (NativeInstance) this.d);
                return;
            case 3:
                ((u6d) this.b).run();
                ((y56) this.c).N((y56) this.d);
                return;
            case 4:
                tvc tvcVar = (tvc) this.b;
                dy7[] dy7VarArr = (dy7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (tvcVar == null) {
                    dy7 dy7Var = dy7VarArr[0];
                    if (dy7Var != null) {
                        dy7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(zw1.ka(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                dy7[] dy7VarArr2 = (dy7[]) this.b;
                dy7VarArr2[0].setOnDismissListener(new cg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                dy7VarArr2[0].dismiss();
                return;
            case 6:
                tvc tvcVar2 = (tvc) this.b;
                dy7[] dy7VarArr3 = (dy7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (tvcVar2 == null) {
                    dy7 dy7Var2 = dy7VarArr3[0];
                    if (dy7Var2 != null) {
                        dy7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(zw1.ka(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((rvc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 8:
                bcd bcdVar = (bcd) this.b;
                xbd xbdVar = (xbd) this.c;
                bcdVar.b = xbdVar;
                xbdVar.m(bcdVar.c);
                bcdVar.k0 = Float.NaN;
                bcdVar.b(bcdVar.g0, bcdVar.j0);
                bcdVar.e.setVisibility(0);
                ((ybd) this.d).run();
                ob9 ob9Var = bcdVar.d;
                if (ob9Var != null) {
                    bcdVar.d = null;
                    ob9Var.run();
                    return;
                }
                return;
            case 9:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((vf5) this.c, (yvc) this.d);
                return;
            case 10:
                ((rvc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 11:
                ((rvc) this.b).a((String) this.c, (String) this.d);
                return;
            case 12:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((vf5) this.c, (rvc) this.d);
                return;
            case 13:
                ydd yddVar = (ydd) this.b;
                int[] iArr5 = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                yddVar.C = false;
                zdd zddVar = yddVar.d0;
                boolean z3 = zddVar.e1;
                hcd hcdVar = zddVar.c;
                if (!z3) {
                    if (yddVar.u == null) {
                        yddVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (hcdVar.isShown() && hcdVar.getAlpha() > 0.0f) {
                            xdd xddVar = yddVar.r;
                            xddVar.a(0.0f);
                            xddVar.b = 1.0f;
                        }
                    }
                    yddVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && yddVar.w == null) {
                        yddVar.w = bitmap;
                    }
                    if (yddVar.D) {
                        yddVar.c();
                    }
                    zddVar.h0();
                    return;
                }
                return;
            case 14:
                jed jedVar = (jed) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jedVar.getResourceProvider(), jedVar.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131742647, null);
                alertDialog$Builder.a.X = on6.M0(2131742650, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131742652, null), new xj8(jedVar, (c) this.c, (md5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 15:
                ugd ugdVar = (ugd) this.c;
                cm.f3(new tgd((vgd) this.b, ugdVar, xgd.e(ugdVar.a, new xpb((File) this.d, (byte) 5))));
                return;
            case 16:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i5 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        pj4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    pj4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = xhd.a;
                    pj4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    xhd.d = null;
                    jz0 jz0Var = xhd.c;
                    if (jz0Var != null) {
                        jz0Var.dismiss();
                        xhd.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = wz8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                pj4.b(p.toString());
                BigInteger bigInteger2 = xhd.a;
                if (bArr.length != 272) {
                    pj4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                pp2 pp2Var = xhd.d;
                if (pp2Var != null && Arrays.equals((byte[]) pp2Var.b, copyOfRange)) {
                    pj4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                pj4.b("wear-auth: new session " + xhd.c(copyOfRange) + " from " + str2);
                xhd.d = new pp2(copyOfRange, copyOfRange2, str2);
                Context context2 = LaunchActivity.L1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        f6cVar = S3.getResourceProvider();
                    } else {
                        f6cVar = null;
                    }
                    jz0 jz0Var2 = xhd.c;
                    if (jz0Var2 != null) {
                        jz0Var2.dismiss();
                        xhd.c = null;
                    }
                    jz0 i6 = le9.i(1, f6cVar, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    i6.Q = frameLayout;
                    int i7 = ztc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i8 = 0; i8 < 4; i8++) {
                        if (ztc.h(i8).o()) {
                            if (!ConnectionsManager.getInstance(i8).isTestBackend()) {
                                i7 = i8;
                            }
                            arrayList.add(Integer.valueOf(i8));
                        }
                    }
                    Collections.sort(arrayList, new lfa((byte) 24));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context2);
                        FrameLayout frameLayout3 = new FrameLayout(context2);
                        int M = cm.M(14.0f);
                        int i9 = j6c.c5;
                        Drawable Y = j6c.Y(M, j6c.u0(i9, f6cVar));
                        i7c M2 = m7c.M(i9);
                        frameLayout3.setBackground(Y);
                        m7c.j(frameLayout3, Y, M2, null, f6cVar);
                        xf0 xf0Var = new xf0(context2);
                        xf0Var.setRoundRadius(cm.M(14.0f));
                        xf0Var.getImageReceiver().E0 = true;
                        ld0 ld0Var = new ld0((f6c) null);
                        int[] iArr6 = {ztc.w0};
                        TLRPC.User f = ztc.h(iArr6[0]).f();
                        ld0Var.q(f);
                        xf0Var.g(f, ld0Var);
                        frameLayout3.addView(xf0Var, zdf.e(28, 28, 115));
                        ImageView imageView = new ImageView(context2);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        m7c.s(imageView, j6c.l5, f6cVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, zdf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, zdf.e(52, 28, 17));
                        frameLayout2.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, zdf.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        nkf.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout k = le9.k(context2, 1);
                        frameLayout.addView(k, zdf.e(-1, -1, 119));
                        xf0 xf0Var2 = new xf0(context2);
                        k.addView(xf0Var2, zdf.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        l47.d0(i7).f2(xf0Var2, "Utya3D", "😎", "130_130");
                        int i10 = j6c.d5;
                        TextView b = ymf.b(context2, 20.0f, i10, true, f6cVar);
                        le9.q(b, 17, null, 2131742363);
                        k.addView(b, zdf.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = ymf.b(context2, 14.0f, i10, false, null);
                        le9.q(b2, 17, null, 2131742364);
                        k.addView(b2, zdf.t(-1, -2, 49, 32, 0, 32, 24));
                        f71 f2 = cyb.f(24, f6cVar, context2, true);
                        f2.setText(on6.M0(2131747860, null));
                        k.addView(f2, zdf.t(-1, 48, 7, 12, 12, 12, 8));
                        int i11 = j6c.U6;
                        i6.o0(i11);
                        i6.G(i11);
                        frameLayout2.setOnClickListener(new sg(i6, frameLayout3, arrayList, iArr6, ld0Var, xf0Var, (byte) 5));
                        f2.setOnClickListener(new n0c(f2, iArr6, (byte) 25));
                        xhd.c = i6;
                        i6.show();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                fjd fjdVar = (fjd) this.b;
                ejd ejdVar = (ejd) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                fjdVar.getClass();
                if (fjd.f != null) {
                    if ((ejdVar.d > 0 && ejdVar.e > 0) || bitmap2 == null) {
                        z2 = false;
                    }
                    if (bitmap2 != null) {
                        fjdVar.d.put(ejdVar.b, bitmap2);
                        if (z2) {
                            int i12 = ejdVar.d;
                            int i13 = ejdVar.e;
                            if (i12 == 0) {
                                if (i13 == 0) {
                                    ejdVar.d = bitmap2.getWidth();
                                    ejdVar.e = bitmap2.getHeight();
                                } else {
                                    ejdVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * ejdVar.e);
                                }
                            } else if (i13 == 0) {
                                ejdVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * ejdVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) fjd.f.remove(ejdVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            Pair pair = (Pair) obj3;
                            ((ImageReceiver) pair.first).e0(bitmap2);
                            if (z2 && (obj = pair.second) != null) {
                                ((Runnable) obj).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                a();
                return;
            default:
                ((x) this.b).q((dmd) this.c, (String) this.d);
                return;
        }
    }

    public i4d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
