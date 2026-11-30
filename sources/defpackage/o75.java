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
public abstract class o75 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, trb trbVar) {
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(38.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        de0Var.g(user, rb0Var);
        linearLayout.addView(de0Var, rwe.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = a75.v(context, charSequence, 20, trbVar);
        v.setTypeface(hl.o());
        linearLayout.addView(v, rwe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = jfc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(a75.g(context, "@" + p, trbVar), rwe.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), rwe.o(-1, 12));
    }

    public static void b(fn7 fn7Var, n75 n75Var) {
        fn7Var.d0 = false;
        fn7Var.z0 = new tt(n75Var, (byte) 2);
        fn7Var.setOnDismissListener(new o1(n75Var, (byte) 22));
        fn7Var.show();
        hl.e3(new vf4(n75Var, fn7Var, (byte) 20), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final trb trbVar, l75 l75Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final fn7 fn7Var = new fn7(context, trbVar, new View[0]);
        fn7Var.F0(xrb.v0(xrb.a7, trbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, xd6.V(null, null, 2131742839, jfc.r(user)), trbVar);
        LinearLayout i5 = jl9.i(context, 1);
        i5.setPadding(hl.M(20.0f), hl.M(16.0f), hl.M(20.0f), hl.M(16.0f));
        int M = hl.M(16.0f);
        int i6 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i6, trbVar));
        rsb M2 = vsb.M(i6);
        i5.setBackground(b0);
        vsb.j(i5, b0, M2, null, trbVar);
        if (equals) {
            i2 = 2131742633;
        } else {
            i2 = 2131742827;
        }
        TextView v = a75.v(context, xd6.M0(i2, null), 14, trbVar);
        v.setGravity(3);
        v.setTypeface(hl.o());
        if (equals) {
            i3 = xrb.L6;
        } else {
            i3 = xrb.q7;
        }
        vsb.X(v, i3, trbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, rwe.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = xd6.M0(2131742826, null);
            i4 = 16;
        }
        TextView v2 = a75.v(context, M0, i4, trbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, rwe.o(-1, -2));
        k75 k75Var = new k75(context, 320);
        k75Var.addView(i5);
        linearLayout.addView(k75Var, rwe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        en7 en7Var = new en7(context);
        en7Var.getContent().addView(linearLayout, rwe.c(-2.0f, -1));
        fn7Var.E0(en7Var);
        LinearLayout i7 = jl9.i(context, 1);
        if (equals) {
            TextView v3 = a75.v(context, xd6.M0(2131742652, null), 14, trbVar);
            v3.setGravity(3);
            vsb.X(v3, xrb.z6, trbVar);
            i7.addView(v3, rwe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setText(xd6.M0(2131752562, null));
        final d51 i8 = irb.i(24, trbVar, context, true);
        i8.setText(xd6.M0(2131742635, null));
        linearLayout2.addView(d51Var, rwe.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, rwe.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        fn7Var.G0(i7);
        final n75 n75Var = new n75(fn7Var, l75Var);
        final uf4 uf4Var = new uf4(n75Var, i8, d51Var, (byte) 21);
        n75Var.g = uf4Var;
        d51Var.setOnClickListener(new d75(n75Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final n75 n75Var2 = n75Var;
                if (!n75Var2.a() && !n75Var2.d) {
                    n75Var2.d = true;
                    final d51 d51Var2 = i8;
                    d51Var2.setLoading(true);
                    final uf4 uf4Var2 = uf4Var;
                    uf4Var2.run();
                    final int i9 = i;
                    final fn7 fn7Var2 = fn7Var;
                    final trb trbVar2 = trbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new ggc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            n75 n75Var3 = n75Var2;
                            d51 d51Var3 = d51Var2;
                            fn7 fn7Var3 = fn7Var2;
                            trb trbVar3 = trbVar2;
                            uf4 uf4Var3 = uf4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            u45 u45Var = (u45) obj;
                            String str4 = (String) obj2;
                            if (!n75Var3.e) {
                                if (u45Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        u45 b = u45Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.c(new l84(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, n75Var3, cVar2));
                                        return;
                                    }
                                    e31.c0(xd6.M0(2131742509, null));
                                    n75Var3.d = false;
                                    if (!n75Var3.f) {
                                        n75Var3.f = true;
                                        n75Var3.b.a();
                                    }
                                    if (!n75Var3.e) {
                                        n75Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                n75Var3.d = false;
                                d51Var3.setLoading(false);
                                if (str4 != null) {
                                    e31.d0(str4, fn7Var3.F, trbVar3);
                                }
                                uf4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(fn7Var, n75Var);
        uf4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final z65 z65Var, final String str, final byte[] bArr, final trb trbVar, l75 l75Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final fn7 fn7Var = new fn7(context, trbVar, new View[0]);
        fn7Var.F0(xrb.v0(xrb.a7, trbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, xd6.V(null, null, 2131742838, jfc.r(user)), trbVar);
        lvc lvcVar = new lvc(context, 2131232837, 24);
        lvcVar.getCardHolderView().setMaxLines(2);
        lvcVar.getCardHolderView().setSingleLine(false);
        List<y65> list = z65Var.b;
        lvcVar.setCardHolder(hxc.Z(((y65) list.get(0)).a));
        in balanceView = lvcVar.getBalanceView();
        long j = z65Var.c;
        balanceView.setText(a75.j(j));
        lvcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(lvcVar, rwe.o(-1, -2));
        LinearLayout F = a75.F(context, xd6.M0(2131742850, null), trbVar);
        for (y65 y65Var : list) {
            if (y65Var.b != null && y65Var.d == null) {
                i2 = 2131742796;
            } else {
                i2 = 2131742545;
            }
            String M0 = xd6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = a75.C(y65Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(a75.b(context, M0, xd6.V(null, null, 2131742540, objArr), a75.a(-y65Var.e), y65Var.d, trbVar), rwe.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        k75 k75Var = new k75(context, 240);
        k75Var.addView(linearLayout3);
        linearLayout.addView(k75Var, rwe.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        en7 en7Var = new en7(context);
        en7Var.getContent().addView(linearLayout, rwe.c(-2.0f, -1));
        fn7Var.E0(en7Var);
        LinearLayout i3 = jl9.i(context, 1);
        TextView v = a75.v(context, null, 14, trbVar);
        vsb.X(v, xrb.z6, trbVar);
        i3.addView(v, rwe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(16.0f));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setText(xd6.M0(2131742786, null));
        linearLayout4.addView(d51Var, rwe.m(1.0f, 0, 44, 0, 6, 0));
        final d51 i4 = irb.i(24, trbVar, context, true);
        i4.setText(xd6.M0(2131742811, null));
        linearLayout4.addView(i4, rwe.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        fn7Var.G0(i3);
        final n75 n75Var = new n75(fn7Var, l75Var);
        final int[] iArr = {0};
        final co1 co1Var = new co1(n75Var, i4, iArr, d51Var, (byte) 29);
        final Runnable[] runnableArr = {new ib7(n75Var, iArr, v, co1Var, D, z65Var, (byte) 16)};
        hq7 hq7Var = new hq7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= z65Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        lq7.f(i).a(hq7Var, lq7.c4);
        n75Var.h = new tl3(i, hq7Var, (byte) 13);
        n75Var.g = co1Var;
        d51Var.setOnClickListener(new d75(n75Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final n75 n75Var2 = n75.this;
                if (!n75Var2.a() && !n75Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final trb trbVar2 = trbVar;
                    if (i5 == 2) {
                        zuc.N0(i6, trbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final z65 z65Var2 = z65Var;
                        long j2 = z65Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            e31.c0(xd6.M0(2131742508, null));
                            n75Var2.d = false;
                            if (!n75Var2.f) {
                                n75Var2.f = true;
                                n75Var2.b.a();
                            }
                            if (!n75Var2.e) {
                                n75Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        n75Var2.d = true;
                        d51 d51Var2 = i4;
                        d51Var2.setLoading(true);
                        co1 co1Var2 = co1Var;
                        co1Var2.run();
                        final fn7 fn7Var2 = fn7Var;
                        final hu0 hu0Var = new hu0(n75Var2, d51Var2, fn7Var2, trbVar2, co1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new ggc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final n75 n75Var3 = n75.this;
                                hu0 hu0Var2 = hu0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final z65 z65Var3 = z65Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final fn7 fn7Var3 = fn7Var2;
                                final trb trbVar3 = trbVar2;
                                u45 u45Var = (u45) obj;
                                String str4 = (String) obj2;
                                if (!n75Var3.e) {
                                    if (u45Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                hu0Var2.a(xd6.M0(2131742509, null));
                                                return;
                                            }
                                            final u45 b = u45Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final u45 u45Var2 = u45.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = o75.f(u45Var2, str5, bArr4);
                                                    final n75 n75Var4 = n75Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final z65 z65Var4 = z65Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final fn7 fn7Var4 = fn7Var3;
                                                    final trb trbVar4 = trbVar3;
                                                    hl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            n75 n75Var5 = n75.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            u45 u45Var3 = u45Var2;
                                                            z65 z65Var5 = z65Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            fn7 fn7Var5 = fn7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            trb trbVar5 = trbVar4;
                                                            try {
                                                                if (!n75Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(u45Var3, z65Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new b75(i9, cVar4, fn7Var5, n75Var5, str6, bArr5, bArr6, trbVar5));
                                                                }
                                                            } finally {
                                                                u45Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        e31.c0(xd6.M0(2131742509, null));
                                        n75Var3.d = false;
                                        if (!n75Var3.f) {
                                            n75Var3.f = true;
                                            n75Var3.b.a();
                                        }
                                        if (!n75Var3.e) {
                                            n75Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    hu0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(fn7Var, n75Var);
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

    public static byte[] f(u45 u45Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(u45Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }
}
