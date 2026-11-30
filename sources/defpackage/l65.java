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
public abstract class l65 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, kqb kqbVar) {
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(38.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(user);
        de0Var.g(user, rb0Var);
        linearLayout.addView(de0Var, que.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = x55.v(context, charSequence, 20, kqbVar);
        v.setTypeface(gl.o());
        linearLayout.addView(v, que.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = cec.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(x55.g(context, "@" + p, kqbVar), que.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), que.o(-1, 12));
    }

    public static void b(dm7 dm7Var, k65 k65Var) {
        dm7Var.d0 = false;
        dm7Var.z0 = new tt(k65Var, (byte) 2);
        dm7Var.setOnDismissListener(new o1(k65Var, (byte) 22));
        dm7Var.show();
        gl.e3(new pf4(k65Var, dm7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final kqb kqbVar, i65 i65Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c C = c.C(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final dm7 dm7Var = new dm7(context, kqbVar, new View[0]);
        dm7Var.F0(pqb.v0(pqb.a7, kqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, sc6.V(null, null, 2131742839, cec.r(user)), kqbVar);
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
        int M = gl.M(16.0f);
        int i5 = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i5, kqbVar));
        jrb M2 = nrb.M(i5);
        j.setBackground(b0);
        nrb.j(j, b0, M2, null, kqbVar);
        if (equals) {
            i2 = 2131742633;
        } else {
            i2 = 2131742827;
        }
        TextView v = x55.v(context, sc6.M0(i2, null), 14, kqbVar);
        v.setGravity(3);
        v.setTypeface(gl.o());
        if (equals) {
            i3 = pqb.L6;
        } else {
            i3 = pqb.q7;
        }
        nrb.X(v, i3, kqbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, que.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = sc6.M0(2131742826, null);
            i4 = 16;
        }
        TextView v2 = x55.v(context, M0, i4, kqbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, que.o(-1, -2));
        h65 h65Var = new h65(context, 320);
        h65Var.addView(j);
        linearLayout.addView(h65Var, que.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        cm7 cm7Var = new cm7(context);
        cm7Var.getContent().addView(linearLayout, que.c(-2.0f, -1));
        dm7Var.E0(cm7Var);
        LinearLayout j2 = ck9.j(context, 1);
        if (equals) {
            TextView v3 = x55.v(context, sc6.M0(2131742652, null), 14, kqbVar);
            v3.setGravity(3);
            nrb.X(v3, pqb.z6, kqbVar);
            j2.addView(v3, que.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setText(sc6.M0(2131752562, null));
        final d51 i6 = mqb.i(24, kqbVar, context, true);
        i6.setText(sc6.M0(2131742635, null));
        linearLayout2.addView(d51Var, que.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, que.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        dm7Var.G0(j2);
        final k65 k65Var = new k65(dm7Var, i65Var);
        final of4 of4Var = new of4(k65Var, i6, d51Var, (byte) 21);
        k65Var.g = of4Var;
        d51Var.setOnClickListener(new a65(k65Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final k65 k65Var2 = k65Var;
                if (!k65Var2.a() && !k65Var2.d) {
                    k65Var2.d = true;
                    final d51 d51Var2 = i6;
                    d51Var2.setLoading(true);
                    final of4 of4Var2 = of4Var;
                    of4Var2.run();
                    final int i7 = i;
                    final dm7 dm7Var2 = dm7Var;
                    final kqb kqbVar2 = kqbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = C;
                    final byte[] bArr2 = bArr;
                    cVar.E(true, false, false, new zec() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            k65 k65Var3 = k65Var2;
                            d51 d51Var3 = d51Var2;
                            dm7 dm7Var3 = dm7Var2;
                            kqb kqbVar3 = kqbVar2;
                            of4 of4Var3 = of4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            z35 z35Var = (z35) obj;
                            String str4 = (String) obj2;
                            if (!k65Var3.e) {
                                if (z35Var != null && str4 == null) {
                                    if (str3.equals(cVar2.x()) && Arrays.equals(bArr3, cVar2.D())) {
                                        z35 b = z35Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.c(new j84(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, k65Var3, cVar2));
                                        return;
                                    }
                                    e31.c0(sc6.M0(2131742582, null));
                                    k65Var3.d = false;
                                    if (!k65Var3.f) {
                                        k65Var3.f = true;
                                        k65Var3.b.a();
                                    }
                                    if (!k65Var3.e) {
                                        k65Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                k65Var3.d = false;
                                d51Var3.setLoading(false);
                                if (str4 != null) {
                                    e31.d0(str4, dm7Var3.F, kqbVar3);
                                }
                                of4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(dm7Var, k65Var);
        of4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final w55 w55Var, final String str, final byte[] bArr, final kqb kqbVar, i65 i65Var) {
        int i2;
        final c C = c.C(i);
        char c = 0;
        final dm7 dm7Var = new dm7(context, kqbVar, new View[0]);
        dm7Var.F0(pqb.v0(pqb.a7, kqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, sc6.V(null, null, 2131742838, cec.r(user)), kqbVar);
        auc aucVar = new auc(context, 2131232837, 24);
        aucVar.getCardHolderView().setMaxLines(2);
        aucVar.getCardHolderView().setSingleLine(false);
        List<v55> list = w55Var.b;
        aucVar.setCardHolder(wvc.Y(((v55) list.get(0)).a));
        hn balanceView = aucVar.getBalanceView();
        long j = w55Var.c;
        balanceView.setText(x55.j(j));
        aucVar.getUsdBalanceView().setText(C.q(j, false));
        linearLayout.addView(aucVar, que.o(-1, -2));
        LinearLayout F = x55.F(context, sc6.M0(2131742850, null), kqbVar);
        for (v55 v55Var : list) {
            if (v55Var.b != null && v55Var.d == null) {
                i2 = 2131742796;
            } else {
                i2 = 2131742604;
            }
            String M0 = sc6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = x55.C(v55Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(x55.b(context, M0, sc6.V(null, null, 2131742599, objArr), x55.a(-v55Var.e), v55Var.d, kqbVar), que.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        h65 h65Var = new h65(context, 240);
        h65Var.addView(linearLayout3);
        linearLayout.addView(h65Var, que.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        cm7 cm7Var = new cm7(context);
        cm7Var.getContent().addView(linearLayout, que.c(-2.0f, -1));
        dm7Var.E0(cm7Var);
        LinearLayout j2 = ck9.j(context, 1);
        TextView v = x55.v(context, null, 14, kqbVar);
        nrb.X(v, pqb.z6, kqbVar);
        j2.addView(v, que.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.setRoundRadius(24);
        d51Var.e();
        d51Var.setText(sc6.M0(2131742786, null));
        linearLayout4.addView(d51Var, que.m(1.0f, 0, 44, 0, 6, 0));
        final d51 i3 = mqb.i(24, kqbVar, context, true);
        i3.setText(sc6.M0(2131742811, null));
        linearLayout4.addView(i3, que.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        dm7Var.G0(j2);
        final k65 k65Var = new k65(dm7Var, i65Var);
        final int[] iArr = {0};
        final co1 co1Var = new co1(k65Var, i3, iArr, d51Var, (byte) 29);
        final Runnable[] runnableArr = {new ga7(k65Var, iArr, v, co1Var, C, w55Var, (byte) 14)};
        ap7 ap7Var = new ap7() {
            @Override
            public final void didReceivedNotification(int i4, int i5, Object[] objArr2) {
                if (iArr[0] == 2 && C.z() >= w55Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        ep7.f(i).a(ap7Var, ep7.d4);
        k65Var.h = new rl3(i, ap7Var, (byte) 13);
        k65Var.g = co1Var;
        d51Var.setOnClickListener(new a65(k65Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final k65 k65Var2 = k65.this;
                if (!k65Var2.a() && !k65Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final kqb kqbVar2 = kqbVar;
                    if (i4 == 2) {
                        otc.K0(i5, kqbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final w55 w55Var2 = w55Var;
                        long j3 = w55Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            e31.c0(sc6.M0(2131742581, null));
                            k65Var2.d = false;
                            if (!k65Var2.f) {
                                k65Var2.f = true;
                                k65Var2.b.a();
                            }
                            if (!k65Var2.e) {
                                k65Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        k65Var2.d = true;
                        d51 d51Var2 = i3;
                        d51Var2.setLoading(true);
                        co1 co1Var2 = co1Var;
                        co1Var2.run();
                        final dm7 dm7Var2 = dm7Var;
                        final hu0 hu0Var = new hu0(k65Var2, d51Var2, dm7Var2, kqbVar2, co1Var2, (byte) 7);
                        final c cVar = C;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.E(true, false, false, new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final k65 k65Var3 = k65.this;
                                hu0 hu0Var2 = hu0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final w55 w55Var3 = w55Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final dm7 dm7Var3 = dm7Var2;
                                final kqb kqbVar3 = kqbVar2;
                                z35 z35Var = (z35) obj;
                                String str4 = (String) obj2;
                                if (!k65Var3.e) {
                                    if (z35Var != null && str4 == null) {
                                        if (str3.equals(cVar2.x()) && Arrays.equals(bArr3, cVar2.D())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                hu0Var2.a(sc6.M0(2131742582, null));
                                                return;
                                            }
                                            final z35 b = z35Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final z35 z35Var2 = z35.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = l65.f(z35Var2, str5, bArr4);
                                                    final k65 k65Var4 = k65Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final w55 w55Var4 = w55Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final dm7 dm7Var4 = dm7Var3;
                                                    final kqb kqbVar4 = kqbVar3;
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            k65 k65Var5 = k65.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            z35 z35Var3 = z35Var2;
                                                            w55 w55Var5 = w55Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            dm7 dm7Var5 = dm7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            kqb kqbVar5 = kqbVar4;
                                                            try {
                                                                if (!k65Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(z35Var3, w55Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new y55(i8, cVar4, dm7Var5, k65Var5, str6, bArr5, bArr6, kqbVar5));
                                                                }
                                                            } finally {
                                                                z35Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        e31.c0(sc6.M0(2131742582, null));
                                        k65Var3.d = false;
                                        if (!k65Var3.f) {
                                            k65Var3.f = true;
                                            k65Var3.b.a();
                                        }
                                        if (!k65Var3.e) {
                                            k65Var3.a.dismiss();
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
        b(dm7Var, k65Var);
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

    public static byte[] f(z35 z35Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(z35Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }
}
