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
public abstract class ab5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, iwb iwbVar) {
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(38.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        lf0Var.g(user, zc0Var);
        linearLayout.addView(lf0Var, k1f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = ma5.v(context, charSequence, 20, iwbVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, k1f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = bkc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(ma5.g(context, "@" + p, iwbVar), k1f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), k1f.o(-1, 12));
    }

    public static void b(uq7 uq7Var, za5 za5Var) {
        uq7Var.c0 = false;
        uq7Var.x0 = new qu(za5Var, (byte) 2);
        uq7Var.setOnDismissListener(new o1(za5Var, (byte) 23));
        uq7Var.show();
        bm.g3(new di4(za5Var, uq7Var, (byte) 24), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final iwb iwbVar, xa5 xa5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final uq7 uq7Var = new uq7(context, iwbVar, new View[0]);
        uq7Var.z0(nwb.w0(nwb.a7, iwbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, kh6.V(null, null, 2131742780, bkc.r(user)), iwbVar);
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i5 = nwb.d6;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i5, iwbVar));
        hxb M2 = lxb.M(i5);
        j.setBackground(b0);
        lxb.j(j, b0, M2, null, iwbVar);
        if (equals) {
            i2 = 2131742574;
        } else {
            i2 = 2131742768;
        }
        TextView v = ma5.v(context, kh6.M0(i2, null), 14, iwbVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        if (equals) {
            i3 = nwb.L6;
        } else {
            i3 = nwb.q7;
        }
        lxb.X(v, i3, iwbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, k1f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = kh6.M0(2131742767, null);
            i4 = 16;
        }
        TextView v2 = ma5.v(context, M0, i4, iwbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, k1f.o(-1, -2));
        wa5 wa5Var = new wa5(context, 320);
        wa5Var.addView(j);
        linearLayout.addView(wa5Var, k1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        tq7 tq7Var = new tq7(context);
        tq7Var.getContent().addView(linearLayout, k1f.c(-2.0f, -1));
        uq7Var.y0(tq7Var);
        LinearLayout j2 = op9.j(context, 1);
        if (equals) {
            TextView v3 = ma5.v(context, kh6.M0(2131742593, null), 14, iwbVar);
            v3.setGravity(3);
            lxb.X(v3, nwb.z6, iwbVar);
            j2.addView(v3, k1f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(kh6.M0(2131752563, null));
        final l61 i6 = kwb.i(24, iwbVar, context, true);
        i6.setText(kh6.M0(2131742576, null));
        linearLayout2.addView(l61Var, k1f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, k1f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        uq7Var.A0(j2);
        final za5 za5Var = new za5(uq7Var, xa5Var);
        final ii4 ii4Var = new ii4(za5Var, i6, l61Var, (byte) 19);
        za5Var.g = ii4Var;
        l61Var.setOnClickListener(new pa5(za5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final za5 za5Var2 = za5Var;
                if (!za5Var2.a() && !za5Var2.d) {
                    za5Var2.d = true;
                    final l61 l61Var2 = i6;
                    l61Var2.setLoading(true);
                    final ii4 ii4Var2 = ii4Var;
                    ii4Var2.run();
                    final int i7 = i;
                    final uq7 uq7Var2 = uq7Var;
                    final iwb iwbVar2 = iwbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new zkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            za5 za5Var3 = za5Var2;
                            l61 l61Var3 = l61Var2;
                            uq7 uq7Var3 = uq7Var2;
                            iwb iwbVar3 = iwbVar2;
                            ii4 ii4Var3 = ii4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            h85 h85Var = (h85) obj;
                            String str4 = (String) obj2;
                            if (!za5Var3.e) {
                                if (h85Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        h85 b = h85Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.b(new jl0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, za5Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    m41.c0(kh6.M0(2131742450, null));
                                    za5Var3.d = false;
                                    if (!za5Var3.f) {
                                        za5Var3.f = true;
                                        za5Var3.b.a();
                                    }
                                    if (!za5Var3.e) {
                                        za5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                za5Var3.d = false;
                                l61Var3.setLoading(false);
                                if (str4 != null) {
                                    m41.d0(str4, uq7Var3.E, iwbVar3);
                                }
                                ii4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(uq7Var, za5Var);
        ii4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final la5 la5Var, final String str, final byte[] bArr, final iwb iwbVar, xa5 xa5Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final uq7 uq7Var = new uq7(context, iwbVar, new View[0]);
        uq7Var.z0(nwb.w0(nwb.a7, iwbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, kh6.V(null, null, 2131742779, bkc.r(user)), iwbVar);
        b0d b0dVar = new b0d(context, 2131232845, 24);
        b0dVar.getCardHolderView().setMaxLines(2);
        b0dVar.getCardHolderView().setSingleLine(false);
        List<ka5> list = la5Var.b;
        b0dVar.setCardHolder(w1d.a0(((ka5) list.get(0)).a));
        io balanceView = b0dVar.getBalanceView();
        long j = la5Var.c;
        balanceView.setText(ma5.j(j));
        b0dVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(b0dVar, k1f.o(-1, -2));
        LinearLayout F = ma5.F(context, kh6.M0(2131742791, null), iwbVar);
        for (ka5 ka5Var : list) {
            if (ka5Var.b != null && ka5Var.d == null) {
                i2 = 2131742737;
            } else {
                i2 = 2131742486;
            }
            String M0 = kh6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = ma5.C(ka5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(ma5.b(context, M0, kh6.V(null, null, 2131742481, objArr), ma5.a(-ka5Var.e), ka5Var.d, iwbVar), k1f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        wa5 wa5Var = new wa5(context, 240);
        wa5Var.addView(linearLayout3);
        linearLayout.addView(wa5Var, k1f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        tq7 tq7Var = new tq7(context);
        tq7Var.getContent().addView(linearLayout, k1f.c(-2.0f, -1));
        uq7Var.y0(tq7Var);
        LinearLayout j2 = op9.j(context, 1);
        TextView v = ma5.v(context, null, 14, iwbVar);
        lxb.X(v, nwb.z6, iwbVar);
        j2.addView(v, k1f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setText(kh6.M0(2131742727, null));
        linearLayout4.addView(l61Var, k1f.m(1.0f, 0, 44, 0, 6, 0));
        final l61 i3 = kwb.i(24, iwbVar, context, true);
        i3.setText(kh6.M0(2131742752, null));
        linearLayout4.addView(i3, k1f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        uq7Var.A0(j2);
        final za5 za5Var = new za5(uq7Var, xa5Var);
        final int[] iArr = {0};
        final np1 np1Var = new np1(za5Var, i3, iArr, l61Var, (byte) 29);
        final Runnable[] runnableArr = {new lf7(za5Var, iArr, v, np1Var, D, la5Var, (byte) 16)};
        zu7 zu7Var = new zu7() {
            @Override
            public final void didReceivedNotification(int i4, int i5, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= la5Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        dv7.f(i).a(zu7Var, dv7.e4);
        za5Var.h = new v23(i, zu7Var, (byte) 15);
        za5Var.g = np1Var;
        l61Var.setOnClickListener(new pa5(za5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final za5 za5Var2 = za5.this;
                if (!za5Var2.a() && !za5Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final iwb iwbVar2 = iwbVar;
                    if (i4 == 2) {
                        ozc.O0(i5, iwbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final la5 la5Var2 = la5Var;
                        long j3 = la5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            m41.c0(kh6.M0(2131742449, null));
                            za5Var2.d = false;
                            if (!za5Var2.f) {
                                za5Var2.f = true;
                                za5Var2.b.a();
                            }
                            if (!za5Var2.e) {
                                za5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        za5Var2.d = true;
                        l61 l61Var2 = i3;
                        l61Var2.setLoading(true);
                        np1 np1Var2 = np1Var;
                        np1Var2.run();
                        final uq7 uq7Var2 = uq7Var;
                        final qv0 qv0Var = new qv0(za5Var2, l61Var2, uq7Var2, iwbVar2, np1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final za5 za5Var3 = za5.this;
                                qv0 qv0Var2 = qv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final la5 la5Var3 = la5Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final uq7 uq7Var3 = uq7Var2;
                                final iwb iwbVar3 = iwbVar2;
                                h85 h85Var = (h85) obj;
                                String str4 = (String) obj2;
                                if (!za5Var3.e) {
                                    if (h85Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                qv0Var2.a(kh6.M0(2131742450, null));
                                                return;
                                            }
                                            final h85 b = h85Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final h85 h85Var2 = h85.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = ab5.f(h85Var2, str5, bArr4);
                                                    final za5 za5Var4 = za5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final la5 la5Var4 = la5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final uq7 uq7Var4 = uq7Var3;
                                                    final iwb iwbVar4 = iwbVar3;
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            za5 za5Var5 = za5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            h85 h85Var3 = h85Var2;
                                                            la5 la5Var5 = la5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            uq7 uq7Var5 = uq7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            iwb iwbVar5 = iwbVar4;
                                                            try {
                                                                if (!za5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(h85Var3, la5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new na5(i8, cVar4, uq7Var5, za5Var5, str6, bArr5, bArr6, iwbVar5));
                                                                }
                                                            } finally {
                                                                h85Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        m41.c0(kh6.M0(2131742450, null));
                                        za5Var3.d = false;
                                        if (!za5Var3.f) {
                                            za5Var3.f = true;
                                            za5Var3.b.a();
                                        }
                                        if (!za5Var3.e) {
                                            za5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    qv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(uq7Var, za5Var);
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

    public static byte[] f(h85 h85Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(h85Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            mf4.g(e, true);
            return null;
        }
    }
}
