package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
public final class szc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public szc(lmc lmcVar, ur7[] ur7VarArr, TL_wallet.WalletTransactionPeer walletTransactionPeer) {
        this.a = (byte) 1;
        this.c = lmcVar;
        this.b = ur7VarArr;
        this.d = walletTransactionPeer;
    }

    @Override
    public final void run() {
        rxb rxbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ur7[] ur7VarArr = (ur7[]) this.b;
                ur7VarArr[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                ur7VarArr[0].dismiss();
                return;
            case 1:
                lmc lmcVar = (lmc) this.c;
                ur7[] ur7VarArr2 = (ur7[]) this.b;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (lmcVar == null) {
                    ur7 ur7Var = ur7VarArr2[0];
                    if (ur7Var != null) {
                        ur7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(gw1.da(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((jmc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 3:
                f1d f1dVar = (f1d) this.b;
                b1d b1dVar = (b1d) this.c;
                f1dVar.b = b1dVar;
                b1dVar.m(f1dVar.c);
                f1dVar.h0 = Float.NaN;
                f1dVar.b(f1dVar.d0, f1dVar.g0);
                f1dVar.e.setVisibility(0);
                ((c1d) this.d).run();
                q49 q49Var = f1dVar.d;
                if (q49Var != null) {
                    f1dVar.d = null;
                    q49Var.run();
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((bb5) this.c, (qmc) this.d);
                return;
            case 5:
                ((jmc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 6:
                ((jmc) this.b).a((String) this.c, (String) this.d);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((bb5) this.c, (jmc) this.d);
                return;
            case 8:
                d3d d3dVar = (d3d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                d3dVar.C = false;
                e3d e3dVar = d3dVar.d0;
                boolean z2 = e3dVar.b1;
                l1d l1dVar = e3dVar.c;
                if (!z2) {
                    if (d3dVar.u == null) {
                        d3dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (l1dVar.isShown() && l1dVar.getAlpha() > 0.0f) {
                            c3d c3dVar = d3dVar.r;
                            c3dVar.a(0.0f);
                            c3dVar.b = 1.0f;
                        }
                    }
                    d3dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && d3dVar.w == null) {
                        d3dVar.w = bitmap;
                    }
                    if (d3dVar.D) {
                        d3dVar.c();
                    }
                    e3dVar.h0();
                    return;
                }
                return;
            case 9:
                n3d n3dVar = (n3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n3dVar.getResourceProvider(), n3dVar.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131742684, null);
                alertDialog$Builder.a.U = fi6.M0(2131742687, null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.j(fi6.M0(2131742689, null), new bd8(n3dVar, (c) this.c, (t85) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                y5d y5dVar = (y5d) this.c;
                bm.f3(new x5d((z5d) this.b, y5dVar, b6d.e(y5dVar.a, new thb((File) this.d, (byte) 5))));
                return;
            case 11:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        zf4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    zf4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = c7d.a;
                    zf4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    c7d.d = null;
                    vy0 vy0Var = c7d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        c7d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = zs8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                zf4.b(p.toString());
                BigInteger bigInteger2 = c7d.a;
                if (bArr.length != 272) {
                    zf4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                mo2 mo2Var = c7d.d;
                if (mo2Var != null && Arrays.equals((byte[]) mo2Var.b, copyOfRange)) {
                    zf4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                zf4.b("wear-auth: new session " + c7d.c(copyOfRange) + " from " + str2);
                c7d.d = new mo2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.I1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        rxbVar = S2.getResourceProvider();
                    } else {
                        rxbVar = null;
                    }
                    vy0 vy0Var2 = c7d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        c7d.c = null;
                    }
                    vy0 g = ms9.g(1, rxbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    g.N = frameLayout;
                    int i3 = wkc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (wkc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new kna((byte) 18));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = bm.M(14.0f);
                        int i5 = vxb.c5;
                        Drawable Y = vxb.Y(M, vxb.u0(i5, rxbVar));
                        tyb M2 = xyb.M(i5);
                        frameLayout3.setBackground(Y);
                        xyb.j(frameLayout3, Y, M2, null, rxbVar);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(14.0f));
                        mf0Var.getImageReceiver().B0 = true;
                        ad0 ad0Var = new ad0((rxb) null);
                        int[] iArr2 = {wkc.t0};
                        TLRPC.User f = wkc.h(iArr2[0]).f();
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout3.addView(mf0Var, x2f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        xyb.s(imageView, vxb.l5, rxbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, x2f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, x2f.e(52, 28, 17));
                        frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, x2f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        h9f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = ms9.i(context, 1);
                        frameLayout.addView(i6, x2f.e(-1, -1, 119));
                        mf0 mf0Var2 = new mf0(context);
                        i6.addView(mf0Var2, x2f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        my6.d0(i3).f2(mf0Var2, "Utya3D", "😎", "130_130");
                        int i7 = vxb.d5;
                        TextView b = abf.b(context, 20.0f, i7, true, rxbVar);
                        ms9.p(b, 17, null, 2131742401);
                        i6.addView(b, x2f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = abf.b(context, 14.0f, i7, false, null);
                        ms9.p(b2, 17, null, 2131742402);
                        i6.addView(b2, x2f.t(-1, -2, 49, 32, 0, 32, 24));
                        o61 i8 = c4c.i(24, rxbVar, context, true);
                        i8.setText(fi6.M0(2131747896, null));
                        i6.addView(i8, x2f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = vxb.U6;
                        g.p0(i9);
                        g.I(i9);
                        frameLayout2.setOnClickListener(new rg(g, frameLayout3, arrayList, iArr2, ad0Var, mf0Var, (byte) 5));
                        i8.setOnClickListener(new yrb(i8, iArr2, (byte) 25));
                        c7d.c = g;
                        g.show();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                l8d l8dVar = (l8d) this.b;
                k8d k8dVar = (k8d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                l8dVar.getClass();
                if (l8d.f != null) {
                    if ((k8dVar.d > 0 && k8dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        l8dVar.d.put(k8dVar.b, bitmap2);
                        if (z) {
                            int i10 = k8dVar.d;
                            int i11 = k8dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    k8dVar.d = bitmap2.getWidth();
                                    k8dVar.e = bitmap2.getHeight();
                                } else {
                                    k8dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * k8dVar.e);
                                }
                            } else if (i11 == 0) {
                                k8dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * k8dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) l8d.f.remove(k8dVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            Pair pair = (Pair) obj2;
                            ((ImageReceiver) pair.first).f0(bitmap2);
                            if (z && (obj = pair.second) != null) {
                                ((Runnable) obj).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                j9d j9dVar = (j9d) this.b;
                WebView webView = (WebView) this.c;
                n16 n16Var = (n16) this.d;
                synchronized (j9dVar.a) {
                    if (!j9dVar.u && j9dVar.o == webView && j9dVar.p == n16Var && !j9dVar.r) {
                        if (j9dVar.s) {
                            zf4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            j9dVar.q();
                            return;
                        }
                        j9dVar.s = true;
                        zf4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        j9dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((hbd) this.c, (String) this.d);
                return;
        }
    }

    public szc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
