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
public abstract class dc5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, k0c k0cVar) {
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        linearLayout.addView(mf0Var, o6f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = pb5.v(context, charSequence, 20, k0cVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, o6f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = moc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(pb5.g(context, "@" + p, k0cVar), o6f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), o6f.o(-1, 12));
    }

    public static void b(ls7 ls7Var, cc5 cc5Var) {
        ls7Var.c0 = false;
        ls7Var.x0 = new qu(cc5Var, (byte) 2);
        ls7Var.setOnDismissListener(new o1(cc5Var, (byte) 23));
        ls7Var.show();
        bm.h3(new pi4(cc5Var, ls7Var, (byte) 24), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final k0c k0cVar, ac5 ac5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final ls7 ls7Var = new ls7(context, k0cVar, new View[0]);
        ls7Var.A0(p0c.u0(p0c.U6, k0cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, wi6.V(null, null, 2131742668, moc.r(user)), k0cVar);
        LinearLayout i5 = nu9.i(context, 1);
        i5.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i6 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i6, k0cVar));
        n1c M2 = r1c.M(i6);
        i5.setBackground(Z);
        r1c.j(i5, Z, M2, null, k0cVar);
        if (equals) {
            i2 = 2131742460;
        } else {
            i2 = 2131742656;
        }
        TextView v = pb5.v(context, wi6.M0(i2, null), 14, k0cVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        if (equals) {
            i3 = p0c.F6;
        } else {
            i3 = p0c.k7;
        }
        r1c.X(v, i3, k0cVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, o6f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = wi6.M0(2131742655, null);
            i4 = 16;
        }
        TextView v2 = pb5.v(context, M0, i4, k0cVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, o6f.o(-1, -2));
        zb5 zb5Var = new zb5(context, 320);
        zb5Var.addView(i5);
        linearLayout.addView(zb5Var, o6f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        ks7 ks7Var = new ks7(context);
        ks7Var.getContent().addView(linearLayout, o6f.c(-2.0f, -1));
        ls7Var.z0(ks7Var);
        LinearLayout i7 = nu9.i(context, 1);
        if (equals) {
            TextView v3 = pb5.v(context, wi6.M0(2131742479, null), 14, k0cVar);
            v3.setGravity(3);
            r1c.X(v3, p0c.t6, k0cVar);
            i7.addView(v3, o6f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(wi6.M0(2131752564, null));
        final l61 i8 = m0c.i(24, k0cVar, context, true);
        i8.setText(wi6.M0(2131742462, null));
        linearLayout2.addView(l61Var, o6f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, o6f.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        ls7Var.B0(i7);
        final cc5 cc5Var = new cc5(ls7Var, ac5Var);
        final ui4 ui4Var = new ui4(cc5Var, i8, l61Var, (byte) 20);
        cc5Var.g = ui4Var;
        l61Var.setOnClickListener(new sb5(cc5Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final cc5 cc5Var2 = cc5Var;
                if (!cc5Var2.a() && !cc5Var2.d) {
                    cc5Var2.d = true;
                    final l61 l61Var2 = i8;
                    l61Var2.setLoading(true);
                    final ui4 ui4Var2 = ui4Var;
                    ui4Var2.run();
                    final int i9 = i;
                    final ls7 ls7Var2 = ls7Var;
                    final k0c k0cVar2 = k0cVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new vpc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            cc5 cc5Var3 = cc5Var2;
                            l61 l61Var3 = l61Var2;
                            ls7 ls7Var3 = ls7Var2;
                            k0c k0cVar3 = k0cVar2;
                            ui4 ui4Var3 = ui4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            j95 j95Var = (j95) obj;
                            String str4 = (String) obj2;
                            if (!cc5Var3.e) {
                                if (j95Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        j95 b = j95Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.b(new jl0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, cc5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    j41.c0(wi6.M0(2131742333, null));
                                    cc5Var3.d = false;
                                    if (!cc5Var3.f) {
                                        cc5Var3.f = true;
                                        cc5Var3.b.a();
                                    }
                                    if (!cc5Var3.e) {
                                        cc5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                cc5Var3.d = false;
                                l61Var3.setLoading(false);
                                if (str4 != null) {
                                    j41.d0(str4, ls7Var3.E, k0cVar3);
                                }
                                ui4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(ls7Var, cc5Var);
        ui4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final ob5 ob5Var, final String str, final byte[] bArr, final k0c k0cVar, ac5 ac5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final ls7 ls7Var = new ls7(context, k0cVar, new View[0]);
        ls7Var.A0(p0c.u0(p0c.U6, k0cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, wi6.V(null, null, 2131742667, moc.r(user)), k0cVar);
        f5d f5dVar = new f5d(context, 2131232849, 24);
        f5dVar.getCardHolderView().setMaxLines(2);
        f5dVar.getCardHolderView().setSingleLine(false);
        List<nb5> list = ob5Var.b;
        f5dVar.setCardHolder(b7d.a0(((nb5) list.get(0)).a));
        jo balanceView = f5dVar.getBalanceView();
        long j = ob5Var.c;
        balanceView.setText(pb5.j(j));
        f5dVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(f5dVar, o6f.o(-1, -2));
        LinearLayout F2 = pb5.F(context, wi6.M0(2131742679, null), k0cVar);
        for (nb5 nb5Var : list) {
            if (nb5Var.b != null && nb5Var.d == null) {
                i2 = 2131742624;
            } else {
                i2 = 2131742369;
            }
            String M0 = wi6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = pb5.C(nb5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(pb5.b(context, M0, wi6.V(null, null, 2131742364, objArr), pb5.a(-nb5Var.e), nb5Var.d, k0cVar), o6f.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        zb5 zb5Var = new zb5(context, 240);
        zb5Var.addView(linearLayout3);
        linearLayout.addView(zb5Var, o6f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        ks7 ks7Var = new ks7(context);
        ks7Var.getContent().addView(linearLayout, o6f.c(-2.0f, -1));
        ls7Var.z0(ks7Var);
        LinearLayout i3 = nu9.i(context, 1);
        TextView v = pb5.v(context, null, 14, k0cVar);
        r1c.X(v, p0c.t6, k0cVar);
        i3.addView(v, o6f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(wi6.M0(2131742614, null));
        linearLayout4.addView(l61Var, o6f.m(1.0f, 0, 44, 0, 6, 0));
        final l61 i4 = m0c.i(24, k0cVar, context, true);
        i4.setText(wi6.M0(2131742639, null));
        linearLayout4.addView(i4, o6f.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        ls7Var.B0(i3);
        final cc5 cc5Var = new cc5(ls7Var, ac5Var);
        final int[] iArr = {0};
        final hp1 hp1Var = new hp1(cc5Var, i4, iArr, l61Var, (byte) 28);
        Runnable[] runnableArr = {new gg7(cc5Var, iArr, v, hp1Var, F, ob5Var, (byte) 17)};
        rb5 rb5Var = new rb5(iArr, F, ob5Var, runnableArr, (byte) 0);
        xw7.f(i).a(rb5Var, xw7.h4);
        cc5Var.h = new d33(i, rb5Var, (byte) 14);
        cc5Var.g = hp1Var;
        l61Var.setOnClickListener(new sb5(cc5Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final cc5 cc5Var2 = cc5.this;
                if (!cc5Var2.a() && !cc5Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final k0c k0cVar2 = k0cVar;
                    if (i5 == 2) {
                        s4d.P0(i6, k0cVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final ob5 ob5Var2 = ob5Var;
                        long j2 = ob5Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            j41.c0(wi6.M0(2131742332, null));
                            cc5Var2.d = false;
                            if (!cc5Var2.f) {
                                cc5Var2.f = true;
                                cc5Var2.b.a();
                            }
                            if (!cc5Var2.e) {
                                cc5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        cc5Var2.d = true;
                        l61 l61Var2 = i4;
                        l61Var2.setLoading(true);
                        hp1 hp1Var2 = hp1Var;
                        hp1Var2.run();
                        final ls7 ls7Var2 = ls7Var;
                        final mv0 mv0Var = new mv0(cc5Var2, l61Var2, ls7Var2, k0cVar2, hp1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.H(true, false, false, new vpc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final cc5 cc5Var3 = cc5.this;
                                mv0 mv0Var2 = mv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final ob5 ob5Var3 = ob5Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final ls7 ls7Var3 = ls7Var2;
                                final k0c k0cVar3 = k0cVar2;
                                j95 j95Var = (j95) obj;
                                String str4 = (String) obj2;
                                if (!cc5Var3.e) {
                                    if (j95Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                mv0Var2.a(wi6.M0(2131742333, null));
                                                return;
                                            }
                                            final j95 b = j95Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final j95 j95Var2 = j95.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = dc5.f(j95Var2, str5, bArr4);
                                                    final cc5 cc5Var4 = cc5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final ob5 ob5Var4 = ob5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final ls7 ls7Var4 = ls7Var3;
                                                    final k0c k0cVar4 = k0cVar3;
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            cc5 cc5Var5 = cc5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            j95 j95Var3 = j95Var2;
                                                            ob5 ob5Var5 = ob5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            ls7 ls7Var5 = ls7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            k0c k0cVar5 = k0cVar4;
                                                            try {
                                                                if (!cc5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(j95Var3, ob5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new qb5(i9, cVar4, ls7Var5, cc5Var5, str6, bArr5, bArr6, k0cVar5));
                                                                }
                                                            } finally {
                                                                j95Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        j41.c0(wi6.M0(2131742333, null));
                                        cc5Var3.d = false;
                                        if (!cc5Var3.f) {
                                            cc5Var3.f = true;
                                            cc5Var3.b.a();
                                        }
                                        if (!cc5Var3.e) {
                                            cc5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    mv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(ls7Var, cc5Var);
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

    public static byte[] f(j95 j95Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(j95Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }
}
