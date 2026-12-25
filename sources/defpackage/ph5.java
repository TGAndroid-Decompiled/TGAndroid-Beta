package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public abstract class ph5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, z6c z6cVar) {
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(38.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        yg0Var.g(user, le0Var);
        linearLayout.addView(yg0Var, eff.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = bh5.v(context, charSequence, 20, z6cVar);
        v.setTypeface(cn.o());
        linearLayout.addView(v, eff.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = lvc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(bh5.g(context, "@" + p, z6cVar), eff.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), eff.o(-1, 12));
    }

    public static void b(jy7 jy7Var, oh5 oh5Var) {
        jy7Var.f0 = false;
        jy7Var.A0 = new sv(oh5Var, (byte) 2);
        jy7Var.setOnDismissListener(new n1(oh5Var, (byte) 23));
        jy7Var.show();
        cn.h3(new af5(oh5Var, jy7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final z6c z6cVar, mh5 mh5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final jy7 jy7Var = new jy7(context, z6cVar, new View[0]);
        jy7Var.A0(d7c.u0(d7c.U6, z6cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, uo6.V(null, null, 2131742640, lvc.r(user)), z6cVar);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(20.0f), cn.M(16.0f), cn.M(20.0f), cn.M(16.0f));
        int M = cn.M(16.0f);
        int i5 = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i5, z6cVar));
        b8c M2 = f8c.M(i5);
        j.setBackground(Z);
        f8c.j(j, Z, M2, null, z6cVar);
        if (equals) {
            i2 = 2131742432;
        } else {
            i2 = 2131742628;
        }
        TextView v = bh5.v(context, uo6.M0(i2, null), 14, z6cVar);
        v.setGravity(3);
        v.setTypeface(cn.o());
        if (equals) {
            i3 = d7c.F6;
        } else {
            i3 = d7c.k7;
        }
        f8c.X(v, i3, z6cVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, eff.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = uo6.M0(2131742627, null);
            i4 = 16;
        }
        TextView v2 = bh5.v(context, M0, i4, z6cVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, eff.o(-1, -2));
        lh5 lh5Var = new lh5(context, 320);
        lh5Var.addView(j);
        linearLayout.addView(lh5Var, eff.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        iy7 iy7Var = new iy7(context);
        iy7Var.getContent().addView(linearLayout, eff.c(-2.0f, -1));
        jy7Var.z0(iy7Var);
        LinearLayout j2 = hd9.j(context, 1);
        if (equals) {
            TextView v3 = bh5.v(context, uo6.M0(2131742451, null), 14, z6cVar);
            v3.setGravity(3);
            f8c.X(v3, d7c.t6, z6cVar);
            j2.addView(v3, eff.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setRoundRadius(24);
        d81Var.e();
        d81Var.setText(uo6.M0(2131752532, null));
        final d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131742434, null));
        linearLayout2.addView(d81Var, eff.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(g, eff.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        jy7Var.B0(j2);
        final oh5 oh5Var = new oh5(jy7Var, mh5Var);
        final on4 on4Var = new on4(oh5Var, g, d81Var, (byte) 20);
        oh5Var.g = on4Var;
        d81Var.setOnClickListener(new eh5(oh5Var, (byte) 1));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final oh5 oh5Var2 = oh5Var;
                if (!oh5Var2.a() && !oh5Var2.d) {
                    oh5Var2.d = true;
                    final d81 d81Var2 = g;
                    d81Var2.setLoading(true);
                    final on4 on4Var2 = on4Var;
                    on4Var2.run();
                    final int i6 = i;
                    final jy7 jy7Var2 = jy7Var;
                    final z6c z6cVar2 = z6cVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new vwc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            oh5 oh5Var3 = oh5Var2;
                            d81 d81Var3 = d81Var2;
                            jy7 jy7Var3 = jy7Var2;
                            z6c z6cVar3 = z6cVar2;
                            on4 on4Var3 = on4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            ue5 ue5Var = (ue5) obj;
                            String str4 = (String) obj2;
                            if (!oh5Var3.e) {
                                if (ue5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        ue5 b = ue5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new zm0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, oh5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    b61.c0(uo6.M0(2131742305, null));
                                    oh5Var3.d = false;
                                    if (!oh5Var3.f) {
                                        oh5Var3.f = true;
                                        oh5Var3.b.a();
                                    }
                                    if (!oh5Var3.e) {
                                        oh5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                oh5Var3.d = false;
                                d81Var3.setLoading(false);
                                if (str4 != null) {
                                    b61.d0(str4, jy7Var3.H, z6cVar3);
                                }
                                on4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(jy7Var, oh5Var);
        on4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final ah5 ah5Var, final String str, final byte[] bArr, final z6c z6cVar, mh5 mh5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final jy7 jy7Var = new jy7(context, z6cVar, new View[0]);
        jy7Var.A0(d7c.u0(d7c.U6, z6cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, uo6.V(null, null, 2131742639, lvc.r(user)), z6cVar);
        kdd kddVar = new kdd(context, 2131232850, 24);
        kddVar.getCardHolderView().setMaxLines(2);
        kddVar.getCardHolderView().setSingleLine(false);
        List<zg5> list = ah5Var.b;
        kddVar.setCardHolder(hfd.h0(((zg5) list.get(0)).a));
        kp balanceView = kddVar.getBalanceView();
        long j = ah5Var.c;
        balanceView.setText(bh5.j(j));
        kddVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(kddVar, eff.o(-1, -2));
        LinearLayout F2 = bh5.F(context, uo6.M0(2131742651, null), z6cVar);
        for (zg5 zg5Var : list) {
            if (zg5Var.b != null && zg5Var.d == null) {
                i2 = 2131742596;
            } else {
                i2 = 2131742341;
            }
            String M0 = uo6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = bh5.C(zg5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(bh5.b(context, M0, uo6.V(null, null, 2131742336, objArr), bh5.a(-zg5Var.e), zg5Var.d, z6cVar), eff.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        lh5 lh5Var = new lh5(context, 240);
        lh5Var.addView(linearLayout3);
        linearLayout.addView(lh5Var, eff.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        iy7 iy7Var = new iy7(context);
        iy7Var.getContent().addView(linearLayout, eff.c(-2.0f, -1));
        jy7Var.z0(iy7Var);
        LinearLayout j2 = hd9.j(context, 1);
        TextView v = bh5.v(context, null, 14, z6cVar);
        f8c.X(v, d7c.t6, z6cVar);
        j2.addView(v, eff.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setRoundRadius(24);
        d81Var.e();
        d81Var.setText(uo6.M0(2131742586, null));
        linearLayout4.addView(d81Var, eff.m(1.0f, 0, 44, 0, 6, 0));
        final d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131742611, null));
        linearLayout4.addView(g, eff.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        jy7Var.B0(j2);
        final oh5 oh5Var = new oh5(jy7Var, mh5Var);
        final int[] iArr = {0};
        final br1 br1Var = new br1(oh5Var, g, iArr, d81Var, (byte) 28);
        Runnable[] runnableArr = {new ol7(oh5Var, iArr, v, br1Var, F, ah5Var, (byte) 17)};
        dh5 dh5Var = new dh5(iArr, F, ah5Var, runnableArr, (byte) 0);
        v28.f(i).a(dh5Var, v28.i4);
        oh5Var.h = new l53(i, dh5Var, (byte) 14);
        oh5Var.g = br1Var;
        d81Var.setOnClickListener(new eh5(oh5Var, (byte) 0));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final oh5 oh5Var2 = oh5.this;
                if (!oh5Var2.a() && !oh5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final z6c z6cVar2 = z6cVar;
                    if (i3 == 2) {
                        ycd.Y0(i4, z6cVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final ah5 ah5Var2 = ah5Var;
                        long j3 = ah5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            b61.c0(uo6.M0(2131742304, null));
                            oh5Var2.d = false;
                            if (!oh5Var2.f) {
                                oh5Var2.f = true;
                                oh5Var2.b.a();
                            }
                            if (!oh5Var2.e) {
                                oh5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        oh5Var2.d = true;
                        d81 d81Var2 = g;
                        d81Var2.setLoading(true);
                        br1 br1Var2 = br1Var;
                        br1Var2.run();
                        final jy7 jy7Var2 = jy7Var;
                        final cx0 cx0Var = new cx0(oh5Var2, d81Var2, jy7Var2, z6cVar2, br1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.H(true, false, false, new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final oh5 oh5Var3 = oh5.this;
                                cx0 cx0Var2 = cx0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final ah5 ah5Var3 = ah5Var2;
                                final TLRPC.User user3 = user2;
                                final int i5 = i4;
                                final jy7 jy7Var3 = jy7Var2;
                                final z6c z6cVar3 = z6cVar2;
                                ue5 ue5Var = (ue5) obj;
                                String str4 = (String) obj2;
                                if (!oh5Var3.e) {
                                    if (ue5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                cx0Var2.a(uo6.M0(2131742305, null));
                                                return;
                                            }
                                            final ue5 b = ue5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final ue5 ue5Var2 = ue5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = ph5.f(ue5Var2, str5, bArr4);
                                                    final oh5 oh5Var4 = oh5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final ah5 ah5Var4 = ah5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final jy7 jy7Var4 = jy7Var3;
                                                    final z6c z6cVar4 = z6cVar3;
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            oh5 oh5Var5 = oh5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            ue5 ue5Var3 = ue5Var2;
                                                            ah5 ah5Var5 = ah5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            jy7 jy7Var5 = jy7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            z6c z6cVar5 = z6cVar4;
                                                            try {
                                                                if (!oh5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(ue5Var3, ah5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new ch5(i7, cVar4, jy7Var5, oh5Var5, str6, bArr5, bArr6, z6cVar5));
                                                                }
                                                            } finally {
                                                                ue5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        b61.c0(uo6.M0(2131742305, null));
                                        oh5Var3.d = false;
                                        if (!oh5Var3.f) {
                                            oh5Var3.f = true;
                                            oh5Var3.b.a();
                                        }
                                        if (!oh5Var3.e) {
                                            oh5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    cx0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(jy7Var, oh5Var);
        runnableArr[0].run();
    }

    public static TL_wallet.tonConnectSession e() {
        TL_wallet.tonConnectSession tonconnectsession = new TL_wallet.tonConnectSession();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        tonconnectsession.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        tonconnectsession.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return tonconnectsession;
    }

    public static byte[] f(ue5 ue5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(ue5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }
}
