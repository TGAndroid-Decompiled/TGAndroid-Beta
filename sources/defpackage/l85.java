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
public abstract class l85 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, vsb vsbVar) {
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(38.0f));
        bc0 bc0Var = new bc0((vsb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        linearLayout.addView(ne0Var, rxe.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = x75.v(context, charSequence, 20, vsbVar);
        v.setTypeface(gl.o());
        linearLayout.addView(v, rxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = lgc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(x75.g(context, "@" + p, vsbVar), rxe.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), rxe.o(-1, 12));
    }

    public static void b(eo7 eo7Var, k85 k85Var) {
        eo7Var.c0 = false;
        eo7Var.x0 = new st(k85Var, (byte) 2);
        eo7Var.setOnDismissListener(new o1(k85Var, (byte) 23));
        eo7Var.show();
        gl.e3(new nh4(k85Var, eo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final vsb vsbVar, i85 i85Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final eo7 eo7Var = new eo7(context, vsbVar, new View[0]);
        eo7Var.z0(zsb.v0(zsb.a7, vsbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ue6.V(null, null, 2131742839, lgc.r(user)), vsbVar);
        LinearLayout i5 = jm9.i(context, 1);
        i5.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
        int M = gl.M(16.0f);
        int i6 = zsb.d6;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i6, vsbVar));
        ttb M2 = xtb.M(i6);
        i5.setBackground(b0);
        xtb.j(i5, b0, M2, null, vsbVar);
        if (equals) {
            i2 = 2131742633;
        } else {
            i2 = 2131742827;
        }
        TextView v = x75.v(context, ue6.M0(i2, null), 14, vsbVar);
        v.setGravity(3);
        v.setTypeface(gl.o());
        if (equals) {
            i3 = zsb.L6;
        } else {
            i3 = zsb.q7;
        }
        xtb.X(v, i3, vsbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, rxe.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = ue6.M0(2131742826, null);
            i4 = 16;
        }
        TextView v2 = x75.v(context, M0, i4, vsbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, rxe.o(-1, -2));
        h85 h85Var = new h85(context, 320);
        h85Var.addView(i5);
        linearLayout.addView(h85Var, rxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        do7 do7Var = new do7(context);
        do7Var.getContent().addView(linearLayout, rxe.c(-2.0f, -1));
        eo7Var.y0(do7Var);
        LinearLayout i7 = jm9.i(context, 1);
        if (equals) {
            TextView v3 = x75.v(context, ue6.M0(2131742652, null), 14, vsbVar);
            v3.setGravity(3);
            xtb.X(v3, zsb.z6, vsbVar);
            i7.addView(v3, rxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(vsbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ue6.M0(2131752562, null));
        final o51 i8 = ksb.i(24, vsbVar, context, true);
        i8.setText(ue6.M0(2131742635, null));
        linearLayout2.addView(o51Var, rxe.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, rxe.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        eo7Var.A0(i7);
        final k85 k85Var = new k85(eo7Var, i85Var);
        final tg4 tg4Var = new tg4(k85Var, i8, o51Var, (byte) 20);
        k85Var.g = tg4Var;
        o51Var.setOnClickListener(new a85(k85Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final k85 k85Var2 = k85Var;
                if (!k85Var2.a() && !k85Var2.d) {
                    k85Var2.d = true;
                    final o51 o51Var2 = i8;
                    o51Var2.setLoading(true);
                    final tg4 tg4Var2 = tg4Var;
                    tg4Var2.run();
                    final int i9 = i;
                    final eo7 eo7Var2 = eo7Var;
                    final vsb vsbVar2 = vsbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new ihc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            k85 k85Var3 = k85Var2;
                            o51 o51Var3 = o51Var2;
                            eo7 eo7Var3 = eo7Var2;
                            vsb vsbVar3 = vsbVar2;
                            tg4 tg4Var3 = tg4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            r55 r55Var = (r55) obj;
                            String str4 = (String) obj2;
                            if (!k85Var3.e) {
                                if (r55Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        r55 b = r55Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.c(new g94(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, k85Var3, cVar2));
                                        return;
                                    }
                                    p31.c0(ue6.M0(2131742509, null));
                                    k85Var3.d = false;
                                    if (!k85Var3.f) {
                                        k85Var3.f = true;
                                        k85Var3.b.a();
                                    }
                                    if (!k85Var3.e) {
                                        k85Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                k85Var3.d = false;
                                o51Var3.setLoading(false);
                                if (str4 != null) {
                                    p31.d0(str4, eo7Var3.E, vsbVar3);
                                }
                                tg4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(eo7Var, k85Var);
        tg4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final w75 w75Var, final String str, final byte[] bArr, final vsb vsbVar, i85 i85Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final eo7 eo7Var = new eo7(context, vsbVar, new View[0]);
        eo7Var.z0(zsb.v0(zsb.a7, vsbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ue6.V(null, null, 2131742838, lgc.r(user)), vsbVar);
        lwc lwcVar = new lwc(context, 2131232837, 24);
        lwcVar.getCardHolderView().setMaxLines(2);
        lwcVar.getCardHolderView().setSingleLine(false);
        List<v75> list = w75Var.b;
        lwcVar.setCardHolder(iyc.Z(((v75) list.get(0)).a));
        hn balanceView = lwcVar.getBalanceView();
        long j = w75Var.c;
        balanceView.setText(x75.j(j));
        lwcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(lwcVar, rxe.o(-1, -2));
        LinearLayout F = x75.F(context, ue6.M0(2131742850, null), vsbVar);
        for (v75 v75Var : list) {
            if (v75Var.b != null && v75Var.d == null) {
                i2 = 2131742796;
            } else {
                i2 = 2131742545;
            }
            String M0 = ue6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = x75.C(v75Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(x75.b(context, M0, ue6.V(null, null, 2131742540, objArr), x75.a(-v75Var.e), v75Var.d, vsbVar), rxe.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        h85 h85Var = new h85(context, 240);
        h85Var.addView(linearLayout3);
        linearLayout.addView(h85Var, rxe.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        do7 do7Var = new do7(context);
        do7Var.getContent().addView(linearLayout, rxe.c(-2.0f, -1));
        eo7Var.y0(do7Var);
        LinearLayout i3 = jm9.i(context, 1);
        TextView v = x75.v(context, null, 14, vsbVar);
        xtb.X(v, zsb.z6, vsbVar);
        i3.addView(v, rxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(vsbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ue6.M0(2131742786, null));
        linearLayout4.addView(o51Var, rxe.m(1.0f, 0, 44, 0, 6, 0));
        final o51 i4 = ksb.i(24, vsbVar, context, true);
        i4.setText(ue6.M0(2131742811, null));
        linearLayout4.addView(i4, rxe.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        eo7Var.A0(i3);
        final k85 k85Var = new k85(eo7Var, i85Var);
        final int[] iArr = {0};
        final po1 po1Var = new po1(k85Var, i4, iArr, o51Var, (byte) 29);
        final Runnable[] runnableArr = {new jc7(k85Var, iArr, v, po1Var, D, w75Var, (byte) 16)};
        gr7 gr7Var = new gr7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= w75Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        kr7.f(i).a(gr7Var, kr7.c4);
        k85Var.h = new lm3(i, gr7Var, (byte) 13);
        k85Var.g = po1Var;
        o51Var.setOnClickListener(new a85(k85Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final k85 k85Var2 = k85.this;
                if (!k85Var2.a() && !k85Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final vsb vsbVar2 = vsbVar;
                    if (i5 == 2) {
                        zvc.N0(i6, vsbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final w75 w75Var2 = w75Var;
                        long j2 = w75Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            p31.c0(ue6.M0(2131742508, null));
                            k85Var2.d = false;
                            if (!k85Var2.f) {
                                k85Var2.f = true;
                                k85Var2.b.a();
                            }
                            if (!k85Var2.e) {
                                k85Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        k85Var2.d = true;
                        o51 o51Var2 = i4;
                        o51Var2.setLoading(true);
                        po1 po1Var2 = po1Var;
                        po1Var2.run();
                        final eo7 eo7Var2 = eo7Var;
                        final tu0 tu0Var = new tu0(k85Var2, o51Var2, eo7Var2, vsbVar2, po1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new ihc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final k85 k85Var3 = k85.this;
                                tu0 tu0Var2 = tu0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final w75 w75Var3 = w75Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final eo7 eo7Var3 = eo7Var2;
                                final vsb vsbVar3 = vsbVar2;
                                r55 r55Var = (r55) obj;
                                String str4 = (String) obj2;
                                if (!k85Var3.e) {
                                    if (r55Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                tu0Var2.a(ue6.M0(2131742509, null));
                                                return;
                                            }
                                            final r55 b = r55Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final r55 r55Var2 = r55.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = l85.f(r55Var2, str5, bArr4);
                                                    final k85 k85Var4 = k85Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final w75 w75Var4 = w75Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final eo7 eo7Var4 = eo7Var3;
                                                    final vsb vsbVar4 = vsbVar3;
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            k85 k85Var5 = k85.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            r55 r55Var3 = r55Var2;
                                                            w75 w75Var5 = w75Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            eo7 eo7Var5 = eo7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            vsb vsbVar5 = vsbVar4;
                                                            try {
                                                                if (!k85Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(r55Var3, w75Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new y75(i9, cVar4, eo7Var5, k85Var5, str6, bArr5, bArr6, vsbVar5));
                                                                }
                                                            } finally {
                                                                r55Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        p31.c0(ue6.M0(2131742509, null));
                                        k85Var3.d = false;
                                        if (!k85Var3.f) {
                                            k85Var3.f = true;
                                            k85Var3.b.a();
                                        }
                                        if (!k85Var3.e) {
                                            k85Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    tu0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(eo7Var, k85Var);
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

    public static byte[] f(r55 r55Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(r55Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }
}
