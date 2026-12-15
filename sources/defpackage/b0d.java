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
public final class b0d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public b0d(smc smcVar, xr7[] xr7VarArr, TL_wallet.WalletTransactionPeer walletTransactionPeer) {
        this.a = (byte) 1;
        this.c = smcVar;
        this.b = xr7VarArr;
        this.d = walletTransactionPeer;
    }

    @Override
    public final void run() {
        yxb yxbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                xr7[] xr7VarArr = (xr7[]) this.b;
                xr7VarArr[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                xr7VarArr[0].dismiss();
                return;
            case 1:
                smc smcVar = (smc) this.c;
                xr7[] xr7VarArr2 = (xr7[]) this.b;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (smcVar == null) {
                    xr7 xr7Var = xr7VarArr2[0];
                    if (xr7Var != null) {
                        xr7Var.dismiss();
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
                ((qmc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 3:
                o1d o1dVar = (o1d) this.b;
                k1d k1dVar = (k1d) this.c;
                o1dVar.b = k1dVar;
                k1dVar.m(o1dVar.c);
                o1dVar.h0 = Float.NaN;
                o1dVar.b(o1dVar.d0, o1dVar.g0);
                o1dVar.e.setVisibility(0);
                ((l1d) this.d).run();
                t49 t49Var = o1dVar.d;
                if (t49Var != null) {
                    o1dVar.d = null;
                    t49Var.run();
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((db5) this.c, (xmc) this.d);
                return;
            case 5:
                ((qmc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 6:
                ((qmc) this.b).a((String) this.c, (String) this.d);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((db5) this.c, (qmc) this.d);
                return;
            case 8:
                m3d m3dVar = (m3d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                m3dVar.C = false;
                n3d n3dVar = m3dVar.d0;
                boolean z2 = n3dVar.b1;
                u1d u1dVar = n3dVar.c;
                if (!z2) {
                    if (m3dVar.u == null) {
                        m3dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (u1dVar.isShown() && u1dVar.getAlpha() > 0.0f) {
                            l3d l3dVar = m3dVar.r;
                            l3dVar.a(0.0f);
                            l3dVar.b = 1.0f;
                        }
                    }
                    m3dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && m3dVar.w == null) {
                        m3dVar.w = bitmap;
                    }
                    if (m3dVar.D) {
                        m3dVar.c();
                    }
                    n3dVar.h0();
                    return;
                }
                return;
            case 9:
                x3d x3dVar = (x3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x3dVar.getResourceProvider(), x3dVar.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131742684, null);
                alertDialog$Builder.a.U = hi6.M0(2131742687, null);
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.j(hi6.M0(2131742689, null), new ed8(x3dVar, (c) this.c, (v85) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                i6d i6dVar = (i6d) this.c;
                bm.f3(new h6d((j6d) this.b, i6dVar, l6d.e(i6dVar.a, new aib((File) this.d, (byte) 5))));
                return;
            case 11:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        bg4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    bg4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = m7d.a;
                    bg4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    m7d.d = null;
                    vy0 vy0Var = m7d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        m7d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = ct8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                bg4.b(p.toString());
                BigInteger bigInteger2 = m7d.a;
                if (bArr.length != 272) {
                    bg4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                mo2 mo2Var = m7d.d;
                if (mo2Var != null && Arrays.equals((byte[]) mo2Var.b, copyOfRange)) {
                    bg4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                bg4.b("wear-auth: new session " + m7d.c(copyOfRange) + " from " + str2);
                m7d.d = new mo2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.I1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        yxbVar = S2.getResourceProvider();
                    } else {
                        yxbVar = null;
                    }
                    vy0 vy0Var2 = m7d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        m7d.c = null;
                    }
                    vy0 g = ps9.g(1, yxbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    g.N = frameLayout;
                    int i3 = dlc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (dlc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new nna((byte) 18));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = bm.M(14.0f);
                        int i5 = cyb.c5;
                        Drawable Y = cyb.Y(M, cyb.u0(i5, yxbVar));
                        azb M2 = ezb.M(i5);
                        frameLayout3.setBackground(Y);
                        ezb.j(frameLayout3, Y, M2, null, yxbVar);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(14.0f));
                        mf0Var.getImageReceiver().B0 = true;
                        ad0 ad0Var = new ad0((yxb) null);
                        int[] iArr2 = {dlc.t0};
                        TLRPC.User f = dlc.h(iArr2[0]).f();
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout3.addView(mf0Var, h3f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        ezb.s(imageView, cyb.l5, yxbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, h3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, h3f.e(52, 28, 17));
                        frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, h3f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        r9f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = ps9.i(context, 1);
                        frameLayout.addView(i6, h3f.e(-1, -1, 119));
                        mf0 mf0Var2 = new mf0(context);
                        i6.addView(mf0Var2, h3f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        py6.d0(i3).f2(mf0Var2, "Utya3D", "😎", "130_130");
                        int i7 = cyb.d5;
                        TextView b = kbf.b(context, 20.0f, i7, true, yxbVar);
                        ps9.p(b, 17, null, 2131742401);
                        i6.addView(b, h3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = kbf.b(context, 14.0f, i7, false, null);
                        ps9.p(b2, 17, null, 2131742402);
                        i6.addView(b2, h3f.t(-1, -2, 49, 32, 0, 32, 24));
                        o61 i8 = j4c.i(24, yxbVar, context, true);
                        i8.setText(hi6.M0(2131747896, null));
                        i6.addView(i8, h3f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = cyb.U6;
                        g.p0(i9);
                        g.I(i9);
                        frameLayout2.setOnClickListener(new rg(g, frameLayout3, arrayList, iArr2, ad0Var, mf0Var, (byte) 5));
                        i8.setOnClickListener(new fsb(i8, iArr2, (byte) 25));
                        m7d.c = g;
                        g.show();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                u8d u8dVar = (u8d) this.b;
                t8d t8dVar = (t8d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                u8dVar.getClass();
                if (u8d.f != null) {
                    if ((t8dVar.d > 0 && t8dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        u8dVar.d.put(t8dVar.b, bitmap2);
                        if (z) {
                            int i10 = t8dVar.d;
                            int i11 = t8dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    t8dVar.d = bitmap2.getWidth();
                                    t8dVar.e = bitmap2.getHeight();
                                } else {
                                    t8dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * t8dVar.e);
                                }
                            } else if (i11 == 0) {
                                t8dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * t8dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) u8d.f.remove(t8dVar.b);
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
                s9d s9dVar = (s9d) this.b;
                WebView webView = (WebView) this.c;
                p16 p16Var = (p16) this.d;
                synchronized (s9dVar.a) {
                    if (!s9dVar.u && s9dVar.o == webView && s9dVar.p == p16Var && !s9dVar.r) {
                        if (s9dVar.s) {
                            bg4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            s9dVar.q();
                            return;
                        }
                        s9dVar.s = true;
                        bg4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        s9dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((qbd) this.c, (String) this.d);
                return;
        }
    }

    public b0d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
