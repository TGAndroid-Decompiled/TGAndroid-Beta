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

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, atb atbVar) {
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(38.0f));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        linearLayout.addView(ne0Var, vxe.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = x75.v(context, charSequence, 20, atbVar);
        v.setTypeface(gl.o());
        linearLayout.addView(v, vxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = rgc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(x75.g(context, "@" + p, atbVar), vxe.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), vxe.o(-1, 12));
    }

    public static void b(fo7 fo7Var, k85 k85Var) {
        fo7Var.c0 = false;
        fo7Var.x0 = new st(k85Var, (byte) 2);
        fo7Var.setOnDismissListener(new o1(k85Var, (byte) 23));
        fo7Var.show();
        gl.e3(new nh4(k85Var, fo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final atb atbVar, i85 i85Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final fo7 fo7Var = new fo7(context, atbVar, new View[0]);
        fo7Var.z0(etb.v0(etb.a7, atbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ue6.V(null, null, 2131742834, rgc.r(user)), atbVar);
        LinearLayout i5 = nm9.i(context, 1);
        i5.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
        int M = gl.M(16.0f);
        int i6 = etb.d6;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i6, atbVar));
        ytb M2 = cub.M(i6);
        i5.setBackground(b0);
        cub.j(i5, b0, M2, null, atbVar);
        if (equals) {
            i2 = 2131742628;
        } else {
            i2 = 2131742822;
        }
        TextView v = x75.v(context, ue6.M0(i2, null), 14, atbVar);
        v.setGravity(3);
        v.setTypeface(gl.o());
        if (equals) {
            i3 = etb.L6;
        } else {
            i3 = etb.q7;
        }
        cub.X(v, i3, atbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, vxe.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = ue6.M0(2131742821, null);
            i4 = 16;
        }
        TextView v2 = x75.v(context, M0, i4, atbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, vxe.o(-1, -2));
        h85 h85Var = new h85(context, 320);
        h85Var.addView(i5);
        linearLayout.addView(h85Var, vxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        eo7 eo7Var = new eo7(context);
        eo7Var.getContent().addView(linearLayout, vxe.c(-2.0f, -1));
        fo7Var.y0(eo7Var);
        LinearLayout i7 = nm9.i(context, 1);
        if (equals) {
            TextView v3 = x75.v(context, ue6.M0(2131742647, null), 14, atbVar);
            v3.setGravity(3);
            cub.X(v3, etb.z6, atbVar);
            i7.addView(v3, vxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ue6.M0(2131752562, null));
        final o51 i8 = psb.i(24, atbVar, context, true);
        i8.setText(ue6.M0(2131742630, null));
        linearLayout2.addView(o51Var, vxe.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, vxe.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        fo7Var.A0(i7);
        final k85 k85Var = new k85(fo7Var, i85Var);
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
                    final fo7 fo7Var2 = fo7Var;
                    final atb atbVar2 = atbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new ohc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            k85 k85Var3 = k85Var2;
                            o51 o51Var3 = o51Var2;
                            fo7 fo7Var3 = fo7Var2;
                            atb atbVar3 = atbVar2;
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
                                    p31.c0(ue6.M0(2131742504, null));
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
                                    p31.d0(str4, fo7Var3.E, atbVar3);
                                }
                                tg4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(fo7Var, k85Var);
        tg4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final w75 w75Var, final String str, final byte[] bArr, final atb atbVar, i85 i85Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final fo7 fo7Var = new fo7(context, atbVar, new View[0]);
        fo7Var.z0(etb.v0(etb.a7, atbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ue6.V(null, null, 2131742833, rgc.r(user)), atbVar);
        pwc pwcVar = new pwc(context, 2131232838, 24);
        pwcVar.getCardHolderView().setMaxLines(2);
        pwcVar.getCardHolderView().setSingleLine(false);
        List<v75> list = w75Var.b;
        pwcVar.setCardHolder(myc.a0(((v75) list.get(0)).a));
        hn balanceView = pwcVar.getBalanceView();
        long j = w75Var.c;
        balanceView.setText(x75.j(j));
        pwcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(pwcVar, vxe.o(-1, -2));
        LinearLayout F = x75.F(context, ue6.M0(2131742845, null), atbVar);
        for (v75 v75Var : list) {
            if (v75Var.b != null && v75Var.d == null) {
                i2 = 2131742791;
            } else {
                i2 = 2131742540;
            }
            String M0 = ue6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = x75.C(v75Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(x75.b(context, M0, ue6.V(null, null, 2131742535, objArr), x75.a(-v75Var.e), v75Var.d, atbVar), vxe.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        h85 h85Var = new h85(context, 240);
        h85Var.addView(linearLayout3);
        linearLayout.addView(h85Var, vxe.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        eo7 eo7Var = new eo7(context);
        eo7Var.getContent().addView(linearLayout, vxe.c(-2.0f, -1));
        fo7Var.y0(eo7Var);
        LinearLayout i3 = nm9.i(context, 1);
        TextView v = x75.v(context, null, 14, atbVar);
        cub.X(v, etb.z6, atbVar);
        i3.addView(v, vxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ue6.M0(2131742781, null));
        linearLayout4.addView(o51Var, vxe.m(1.0f, 0, 44, 0, 6, 0));
        final o51 i4 = psb.i(24, atbVar, context, true);
        i4.setText(ue6.M0(2131742806, null));
        linearLayout4.addView(i4, vxe.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        fo7Var.A0(i3);
        final k85 k85Var = new k85(fo7Var, i85Var);
        final int[] iArr = {0};
        final po1 po1Var = new po1(k85Var, i4, iArr, o51Var, (byte) 29);
        final Runnable[] runnableArr = {new jc7(k85Var, iArr, v, po1Var, D, w75Var, (byte) 16)};
        kr7 kr7Var = new kr7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= w75Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        or7.f(i).a(kr7Var, or7.c4);
        k85Var.h = new lm3(i, kr7Var, (byte) 13);
        k85Var.g = po1Var;
        o51Var.setOnClickListener(new a85(k85Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final k85 k85Var2 = k85.this;
                if (!k85Var2.a() && !k85Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final atb atbVar2 = atbVar;
                    if (i5 == 2) {
                        dwc.O0(i6, atbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final w75 w75Var2 = w75Var;
                        long j2 = w75Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            p31.c0(ue6.M0(2131742503, null));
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
                        final fo7 fo7Var2 = fo7Var;
                        final tu0 tu0Var = new tu0(k85Var2, o51Var2, fo7Var2, atbVar2, po1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new ohc() {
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
                                final fo7 fo7Var3 = fo7Var2;
                                final atb atbVar3 = atbVar2;
                                r55 r55Var = (r55) obj;
                                String str4 = (String) obj2;
                                if (!k85Var3.e) {
                                    if (r55Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                tu0Var2.a(ue6.M0(2131742504, null));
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
                                                    final fo7 fo7Var4 = fo7Var3;
                                                    final atb atbVar4 = atbVar3;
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
                                                            fo7 fo7Var5 = fo7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            atb atbVar5 = atbVar4;
                                                            try {
                                                                if (!k85Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(r55Var3, w75Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new y75(i9, cVar4, fo7Var5, k85Var5, str6, bArr5, bArr6, atbVar5));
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
                                        p31.c0(ue6.M0(2131742504, null));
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
        b(fo7Var, k85Var);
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
