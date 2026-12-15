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
public final class f0d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public f0d(xmc xmcVar, as7[] as7VarArr, TL_wallet.WalletTransactionPeer walletTransactionPeer) {
        this.a = (byte) 1;
        this.c = xmcVar;
        this.b = as7VarArr;
        this.d = walletTransactionPeer;
    }

    @Override
    public final void run() {
        cyb cybVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                as7[] as7VarArr = (as7[]) this.b;
                as7VarArr[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                as7VarArr[0].dismiss();
                return;
            case 1:
                xmc xmcVar = (xmc) this.c;
                as7[] as7VarArr2 = (as7[]) this.b;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (xmcVar == null) {
                    as7 as7Var = as7VarArr2[0];
                    if (as7Var != null) {
                        as7Var.dismiss();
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
                ((vmc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 3:
                s1d s1dVar = (s1d) this.b;
                o1d o1dVar = (o1d) this.c;
                s1dVar.b = o1dVar;
                o1dVar.m(s1dVar.c);
                s1dVar.h0 = Float.NaN;
                s1dVar.b(s1dVar.d0, s1dVar.g0);
                s1dVar.e.setVisibility(0);
                ((p1d) this.d).run();
                w49 w49Var = s1dVar.d;
                if (w49Var != null) {
                    s1dVar.d = null;
                    w49Var.run();
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((hb5) this.c, (cnc) this.d);
                return;
            case 5:
                ((vmc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 6:
                ((vmc) this.b).a((String) this.c, (String) this.d);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((hb5) this.c, (vmc) this.d);
                return;
            case 8:
                q3d q3dVar = (q3d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                q3dVar.C = false;
                r3d r3dVar = q3dVar.d0;
                boolean z2 = r3dVar.b1;
                y1d y1dVar = r3dVar.c;
                if (!z2) {
                    if (q3dVar.u == null) {
                        q3dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (y1dVar.isShown() && y1dVar.getAlpha() > 0.0f) {
                            p3d p3dVar = q3dVar.r;
                            p3dVar.a(0.0f);
                            p3dVar.b = 1.0f;
                        }
                    }
                    q3dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && q3dVar.w == null) {
                        q3dVar.w = bitmap;
                    }
                    if (q3dVar.D) {
                        q3dVar.c();
                    }
                    r3dVar.h0();
                    return;
                }
                return;
            case 9:
                b4d b4dVar = (b4d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b4dVar.getResourceProvider(), b4dVar.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131742684, null);
                alertDialog$Builder.a.U = ki6.M0(2131742687, null);
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.j(ki6.M0(2131742689, null), new hd8(b4dVar, (c) this.c, (y85) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                m6d m6dVar = (m6d) this.c;
                bm.f3(new l6d((n6d) this.b, m6dVar, p6d.e(m6dVar.a, new fib((File) this.d, (byte) 5))));
                return;
            case 11:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        cg4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    cg4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = q7d.a;
                    cg4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    q7d.d = null;
                    vy0 vy0Var = q7d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        q7d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = ft8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                cg4.b(p.toString());
                BigInteger bigInteger2 = q7d.a;
                if (bArr.length != 272) {
                    cg4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                mo2 mo2Var = q7d.d;
                if (mo2Var != null && Arrays.equals((byte[]) mo2Var.b, copyOfRange)) {
                    cg4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                cg4.b("wear-auth: new session " + q7d.c(copyOfRange) + " from " + str2);
                q7d.d = new mo2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.I1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        cybVar = S2.getResourceProvider();
                    } else {
                        cybVar = null;
                    }
                    vy0 vy0Var2 = q7d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        q7d.c = null;
                    }
                    vy0 g = ss9.g(1, cybVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    g.N = frameLayout;
                    int i3 = ilc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (ilc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new qna((byte) 18));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = bm.M(14.0f);
                        int i5 = gyb.c5;
                        Drawable Y = gyb.Y(M, gyb.u0(i5, cybVar));
                        ezb M2 = izb.M(i5);
                        frameLayout3.setBackground(Y);
                        izb.j(frameLayout3, Y, M2, null, cybVar);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(14.0f));
                        mf0Var.getImageReceiver().B0 = true;
                        ad0 ad0Var = new ad0((cyb) null);
                        int[] iArr2 = {ilc.t0};
                        TLRPC.User f = ilc.h(iArr2[0]).f();
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout3.addView(mf0Var, l3f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        izb.s(imageView, gyb.l5, cybVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, l3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, l3f.e(52, 28, 17));
                        frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, l3f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        v9f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = ss9.i(context, 1);
                        frameLayout.addView(i6, l3f.e(-1, -1, 119));
                        mf0 mf0Var2 = new mf0(context);
                        i6.addView(mf0Var2, l3f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        sy6.d0(i3).f2(mf0Var2, "Utya3D", "😎", "130_130");
                        int i7 = gyb.d5;
                        TextView b = obf.b(context, 20.0f, i7, true, cybVar);
                        ss9.p(b, 17, null, 2131742401);
                        i6.addView(b, l3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = obf.b(context, 14.0f, i7, false, null);
                        ss9.p(b2, 17, null, 2131742402);
                        i6.addView(b2, l3f.t(-1, -2, 49, 32, 0, 32, 24));
                        o61 i8 = n4c.i(24, cybVar, context, true);
                        i8.setText(ki6.M0(2131747896, null));
                        i6.addView(i8, l3f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = gyb.U6;
                        g.p0(i9);
                        g.I(i9);
                        frameLayout2.setOnClickListener(new rg(g, frameLayout3, arrayList, iArr2, ad0Var, mf0Var, (byte) 5));
                        i8.setOnClickListener(new msb(i8, iArr2, (byte) 25));
                        q7d.c = g;
                        g.show();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                y8d y8dVar = (y8d) this.b;
                x8d x8dVar = (x8d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                y8dVar.getClass();
                if (y8d.f != null) {
                    if ((x8dVar.d > 0 && x8dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        y8dVar.d.put(x8dVar.b, bitmap2);
                        if (z) {
                            int i10 = x8dVar.d;
                            int i11 = x8dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    x8dVar.d = bitmap2.getWidth();
                                    x8dVar.e = bitmap2.getHeight();
                                } else {
                                    x8dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * x8dVar.e);
                                }
                            } else if (i11 == 0) {
                                x8dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * x8dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) y8d.f.remove(x8dVar.b);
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
                w9d w9dVar = (w9d) this.b;
                WebView webView = (WebView) this.c;
                s16 s16Var = (s16) this.d;
                synchronized (w9dVar.a) {
                    if (!w9dVar.u && w9dVar.o == webView && w9dVar.p == s16Var && !w9dVar.r) {
                        if (w9dVar.s) {
                            cg4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            w9dVar.q();
                            return;
                        }
                        w9dVar.s = true;
                        cg4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        w9dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((ubd) this.c, (String) this.d);
                return;
        }
    }

    public f0d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
