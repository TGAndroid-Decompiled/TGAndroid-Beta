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
public abstract class v95 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, nvb nvbVar) {
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(38.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        gf0Var.g(user, uc0Var);
        linearLayout.addView(gf0Var, n0f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = h95.v(context, charSequence, 20, nvbVar);
        v.setTypeface(ul.o());
        linearLayout.addView(v, n0f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = ijc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(h95.g(context, "@" + p, nvbVar), n0f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), n0f.o(-1, 12));
    }

    public static void b(mp7 mp7Var, u95 u95Var) {
        mp7Var.c0 = false;
        mp7Var.x0 = new lu(u95Var, (byte) 2);
        mp7Var.setOnDismissListener(new o1(u95Var, (byte) 23));
        mp7Var.show();
        ul.f3(new zh4(u95Var, mp7Var, (byte) 21), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final nvb nvbVar, s95 s95Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final mp7 mp7Var = new mp7(context, nvbVar, new View[0]);
        mp7Var.z0(svb.w0(svb.a7, nvbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, fg6.V(null, null, 2131742789, ijc.r(user)), nvbVar);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(20.0f), ul.M(16.0f), ul.M(20.0f), ul.M(16.0f));
        int M = ul.M(16.0f);
        int i5 = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i5, nvbVar));
        mwb M2 = qwb.M(i5);
        j.setBackground(b0);
        qwb.j(j, b0, M2, null, nvbVar);
        if (equals) {
            i2 = 2131742583;
        } else {
            i2 = 2131742777;
        }
        TextView v = h95.v(context, fg6.M0(i2, null), 14, nvbVar);
        v.setGravity(3);
        v.setTypeface(ul.o());
        if (equals) {
            i3 = svb.L6;
        } else {
            i3 = svb.q7;
        }
        qwb.X(v, i3, nvbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, n0f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = fg6.M0(2131742776, null);
            i4 = 16;
        }
        TextView v2 = h95.v(context, M0, i4, nvbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, n0f.o(-1, -2));
        r95 r95Var = new r95(context, 320);
        r95Var.addView(j);
        linearLayout.addView(r95Var, n0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        lp7 lp7Var = new lp7(context);
        lp7Var.getContent().addView(linearLayout, n0f.c(-2.0f, -1));
        mp7Var.y0(lp7Var);
        LinearLayout j2 = to9.j(context, 1);
        if (equals) {
            TextView v3 = h95.v(context, fg6.M0(2131742602, null), 14, nvbVar);
            v3.setGravity(3);
            qwb.X(v3, svb.z6, nvbVar);
            j2.addView(v3, n0f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.setRoundRadius(24);
        g61Var.e();
        g61Var.setText(fg6.M0(2131752563, null));
        final g61 i6 = pvb.i(24, nvbVar, context, true);
        i6.setText(fg6.M0(2131742585, null));
        linearLayout2.addView(g61Var, n0f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, n0f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        mp7Var.A0(j2);
        final u95 u95Var = new u95(mp7Var, s95Var);
        final ei4 ei4Var = new ei4(u95Var, i6, g61Var, (byte) 20);
        u95Var.g = ei4Var;
        g61Var.setOnClickListener(new k95(u95Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final u95 u95Var2 = u95Var;
                if (!u95Var2.a() && !u95Var2.d) {
                    u95Var2.d = true;
                    final g61 g61Var2 = i6;
                    g61Var2.setLoading(true);
                    final ei4 ei4Var2 = ei4Var;
                    ei4Var2.run();
                    final int i7 = i;
                    final mp7 mp7Var2 = mp7Var;
                    final nvb nvbVar2 = nvbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new fkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            u95 u95Var3 = u95Var2;
                            g61 g61Var3 = g61Var2;
                            mp7 mp7Var3 = mp7Var2;
                            nvb nvbVar3 = nvbVar2;
                            ei4 ei4Var3 = ei4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            b75 b75Var = (b75) obj;
                            String str4 = (String) obj2;
                            if (!u95Var3.e) {
                                if (b75Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        b75 b = b75Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.b(new el0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, u95Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    h41.c0(fg6.M0(2131742459, null));
                                    u95Var3.d = false;
                                    if (!u95Var3.f) {
                                        u95Var3.f = true;
                                        u95Var3.b.a();
                                    }
                                    if (!u95Var3.e) {
                                        u95Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                u95Var3.d = false;
                                g61Var3.setLoading(false);
                                if (str4 != null) {
                                    h41.d0(str4, mp7Var3.E, nvbVar3);
                                }
                                ei4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(mp7Var, u95Var);
        ei4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final g95 g95Var, final String str, final byte[] bArr, final nvb nvbVar, s95 s95Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final mp7 mp7Var = new mp7(context, nvbVar, new View[0]);
        mp7Var.z0(svb.w0(svb.a7, nvbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, fg6.V(null, null, 2131742788, ijc.r(user)), nvbVar);
        jzc jzcVar = new jzc(context, 2131232842, 24);
        jzcVar.getCardHolderView().setMaxLines(2);
        jzcVar.getCardHolderView().setSingleLine(false);
        List<f95> list = g95Var.b;
        jzcVar.setCardHolder(d1d.a0(((f95) list.get(0)).a));
        ao balanceView = jzcVar.getBalanceView();
        long j = g95Var.c;
        balanceView.setText(h95.j(j));
        jzcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(jzcVar, n0f.o(-1, -2));
        LinearLayout F = h95.F(context, fg6.M0(2131742800, null), nvbVar);
        for (f95 f95Var : list) {
            if (f95Var.b != null && f95Var.d == null) {
                i2 = 2131742746;
            } else {
                i2 = 2131742495;
            }
            String M0 = fg6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = h95.C(f95Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(h95.b(context, M0, fg6.V(null, null, 2131742490, objArr), h95.a(-f95Var.e), f95Var.d, nvbVar), n0f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        r95 r95Var = new r95(context, 240);
        r95Var.addView(linearLayout3);
        linearLayout.addView(r95Var, n0f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        lp7 lp7Var = new lp7(context);
        lp7Var.getContent().addView(linearLayout, n0f.c(-2.0f, -1));
        mp7Var.y0(lp7Var);
        LinearLayout j2 = to9.j(context, 1);
        TextView v = h95.v(context, null, 14, nvbVar);
        qwb.X(v, svb.z6, nvbVar);
        j2.addView(v, n0f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(16.0f));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.setRoundRadius(24);
        g61Var.e();
        g61Var.setText(fg6.M0(2131742736, null));
        linearLayout4.addView(g61Var, n0f.m(1.0f, 0, 44, 0, 6, 0));
        final g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.setText(fg6.M0(2131742761, null));
        linearLayout4.addView(i3, n0f.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        mp7Var.A0(j2);
        final u95 u95Var = new u95(mp7Var, s95Var);
        final int[] iArr = {0};
        final jp1 jp1Var = new jp1(u95Var, i3, iArr, g61Var, (byte) 29);
        final Runnable[] runnableArr = {new ge7(u95Var, iArr, v, jp1Var, D, g95Var, (byte) 16)};
        ut7 ut7Var = new ut7() {
            @Override
            public final void didReceivedNotification(int i4, int i5, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= g95Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        yt7.f(i).a(ut7Var, yt7.e4);
        u95Var.h = new kn3(i, ut7Var, (byte) 14);
        u95Var.g = jp1Var;
        g61Var.setOnClickListener(new k95(u95Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final u95 u95Var2 = u95.this;
                if (!u95Var2.a() && !u95Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final nvb nvbVar2 = nvbVar;
                    if (i4 == 2) {
                        wyc.O0(i5, nvbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final g95 g95Var2 = g95Var;
                        long j3 = g95Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            h41.c0(fg6.M0(2131742458, null));
                            u95Var2.d = false;
                            if (!u95Var2.f) {
                                u95Var2.f = true;
                                u95Var2.b.a();
                            }
                            if (!u95Var2.e) {
                                u95Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        u95Var2.d = true;
                        g61 g61Var2 = i3;
                        g61Var2.setLoading(true);
                        jp1 jp1Var2 = jp1Var;
                        jp1Var2.run();
                        final mp7 mp7Var2 = mp7Var;
                        final lv0 lv0Var = new lv0(u95Var2, g61Var2, mp7Var2, nvbVar2, jp1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new fkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final u95 u95Var3 = u95.this;
                                lv0 lv0Var2 = lv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final g95 g95Var3 = g95Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final mp7 mp7Var3 = mp7Var2;
                                final nvb nvbVar3 = nvbVar2;
                                b75 b75Var = (b75) obj;
                                String str4 = (String) obj2;
                                if (!u95Var3.e) {
                                    if (b75Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                lv0Var2.a(fg6.M0(2131742459, null));
                                                return;
                                            }
                                            final b75 b = b75Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final b75 b75Var2 = b75.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = v95.f(b75Var2, str5, bArr4);
                                                    final u95 u95Var4 = u95Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final g95 g95Var4 = g95Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final mp7 mp7Var4 = mp7Var3;
                                                    final nvb nvbVar4 = nvbVar3;
                                                    ul.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            u95 u95Var5 = u95.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            b75 b75Var3 = b75Var2;
                                                            g95 g95Var5 = g95Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            mp7 mp7Var5 = mp7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            nvb nvbVar5 = nvbVar4;
                                                            try {
                                                                if (!u95Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(b75Var3, g95Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new i95(i8, cVar4, mp7Var5, u95Var5, str6, bArr5, bArr6, nvbVar5));
                                                                }
                                                            } finally {
                                                                b75Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        h41.c0(fg6.M0(2131742459, null));
                                        u95Var3.d = false;
                                        if (!u95Var3.f) {
                                            u95Var3.f = true;
                                            u95Var3.b.a();
                                        }
                                        if (!u95Var3.e) {
                                            u95Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    lv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(mp7Var, u95Var);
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

    public static byte[] f(b75 b75Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(b75Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            if4.g(e, true);
            return null;
        }
    }
}
