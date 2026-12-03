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
public abstract class h95 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, stb stbVar) {
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(38.0f));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        bf0Var.g(user, pc0Var);
        linearLayout.addView(bf0Var, sye.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = t85.v(context, charSequence, 20, stbVar);
        v.setTypeface(pl.o());
        linearLayout.addView(v, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = mhc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(t85.g(context, "@" + p, stbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), sye.o(-1, 12));
    }

    public static void b(vo7 vo7Var, g95 g95Var) {
        vo7Var.c0 = false;
        vo7Var.x0 = new gu(g95Var, (byte) 2);
        vo7Var.setOnDismissListener(new o1(g95Var, (byte) 23));
        vo7Var.show();
        pl.f3(new ji4(g95Var, vo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final stb stbVar, e95 e95Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
        vo7Var.z0(wtb.v0(wtb.a7, stbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, qf6.V(null, null, 2131742830, mhc.r(user)), stbVar);
        LinearLayout i5 = ep9.i(context, 1);
        i5.setPadding(pl.M(20.0f), pl.M(16.0f), pl.M(20.0f), pl.M(16.0f));
        int M = pl.M(16.0f);
        int i6 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i6, stbVar));
        qub M2 = uub.M(i6);
        i5.setBackground(b0);
        uub.j(i5, b0, M2, null, stbVar);
        if (equals) {
            i2 = 2131742624;
        } else {
            i2 = 2131742818;
        }
        TextView v = t85.v(context, qf6.M0(i2, null), 14, stbVar);
        v.setGravity(3);
        v.setTypeface(pl.o());
        if (equals) {
            i3 = wtb.L6;
        } else {
            i3 = wtb.q7;
        }
        uub.X(v, i3, stbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, sye.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = qf6.M0(2131742817, null);
            i4 = 16;
        }
        TextView v2 = t85.v(context, M0, i4, stbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, sye.o(-1, -2));
        d95 d95Var = new d95(context, 320);
        d95Var.addView(i5);
        linearLayout.addView(d95Var, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        uo7 uo7Var = new uo7(context);
        uo7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
        vo7Var.y0(uo7Var);
        LinearLayout i7 = ep9.i(context, 1);
        if (equals) {
            TextView v3 = t85.v(context, qf6.M0(2131742643, null), 14, stbVar);
            v3.setGravity(3);
            uub.X(v3, wtb.z6, stbVar);
            i7.addView(v3, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        b61 b61Var = new b61(stbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setText(qf6.M0(2131752562, null));
        final b61 i8 = zzb.i(24, stbVar, context, true);
        i8.setText(qf6.M0(2131742626, null));
        linearLayout2.addView(b61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, sye.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        vo7Var.A0(i7);
        final g95 g95Var = new g95(vo7Var, e95Var);
        final ph4 ph4Var = new ph4(g95Var, i8, b61Var, (byte) 20);
        g95Var.g = ph4Var;
        b61Var.setOnClickListener(new w85(g95Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final g95 g95Var2 = g95Var;
                if (!g95Var2.a() && !g95Var2.d) {
                    g95Var2.d = true;
                    final b61 b61Var2 = i8;
                    b61Var2.setLoading(true);
                    final ph4 ph4Var2 = ph4Var;
                    ph4Var2.run();
                    final int i9 = i;
                    final vo7 vo7Var2 = vo7Var;
                    final stb stbVar2 = stbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new jic() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            g95 g95Var3 = g95Var2;
                            b61 b61Var3 = b61Var2;
                            vo7 vo7Var3 = vo7Var2;
                            stb stbVar3 = stbVar2;
                            ph4 ph4Var3 = ph4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            n65 n65Var = (n65) obj;
                            String str4 = (String) obj2;
                            if (!g95Var3.e) {
                                if (n65Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        n65 b = n65Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.b(new yk0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, g95Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    c41.c0(qf6.M0(2131742500, null));
                                    g95Var3.d = false;
                                    if (!g95Var3.f) {
                                        g95Var3.f = true;
                                        g95Var3.b.a();
                                    }
                                    if (!g95Var3.e) {
                                        g95Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                g95Var3.d = false;
                                b61Var3.setLoading(false);
                                if (str4 != null) {
                                    c41.d0(str4, vo7Var3.E, stbVar3);
                                }
                                ph4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(vo7Var, g95Var);
        ph4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final s85 s85Var, final String str, final byte[] bArr, final stb stbVar, e95 e95Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
        vo7Var.z0(wtb.v0(wtb.a7, stbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, qf6.V(null, null, 2131742829, mhc.r(user)), stbVar);
        lxc lxcVar = new lxc(context, 2131232838, 24);
        lxcVar.getCardHolderView().setMaxLines(2);
        lxcVar.getCardHolderView().setSingleLine(false);
        List<r85> list = s85Var.b;
        lxcVar.setCardHolder(hzc.a0(((r85) list.get(0)).a));
        vn balanceView = lxcVar.getBalanceView();
        long j = s85Var.c;
        balanceView.setText(t85.j(j));
        lxcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(lxcVar, sye.o(-1, -2));
        LinearLayout F = t85.F(context, qf6.M0(2131742841, null), stbVar);
        for (r85 r85Var : list) {
            if (r85Var.b != null && r85Var.d == null) {
                i2 = 2131742787;
            } else {
                i2 = 2131742536;
            }
            String M0 = qf6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = t85.C(r85Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(t85.b(context, M0, qf6.V(null, null, 2131742531, objArr), t85.a(-r85Var.e), r85Var.d, stbVar), sye.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        d95 d95Var = new d95(context, 240);
        d95Var.addView(linearLayout3);
        linearLayout.addView(d95Var, sye.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        uo7 uo7Var = new uo7(context);
        uo7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
        vo7Var.y0(uo7Var);
        LinearLayout i3 = ep9.i(context, 1);
        TextView v = t85.v(context, null, 14, stbVar);
        uub.X(v, wtb.z6, stbVar);
        i3.addView(v, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
        b61 b61Var = new b61(stbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setText(qf6.M0(2131742777, null));
        linearLayout4.addView(b61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
        final b61 i4 = zzb.i(24, stbVar, context, true);
        i4.setText(qf6.M0(2131742802, null));
        linearLayout4.addView(i4, sye.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        vo7Var.A0(i3);
        final g95 g95Var = new g95(vo7Var, e95Var);
        final int[] iArr = {0};
        final ep1 ep1Var = new ep1(g95Var, i4, iArr, b61Var, (byte) 29);
        final Runnable[] runnableArr = {new yc7(g95Var, iArr, v, ep1Var, D, s85Var, (byte) 16)};
        as7 as7Var = new as7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= s85Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        es7.f(i).a(as7Var, es7.c4);
        g95Var.h = new fn3(i, as7Var, (byte) 14);
        g95Var.g = ep1Var;
        b61Var.setOnClickListener(new w85(g95Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final g95 g95Var2 = g95.this;
                if (!g95Var2.a() && !g95Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final stb stbVar2 = stbVar;
                    if (i5 == 2) {
                        ywc.O0(i6, stbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final s85 s85Var2 = s85Var;
                        long j2 = s85Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            c41.c0(qf6.M0(2131742499, null));
                            g95Var2.d = false;
                            if (!g95Var2.f) {
                                g95Var2.f = true;
                                g95Var2.b.a();
                            }
                            if (!g95Var2.e) {
                                g95Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        g95Var2.d = true;
                        b61 b61Var2 = i4;
                        b61Var2.setLoading(true);
                        ep1 ep1Var2 = ep1Var;
                        ep1Var2.run();
                        final vo7 vo7Var2 = vo7Var;
                        final gv0 gv0Var = new gv0(g95Var2, b61Var2, vo7Var2, stbVar2, ep1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new jic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final g95 g95Var3 = g95.this;
                                gv0 gv0Var2 = gv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final s85 s85Var3 = s85Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final vo7 vo7Var3 = vo7Var2;
                                final stb stbVar3 = stbVar2;
                                n65 n65Var = (n65) obj;
                                String str4 = (String) obj2;
                                if (!g95Var3.e) {
                                    if (n65Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                gv0Var2.a(qf6.M0(2131742500, null));
                                                return;
                                            }
                                            final n65 b = n65Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final n65 n65Var2 = n65.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = h95.f(n65Var2, str5, bArr4);
                                                    final g95 g95Var4 = g95Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final s85 s85Var4 = s85Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final vo7 vo7Var4 = vo7Var3;
                                                    final stb stbVar4 = stbVar3;
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            g95 g95Var5 = g95.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            n65 n65Var3 = n65Var2;
                                                            s85 s85Var5 = s85Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            vo7 vo7Var5 = vo7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            stb stbVar5 = stbVar4;
                                                            try {
                                                                if (!g95Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(n65Var3, s85Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new u85(i9, cVar4, vo7Var5, g95Var5, str6, bArr5, bArr6, stbVar5));
                                                                }
                                                            } finally {
                                                                n65Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        c41.c0(qf6.M0(2131742500, null));
                                        g95Var3.d = false;
                                        if (!g95Var3.f) {
                                            g95Var3.f = true;
                                            g95Var3.b.a();
                                        }
                                        if (!g95Var3.e) {
                                            g95Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    gv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(vo7Var, g95Var);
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

    public static byte[] f(n65 n65Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(n65Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }
}
