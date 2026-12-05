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
public abstract class p95 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, hvb hvbVar) {
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(38.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(user);
        bf0Var.g(user, pc0Var);
        linearLayout.addView(bf0Var, j0f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = b95.v(context, charSequence, 20, hvbVar);
        v.setTypeface(pl.o());
        linearLayout.addView(v, j0f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = bjc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(b95.g(context, "@" + p, hvbVar), j0f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), j0f.o(-1, 12));
    }

    public static void b(gp7 gp7Var, o95 o95Var) {
        gp7Var.c0 = false;
        gp7Var.x0 = new gu(o95Var, (byte) 2);
        gp7Var.setOnDismissListener(new o1(o95Var, (byte) 23));
        gp7Var.show();
        pl.f3(new vh4(o95Var, gp7Var, (byte) 21), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final hvb hvbVar, m95 m95Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final gp7 gp7Var = new gp7(context, hvbVar, new View[0]);
        gp7Var.z0(lvb.v0(lvb.a7, hvbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ag6.V(null, null, 2131742788, bjc.r(user)), hvbVar);
        LinearLayout i5 = io9.i(context, 1);
        i5.setPadding(pl.M(20.0f), pl.M(16.0f), pl.M(20.0f), pl.M(16.0f));
        int M = pl.M(16.0f);
        int i6 = lvb.d6;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i6, hvbVar));
        fwb M2 = jwb.M(i6);
        i5.setBackground(b0);
        jwb.j(i5, b0, M2, null, hvbVar);
        if (equals) {
            i2 = 2131742582;
        } else {
            i2 = 2131742776;
        }
        TextView v = b95.v(context, ag6.M0(i2, null), 14, hvbVar);
        v.setGravity(3);
        v.setTypeface(pl.o());
        if (equals) {
            i3 = lvb.L6;
        } else {
            i3 = lvb.q7;
        }
        jwb.X(v, i3, hvbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, j0f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = ag6.M0(2131742775, null);
            i4 = 16;
        }
        TextView v2 = b95.v(context, M0, i4, hvbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, j0f.o(-1, -2));
        l95 l95Var = new l95(context, 320);
        l95Var.addView(i5);
        linearLayout.addView(l95Var, j0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        fp7 fp7Var = new fp7(context);
        fp7Var.getContent().addView(linearLayout, j0f.c(-2.0f, -1));
        gp7Var.y0(fp7Var);
        LinearLayout i7 = io9.i(context, 1);
        if (equals) {
            TextView v3 = b95.v(context, ag6.M0(2131742601, null), 14, hvbVar);
            v3.setGravity(3);
            jwb.X(v3, lvb.z6, hvbVar);
            i7.addView(v3, j0f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setText(ag6.M0(2131752562, null));
        final b61 i8 = wub.i(24, hvbVar, context, true);
        i8.setText(ag6.M0(2131742584, null));
        linearLayout2.addView(b61Var, j0f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, j0f.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        gp7Var.A0(i7);
        final o95 o95Var = new o95(gp7Var, m95Var);
        final ai4 ai4Var = new ai4(o95Var, i8, b61Var, (byte) 20);
        o95Var.g = ai4Var;
        b61Var.setOnClickListener(new e95(o95Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final o95 o95Var2 = o95Var;
                if (!o95Var2.a() && !o95Var2.d) {
                    o95Var2.d = true;
                    final b61 b61Var2 = i8;
                    b61Var2.setLoading(true);
                    final ai4 ai4Var2 = ai4Var;
                    ai4Var2.run();
                    final int i9 = i;
                    final gp7 gp7Var2 = gp7Var;
                    final hvb hvbVar2 = hvbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new yjc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            o95 o95Var3 = o95Var2;
                            b61 b61Var3 = b61Var2;
                            gp7 gp7Var3 = gp7Var2;
                            hvb hvbVar3 = hvbVar2;
                            ai4 ai4Var3 = ai4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            v65 v65Var = (v65) obj;
                            String str4 = (String) obj2;
                            if (!o95Var3.e) {
                                if (v65Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        v65 b = v65Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.b(new yk0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, o95Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    c41.c0(ag6.M0(2131742458, null));
                                    o95Var3.d = false;
                                    if (!o95Var3.f) {
                                        o95Var3.f = true;
                                        o95Var3.b.a();
                                    }
                                    if (!o95Var3.e) {
                                        o95Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                o95Var3.d = false;
                                b61Var3.setLoading(false);
                                if (str4 != null) {
                                    c41.d0(str4, gp7Var3.E, hvbVar3);
                                }
                                ai4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(gp7Var, o95Var);
        ai4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final a95 a95Var, final String str, final byte[] bArr, final hvb hvbVar, m95 m95Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final gp7 gp7Var = new gp7(context, hvbVar, new View[0]);
        gp7Var.z0(lvb.v0(lvb.a7, hvbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ag6.V(null, null, 2131742787, bjc.r(user)), hvbVar);
        czc czcVar = new czc(context, 2131232842, 24);
        czcVar.getCardHolderView().setMaxLines(2);
        czcVar.getCardHolderView().setSingleLine(false);
        List<z85> list = a95Var.b;
        czcVar.setCardHolder(w0d.a0(((z85) list.get(0)).a));
        vn balanceView = czcVar.getBalanceView();
        long j = a95Var.c;
        balanceView.setText(b95.j(j));
        czcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(czcVar, j0f.o(-1, -2));
        LinearLayout F = b95.F(context, ag6.M0(2131742799, null), hvbVar);
        for (z85 z85Var : list) {
            if (z85Var.b != null && z85Var.d == null) {
                i2 = 2131742745;
            } else {
                i2 = 2131742494;
            }
            String M0 = ag6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = b95.C(z85Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(b95.b(context, M0, ag6.V(null, null, 2131742489, objArr), b95.a(-z85Var.e), z85Var.d, hvbVar), j0f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        l95 l95Var = new l95(context, 240);
        l95Var.addView(linearLayout3);
        linearLayout.addView(l95Var, j0f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        fp7 fp7Var = new fp7(context);
        fp7Var.getContent().addView(linearLayout, j0f.c(-2.0f, -1));
        gp7Var.y0(fp7Var);
        LinearLayout i3 = io9.i(context, 1);
        TextView v = b95.v(context, null, 14, hvbVar);
        jwb.X(v, lvb.z6, hvbVar);
        i3.addView(v, j0f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.setRoundRadius(24);
        b61Var.e();
        b61Var.setText(ag6.M0(2131742735, null));
        linearLayout4.addView(b61Var, j0f.m(1.0f, 0, 44, 0, 6, 0));
        final b61 i4 = wub.i(24, hvbVar, context, true);
        i4.setText(ag6.M0(2131742760, null));
        linearLayout4.addView(i4, j0f.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        gp7Var.A0(i3);
        final o95 o95Var = new o95(gp7Var, m95Var);
        final int[] iArr = {0};
        final dp1 dp1Var = new dp1(o95Var, i4, iArr, b61Var, (byte) 29);
        final Runnable[] runnableArr = {new nd7(o95Var, iArr, v, dp1Var, D, a95Var, (byte) 16)};
        nt7 nt7Var = new nt7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= a95Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        rt7.f(i).a(nt7Var, rt7.e4);
        o95Var.h = new en3(i, nt7Var, (byte) 14);
        o95Var.g = dp1Var;
        b61Var.setOnClickListener(new e95(o95Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final o95 o95Var2 = o95.this;
                if (!o95Var2.a() && !o95Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final hvb hvbVar2 = hvbVar;
                    if (i5 == 2) {
                        pyc.O0(i6, hvbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final a95 a95Var2 = a95Var;
                        long j2 = a95Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            c41.c0(ag6.M0(2131742457, null));
                            o95Var2.d = false;
                            if (!o95Var2.f) {
                                o95Var2.f = true;
                                o95Var2.b.a();
                            }
                            if (!o95Var2.e) {
                                o95Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        o95Var2.d = true;
                        b61 b61Var2 = i4;
                        b61Var2.setLoading(true);
                        dp1 dp1Var2 = dp1Var;
                        dp1Var2.run();
                        final gp7 gp7Var2 = gp7Var;
                        final gv0 gv0Var = new gv0(o95Var2, b61Var2, gp7Var2, hvbVar2, dp1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new yjc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final o95 o95Var3 = o95.this;
                                gv0 gv0Var2 = gv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final a95 a95Var3 = a95Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final gp7 gp7Var3 = gp7Var2;
                                final hvb hvbVar3 = hvbVar2;
                                v65 v65Var = (v65) obj;
                                String str4 = (String) obj2;
                                if (!o95Var3.e) {
                                    if (v65Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                gv0Var2.a(ag6.M0(2131742458, null));
                                                return;
                                            }
                                            final v65 b = v65Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final v65 v65Var2 = v65.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = p95.f(v65Var2, str5, bArr4);
                                                    final o95 o95Var4 = o95Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final a95 a95Var4 = a95Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final gp7 gp7Var4 = gp7Var3;
                                                    final hvb hvbVar4 = hvbVar3;
                                                    pl.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            o95 o95Var5 = o95.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            v65 v65Var3 = v65Var2;
                                                            a95 a95Var5 = a95Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            gp7 gp7Var5 = gp7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            hvb hvbVar5 = hvbVar4;
                                                            try {
                                                                if (!o95Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(v65Var3, a95Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new c95(i9, cVar4, gp7Var5, o95Var5, str6, bArr5, bArr6, hvbVar5));
                                                                }
                                                            } finally {
                                                                v65Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        c41.c0(ag6.M0(2131742458, null));
                                        o95Var3.d = false;
                                        if (!o95Var3.f) {
                                            o95Var3.f = true;
                                            o95Var3.b.a();
                                        }
                                        if (!o95Var3.e) {
                                            o95Var3.a.dismiss();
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
        b(gp7Var, o95Var);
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

    public static byte[] f(v65 v65Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(v65Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ef4.g(e, true);
            return null;
        }
    }
}
