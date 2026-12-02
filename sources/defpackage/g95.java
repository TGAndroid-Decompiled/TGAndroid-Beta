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
public abstract class g95 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, stb stbVar) {
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(38.0f));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        af0Var.g(user, oc0Var);
        linearLayout.addView(af0Var, tye.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = s85.v(context, charSequence, 20, stbVar);
        v.setTypeface(ol.o());
        linearLayout.addView(v, tye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = mhc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(s85.g(context, "@" + p, stbVar), tye.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), tye.o(-1, 12));
    }

    public static void b(vo7 vo7Var, f95 f95Var) {
        vo7Var.c0 = false;
        vo7Var.x0 = new fu(f95Var, (byte) 2);
        vo7Var.setOnDismissListener(new o1(f95Var, (byte) 23));
        vo7Var.show();
        ol.e3(new ji4(f95Var, vo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final stb stbVar, d95 d95Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
        vo7Var.z0(xtb.v0(xtb.a7, stbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, pf6.V(null, null, 2131742833, mhc.r(user)), stbVar);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
        int M = ol.M(16.0f);
        int i5 = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i5, stbVar));
        rub M2 = vub.M(i5);
        j.setBackground(b0);
        vub.j(j, b0, M2, null, stbVar);
        if (equals) {
            i2 = 2131742627;
        } else {
            i2 = 2131742821;
        }
        TextView v = s85.v(context, pf6.M0(i2, null), 14, stbVar);
        v.setGravity(3);
        v.setTypeface(ol.o());
        if (equals) {
            i3 = xtb.L6;
        } else {
            i3 = xtb.q7;
        }
        vub.X(v, i3, stbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, tye.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = pf6.M0(2131742820, null);
            i4 = 16;
        }
        TextView v2 = s85.v(context, M0, i4, stbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, tye.o(-1, -2));
        c95 c95Var = new c95(context, 320);
        c95Var.addView(j);
        linearLayout.addView(c95Var, tye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        uo7 uo7Var = new uo7(context);
        uo7Var.getContent().addView(linearLayout, tye.c(-2.0f, -1));
        vo7Var.y0(uo7Var);
        LinearLayout j2 = dn9.j(context, 1);
        if (equals) {
            TextView v3 = s85.v(context, pf6.M0(2131742646, null), 14, stbVar);
            v3.setGravity(3);
            vub.X(v3, xtb.z6, stbVar);
            j2.addView(v3, tye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.setRoundRadius(24);
        a61Var.e();
        a61Var.setText(pf6.M0(2131752562, null));
        final a61 i6 = utb.i(24, stbVar, context, true);
        i6.setText(pf6.M0(2131742629, null));
        linearLayout2.addView(a61Var, tye.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, tye.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        vo7Var.A0(j2);
        final f95 f95Var = new f95(vo7Var, d95Var);
        final ph4 ph4Var = new ph4(f95Var, i6, a61Var, (byte) 20);
        f95Var.g = ph4Var;
        a61Var.setOnClickListener(new v85(f95Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final f95 f95Var2 = f95Var;
                if (!f95Var2.a() && !f95Var2.d) {
                    f95Var2.d = true;
                    final a61 a61Var2 = i6;
                    a61Var2.setLoading(true);
                    final ph4 ph4Var2 = ph4Var;
                    ph4Var2.run();
                    final int i7 = i;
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
                            f95 f95Var3 = f95Var2;
                            a61 a61Var3 = a61Var2;
                            vo7 vo7Var3 = vo7Var2;
                            stb stbVar3 = stbVar2;
                            ph4 ph4Var3 = ph4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            m65 m65Var = (m65) obj;
                            String str4 = (String) obj2;
                            if (!f95Var3.e) {
                                if (m65Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        m65 b = m65Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.c(new ba4(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, f95Var3, cVar2));
                                        return;
                                    }
                                    b41.c0(pf6.M0(2131742503, null));
                                    f95Var3.d = false;
                                    if (!f95Var3.f) {
                                        f95Var3.f = true;
                                        f95Var3.b.a();
                                    }
                                    if (!f95Var3.e) {
                                        f95Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                f95Var3.d = false;
                                a61Var3.setLoading(false);
                                if (str4 != null) {
                                    b41.d0(str4, vo7Var3.E, stbVar3);
                                }
                                ph4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(vo7Var, f95Var);
        ph4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final r85 r85Var, final String str, final byte[] bArr, final stb stbVar, d95 d95Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final vo7 vo7Var = new vo7(context, stbVar, new View[0]);
        vo7Var.z0(xtb.v0(xtb.a7, stbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, pf6.V(null, null, 2131742832, mhc.r(user)), stbVar);
        lxc lxcVar = new lxc(context, 2131232838, 24);
        lxcVar.getCardHolderView().setMaxLines(2);
        lxcVar.getCardHolderView().setSingleLine(false);
        List<q85> list = r85Var.b;
        lxcVar.setCardHolder(hzc.a0(((q85) list.get(0)).a));
        un balanceView = lxcVar.getBalanceView();
        long j = r85Var.c;
        balanceView.setText(s85.j(j));
        lxcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(lxcVar, tye.o(-1, -2));
        LinearLayout F = s85.F(context, pf6.M0(2131742844, null), stbVar);
        for (q85 q85Var : list) {
            if (q85Var.b != null && q85Var.d == null) {
                i2 = 2131742790;
            } else {
                i2 = 2131742539;
            }
            String M0 = pf6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = s85.C(q85Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(s85.b(context, M0, pf6.V(null, null, 2131742534, objArr), s85.a(-q85Var.e), q85Var.d, stbVar), tye.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        c95 c95Var = new c95(context, 240);
        c95Var.addView(linearLayout3);
        linearLayout.addView(c95Var, tye.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        uo7 uo7Var = new uo7(context);
        uo7Var.getContent().addView(linearLayout, tye.c(-2.0f, -1));
        vo7Var.y0(uo7Var);
        LinearLayout j2 = dn9.j(context, 1);
        TextView v = s85.v(context, null, 14, stbVar);
        vub.X(v, xtb.z6, stbVar);
        j2.addView(v, tye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.setRoundRadius(24);
        a61Var.e();
        a61Var.setText(pf6.M0(2131742780, null));
        linearLayout4.addView(a61Var, tye.m(1.0f, 0, 44, 0, 6, 0));
        final a61 i3 = utb.i(24, stbVar, context, true);
        i3.setText(pf6.M0(2131742805, null));
        linearLayout4.addView(i3, tye.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        vo7Var.A0(j2);
        final f95 f95Var = new f95(vo7Var, d95Var);
        final int[] iArr = {0};
        final cp1 cp1Var = new cp1(f95Var, i3, iArr, a61Var, (byte) 29);
        final Runnable[] runnableArr = {new cd7(f95Var, iArr, v, cp1Var, D, r85Var, (byte) 16)};
        as7 as7Var = new as7() {
            @Override
            public final void didReceivedNotification(int i4, int i5, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= r85Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        es7.f(i).a(as7Var, es7.c4);
        f95Var.h = new en3(i, as7Var, (byte) 14);
        f95Var.g = cp1Var;
        a61Var.setOnClickListener(new v85(f95Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final f95 f95Var2 = f95.this;
                if (!f95Var2.a() && !f95Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final stb stbVar2 = stbVar;
                    if (i4 == 2) {
                        ywc.O0(i5, stbVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final r85 r85Var2 = r85Var;
                        long j3 = r85Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            b41.c0(pf6.M0(2131742502, null));
                            f95Var2.d = false;
                            if (!f95Var2.f) {
                                f95Var2.f = true;
                                f95Var2.b.a();
                            }
                            if (!f95Var2.e) {
                                f95Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        f95Var2.d = true;
                        a61 a61Var2 = i3;
                        a61Var2.setLoading(true);
                        cp1 cp1Var2 = cp1Var;
                        cp1Var2.run();
                        final vo7 vo7Var2 = vo7Var;
                        final fv0 fv0Var = new fv0(f95Var2, a61Var2, vo7Var2, stbVar2, cp1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new jic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final f95 f95Var3 = f95.this;
                                fv0 fv0Var2 = fv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final r85 r85Var3 = r85Var2;
                                final TLRPC.User user3 = user2;
                                final int i6 = i5;
                                final vo7 vo7Var3 = vo7Var2;
                                final stb stbVar3 = stbVar2;
                                m65 m65Var = (m65) obj;
                                String str4 = (String) obj2;
                                if (!f95Var3.e) {
                                    if (m65Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                fv0Var2.a(pf6.M0(2131742503, null));
                                                return;
                                            }
                                            final m65 b = m65Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final m65 m65Var2 = m65.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = g95.f(m65Var2, str5, bArr4);
                                                    final f95 f95Var4 = f95Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final r85 r85Var4 = r85Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final vo7 vo7Var4 = vo7Var3;
                                                    final stb stbVar4 = stbVar3;
                                                    ol.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            f95 f95Var5 = f95.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            m65 m65Var3 = m65Var2;
                                                            r85 r85Var5 = r85Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            vo7 vo7Var5 = vo7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            stb stbVar5 = stbVar4;
                                                            try {
                                                                if (!f95Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(m65Var3, r85Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new t85(i8, cVar4, vo7Var5, f95Var5, str6, bArr5, bArr6, stbVar5));
                                                                }
                                                            } finally {
                                                                m65Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        b41.c0(pf6.M0(2131742503, null));
                                        f95Var3.d = false;
                                        if (!f95Var3.f) {
                                            f95Var3.f = true;
                                            f95Var3.b.a();
                                        }
                                        if (!f95Var3.e) {
                                            f95Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    fv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(vo7Var, f95Var);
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

    public static byte[] f(m65 m65Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(m65Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }
}
