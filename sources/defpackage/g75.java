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
public abstract class g75 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, wqb wqbVar) {
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(38.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        df0Var.g(user, rc0Var);
        linearLayout.addView(df0Var, dve.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = s65.v(context, charSequence, 20, wqbVar);
        v.setTypeface(hm.o());
        linearLayout.addView(v, dve.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = nec.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(s65.g(context, "@" + p, wqbVar), dve.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), dve.o(-1, 12));
    }

    public static void b(ym7 ym7Var, f75 f75Var) {
        ym7Var.d0 = false;
        ym7Var.z0 = new tu(f75Var, (byte) 2);
        ym7Var.setOnDismissListener(new o1(f75Var, (byte) 22));
        ym7Var.show();
        hm.d3(new vf4(f75Var, ym7Var, (byte) 20), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final wqb wqbVar, d75 d75Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c C = c.C(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final ym7 ym7Var = new ym7(context, wqbVar, new View[0]);
        ym7Var.F0(brb.v0(brb.a7, wqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, nd6.V(null, null, 2131742815, nec.r(user)), wqbVar);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(20.0f), hm.L(16.0f), hm.L(20.0f), hm.L(16.0f));
        int L = hm.L(16.0f);
        int i5 = brb.d6;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i5, wqbVar));
        wrb M = asb.M(i5);
        j.setBackground(b0);
        asb.j(j, b0, M, null, wqbVar);
        if (equals) {
            i2 = 2131742609;
        } else {
            i2 = 2131742803;
        }
        TextView v = s65.v(context, nd6.M0(i2, null), 14, wqbVar);
        v.setGravity(3);
        v.setTypeface(hm.o());
        if (equals) {
            i3 = brb.L6;
        } else {
            i3 = brb.q7;
        }
        asb.X(v, i3, wqbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, dve.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = nd6.M0(2131742802, null);
            i4 = 16;
        }
        TextView v2 = s65.v(context, M0, i4, wqbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, dve.o(-1, -2));
        c75 c75Var = new c75(context, 320);
        c75Var.addView(j);
        linearLayout.addView(c75Var, dve.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        xm7 xm7Var = new xm7(context);
        xm7Var.getContent().addView(linearLayout, dve.c(-2.0f, -1));
        ym7Var.E0(xm7Var);
        LinearLayout j2 = mk9.j(context, 1);
        if (equals) {
            TextView v3 = s65.v(context, nd6.M0(2131742628, null), 14, wqbVar);
            v3.setGravity(3);
            asb.X(v3, brb.z6, wqbVar);
            j2.addView(v3, dve.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.setRoundRadius(24);
        c61Var.e();
        c61Var.setText(nd6.M0(2131752538, null));
        final c61 i6 = yqb.i(24, wqbVar, context, true);
        i6.setText(nd6.M0(2131742611, null));
        linearLayout2.addView(c61Var, dve.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, dve.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        ym7Var.G0(j2);
        final f75 f75Var = new f75(ym7Var, d75Var);
        final wf4 wf4Var = new wf4(f75Var, i6, c61Var, (byte) 21);
        f75Var.g = wf4Var;
        c61Var.setOnClickListener(new v65(f75Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final f75 f75Var2 = f75Var;
                if (!f75Var2.a() && !f75Var2.d) {
                    f75Var2.d = true;
                    final c61 c61Var2 = i6;
                    c61Var2.setLoading(true);
                    final wf4 wf4Var2 = wf4Var;
                    wf4Var2.run();
                    final int i7 = i;
                    final ym7 ym7Var2 = ym7Var;
                    final wqb wqbVar2 = wqbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = C;
                    final byte[] bArr2 = bArr;
                    cVar.E(true, false, false, new kfc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            f75 f75Var3 = f75Var2;
                            c61 c61Var3 = c61Var2;
                            ym7 ym7Var3 = ym7Var2;
                            wqb wqbVar3 = wqbVar2;
                            wf4 wf4Var3 = wf4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            v45 v45Var = (v45) obj;
                            String str4 = (String) obj2;
                            if (!f75Var3.e) {
                                if (v45Var != null && str4 == null) {
                                    if (str3.equals(cVar2.x()) && Arrays.equals(bArr3, cVar2.D())) {
                                        v45 b = v45Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.c(new d94(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, f75Var3, cVar2));
                                        return;
                                    }
                                    d41.c0(nd6.M0(2131742558, null));
                                    f75Var3.d = false;
                                    if (!f75Var3.f) {
                                        f75Var3.f = true;
                                        f75Var3.b.a();
                                    }
                                    if (!f75Var3.e) {
                                        f75Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                f75Var3.d = false;
                                c61Var3.setLoading(false);
                                if (str4 != null) {
                                    d41.d0(str4, ym7Var3.F, wqbVar3);
                                }
                                wf4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(ym7Var, f75Var);
        wf4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final r65 r65Var, final String str, final byte[] bArr, final wqb wqbVar, d75 d75Var) {
        int i2;
        final c C = c.C(i);
        char c = 0;
        final ym7 ym7Var = new ym7(context, wqbVar, new View[0]);
        ym7Var.F0(brb.v0(brb.a7, wqbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, nd6.V(null, null, 2131742814, nec.r(user)), wqbVar);
        kuc kucVar = new kuc(context, 2131232835, 24);
        kucVar.getCardHolderView().setMaxLines(2);
        kucVar.getCardHolderView().setSingleLine(false);
        List<q65> list = r65Var.b;
        kucVar.setCardHolder(gwc.a0(((q65) list.get(0)).a));
        jo balanceView = kucVar.getBalanceView();
        long j = r65Var.c;
        balanceView.setText(s65.j(j));
        kucVar.getUsdBalanceView().setText(C.q(j, false));
        linearLayout.addView(kucVar, dve.o(-1, -2));
        LinearLayout F = s65.F(context, nd6.M0(2131742826, null), wqbVar);
        for (q65 q65Var : list) {
            if (q65Var.b != null && q65Var.d == null) {
                i2 = 2131742772;
            } else {
                i2 = 2131742580;
            }
            String M0 = nd6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = s65.C(q65Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(s65.b(context, M0, nd6.V(null, null, 2131742575, objArr), s65.a(-q65Var.e), q65Var.d, wqbVar), dve.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        c75 c75Var = new c75(context, 240);
        c75Var.addView(linearLayout3);
        linearLayout.addView(c75Var, dve.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        xm7 xm7Var = new xm7(context);
        xm7Var.getContent().addView(linearLayout, dve.c(-2.0f, -1));
        ym7Var.E0(xm7Var);
        LinearLayout j2 = mk9.j(context, 1);
        TextView v = s65.v(context, null, 14, wqbVar);
        asb.X(v, brb.z6, wqbVar);
        j2.addView(v, dve.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(16.0f));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.setRoundRadius(24);
        c61Var.e();
        c61Var.setText(nd6.M0(2131742762, null));
        linearLayout4.addView(c61Var, dve.m(1.0f, 0, 44, 0, 6, 0));
        final c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.setText(nd6.M0(2131742787, null));
        linearLayout4.addView(i3, dve.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        ym7Var.G0(j2);
        final f75 f75Var = new f75(ym7Var, d75Var);
        final int[] iArr = {0};
        final bp1 bp1Var = new bp1(f75Var, i3, iArr, c61Var, (byte) 29);
        final Runnable[] runnableArr = {new cb7(f75Var, iArr, v, bp1Var, C, r65Var, (byte) 14)};
        kp7 kp7Var = new kp7() {
            @Override
            public final void didReceivedNotification(int i4, int i5, Object[] objArr2) {
                if (iArr[0] == 2 && C.z() >= r65Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        op7.f(i).a(kp7Var, op7.d4);
        f75Var.h = new om3(i, kp7Var, (byte) 13);
        f75Var.g = bp1Var;
        c61Var.setOnClickListener(new v65(f75Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final f75 f75Var2 = f75.this;
                if (!f75Var2.a() && !f75Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final wqb wqbVar2 = wqbVar;
                    if (i4 == 2) {
                        ytc.L0(i5, wqbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final r65 r65Var2 = r65Var;
                        long j3 = r65Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            d41.c0(nd6.M0(2131742557, null));
                            f75Var2.d = false;
                            if (!f75Var2.f) {
                                f75Var2.f = true;
                                f75Var2.b.a();
                            }
                            if (!f75Var2.e) {
                                f75Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        f75Var2.d = true;
                        c61 c61Var2 = i3;
                        c61Var2.setLoading(true);
                        bp1 bp1Var2 = bp1Var;
                        bp1Var2.run();
                        final ym7 ym7Var2 = ym7Var;
                        final hv0 hv0Var = new hv0(f75Var2, c61Var2, ym7Var2, wqbVar2, bp1Var2, (byte) 7);
                        final c cVar = C;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.E(true, false, false, new kfc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final f75 f75Var3 = f75.this;
                                hv0 hv0Var2 = hv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final r65 r65Var3 = r65Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final ym7 ym7Var3 = ym7Var2;
                                final wqb wqbVar3 = wqbVar2;
                                v45 v45Var = (v45) obj;
                                String str4 = (String) obj2;
                                if (!f75Var3.e) {
                                    if (v45Var != null && str4 == null) {
                                        if (str3.equals(cVar2.x()) && Arrays.equals(bArr3, cVar2.D())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                hv0Var2.a(nd6.M0(2131742558, null));
                                                return;
                                            }
                                            final v45 b = v45Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final v45 v45Var2 = v45.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = g75.f(v45Var2, str5, bArr4);
                                                    final f75 f75Var4 = f75Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final r65 r65Var4 = r65Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final ym7 ym7Var4 = ym7Var3;
                                                    final wqb wqbVar4 = wqbVar3;
                                                    hm.c3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            f75 f75Var5 = f75.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            v45 v45Var3 = v45Var2;
                                                            r65 r65Var5 = r65Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            ym7 ym7Var5 = ym7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            wqb wqbVar5 = wqbVar4;
                                                            try {
                                                                if (!f75Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(v45Var3, r65Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new t65(i8, cVar4, ym7Var5, f75Var5, str6, bArr5, bArr6, wqbVar5));
                                                                }
                                                            } finally {
                                                                v45Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        d41.c0(nd6.M0(2131742558, null));
                                        f75Var3.d = false;
                                        if (!f75Var3.f) {
                                            f75Var3.f = true;
                                            f75Var3.b.a();
                                        }
                                        if (!f75Var3.e) {
                                            f75Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    hv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(ym7Var, f75Var);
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

    public static byte[] f(v45 v45Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(v45Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }
}
