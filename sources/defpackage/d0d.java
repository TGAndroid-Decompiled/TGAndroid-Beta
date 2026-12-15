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
public final class d0d implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d0d(umc umcVar, yr7[] yr7VarArr, TL_wallet.WalletTransactionPeer walletTransactionPeer) {
        this.a = (byte) 1;
        this.c = umcVar;
        this.b = yr7VarArr;
        this.d = walletTransactionPeer;
    }

    @Override
    public final void run() {
        ayb aybVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                yr7[] yr7VarArr = (yr7[]) this.b;
                yr7VarArr[0].setOnDismissListener(new bg((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                yr7VarArr[0].dismiss();
                return;
            case 1:
                umc umcVar = (umc) this.c;
                yr7[] yr7VarArr2 = (yr7[]) this.b;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (umcVar == null) {
                    yr7 yr7Var = yr7VarArr2[0];
                    if (yr7Var != null) {
                        yr7Var.dismiss();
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
                ((smc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 3:
                q1d q1dVar = (q1d) this.b;
                m1d m1dVar = (m1d) this.c;
                q1dVar.b = m1dVar;
                m1dVar.m(q1dVar.c);
                q1dVar.h0 = Float.NaN;
                q1dVar.b(q1dVar.d0, q1dVar.g0);
                q1dVar.e.setVisibility(0);
                ((n1d) this.d).run();
                u49 u49Var = q1dVar.d;
                if (u49Var != null) {
                    q1dVar.d = null;
                    u49Var.run();
                    return;
                }
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((eb5) this.c, (zmc) this.d);
                return;
            case 5:
                ((smc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 6:
                ((smc) this.b).a((String) this.c, (String) this.d);
                return;
            case 7:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((eb5) this.c, (smc) this.d);
                return;
            case 8:
                o3d o3dVar = (o3d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                o3dVar.C = false;
                p3d p3dVar = o3dVar.d0;
                boolean z2 = p3dVar.b1;
                w1d w1dVar = p3dVar.c;
                if (!z2) {
                    if (o3dVar.u == null) {
                        o3dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (w1dVar.isShown() && w1dVar.getAlpha() > 0.0f) {
                            n3d n3dVar = o3dVar.r;
                            n3dVar.a(0.0f);
                            n3dVar.b = 1.0f;
                        }
                    }
                    o3dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && o3dVar.w == null) {
                        o3dVar.w = bitmap;
                    }
                    if (o3dVar.D) {
                        o3dVar.c();
                    }
                    p3dVar.h0();
                    return;
                }
                return;
            case 9:
                z3d z3dVar = (z3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z3dVar.getResourceProvider(), z3dVar.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131742684, null);
                alertDialog$Builder.a.U = ii6.M0(2131742687, null);
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.j(ii6.M0(2131742689, null), new fd8(z3dVar, (c) this.c, (w85) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                k6d k6dVar = (k6d) this.c;
                bm.f3(new j6d((l6d) this.b, k6dVar, n6d.e(k6dVar.a, new dib((File) this.d, (byte) 5))));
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
                    BigInteger bigInteger = o7d.a;
                    cg4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    o7d.d = null;
                    vy0 vy0Var = o7d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        o7d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = dt8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                cg4.b(p.toString());
                BigInteger bigInteger2 = o7d.a;
                if (bArr.length != 272) {
                    cg4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                mo2 mo2Var = o7d.d;
                if (mo2Var != null && Arrays.equals((byte[]) mo2Var.b, copyOfRange)) {
                    cg4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                cg4.b("wear-auth: new session " + o7d.c(copyOfRange) + " from " + str2);
                o7d.d = new mo2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.I1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        aybVar = S2.getResourceProvider();
                    } else {
                        aybVar = null;
                    }
                    vy0 vy0Var2 = o7d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        o7d.c = null;
                    }
                    vy0 g = qs9.g(1, aybVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    g.N = frameLayout;
                    int i3 = glc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (glc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ona((byte) 18));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = bm.M(14.0f);
                        int i5 = eyb.c5;
                        Drawable Y = eyb.Y(M, eyb.u0(i5, aybVar));
                        czb M2 = gzb.M(i5);
                        frameLayout3.setBackground(Y);
                        gzb.j(frameLayout3, Y, M2, null, aybVar);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(14.0f));
                        mf0Var.getImageReceiver().B0 = true;
                        ad0 ad0Var = new ad0((ayb) null);
                        int[] iArr2 = {glc.t0};
                        TLRPC.User f = glc.h(iArr2[0]).f();
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout3.addView(mf0Var, j3f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        gzb.s(imageView, eyb.l5, aybVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, j3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, j3f.e(52, 28, 17));
                        frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, j3f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        t9f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = qs9.i(context, 1);
                        frameLayout.addView(i6, j3f.e(-1, -1, 119));
                        mf0 mf0Var2 = new mf0(context);
                        i6.addView(mf0Var2, j3f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        qy6.d0(i3).f2(mf0Var2, "Utya3D", "😎", "130_130");
                        int i7 = eyb.d5;
                        TextView b = mbf.b(context, 20.0f, i7, true, aybVar);
                        qs9.p(b, 17, null, 2131742401);
                        i6.addView(b, j3f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = mbf.b(context, 14.0f, i7, false, null);
                        qs9.p(b2, 17, null, 2131742402);
                        i6.addView(b2, j3f.t(-1, -2, 49, 32, 0, 32, 24));
                        o61 i8 = l4c.i(24, aybVar, context, true);
                        i8.setText(ii6.M0(2131747896, null));
                        i6.addView(i8, j3f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = eyb.U6;
                        g.p0(i9);
                        g.I(i9);
                        frameLayout2.setOnClickListener(new rg(g, frameLayout3, arrayList, iArr2, ad0Var, mf0Var, (byte) 5));
                        i8.setOnClickListener(new jsb(i8, iArr2, (byte) 25));
                        o7d.c = g;
                        g.show();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                w8d w8dVar = (w8d) this.b;
                v8d v8dVar = (v8d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                w8dVar.getClass();
                if (w8d.f != null) {
                    if ((v8dVar.d > 0 && v8dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        w8dVar.d.put(v8dVar.b, bitmap2);
                        if (z) {
                            int i10 = v8dVar.d;
                            int i11 = v8dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    v8dVar.d = bitmap2.getWidth();
                                    v8dVar.e = bitmap2.getHeight();
                                } else {
                                    v8dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * v8dVar.e);
                                }
                            } else if (i11 == 0) {
                                v8dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * v8dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) w8d.f.remove(v8dVar.b);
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
                u9d u9dVar = (u9d) this.b;
                WebView webView = (WebView) this.c;
                q16 q16Var = (q16) this.d;
                synchronized (u9dVar.a) {
                    if (!u9dVar.u && u9dVar.o == webView && u9dVar.p == q16Var && !u9dVar.r) {
                        if (u9dVar.s) {
                            cg4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            u9dVar.q();
                            return;
                        }
                        u9dVar.s = true;
                        cg4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        u9dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((sbd) this.c, (String) this.d);
                return;
        }
    }

    public d0d(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
