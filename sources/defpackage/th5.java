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
public abstract class th5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, h8c h8cVar) {
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(38.0f));
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        yg0Var.g(user, le0Var);
        linearLayout.addView(yg0Var, mgf.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = fh5.v(context, charSequence, 20, h8cVar);
        v.setTypeface(cn.o());
        linearLayout.addView(v, mgf.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = uwc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(fh5.g(context, "@" + p, h8cVar), mgf.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), mgf.o(-1, 12));
    }

    public static void b(xy7 xy7Var, sh5 sh5Var) {
        xy7Var.f0 = false;
        xy7Var.A0 = new sv(sh5Var, (byte) 2);
        xy7Var.setOnDismissListener(new n1(sh5Var, (byte) 23));
        xy7Var.show();
        cn.h3(new ef5(sh5Var, xy7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final h8c h8cVar, qh5 qh5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final xy7 xy7Var = new xy7(context, h8cVar, new View[0]);
        xy7Var.A0(l8c.u0(l8c.U6, h8cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, xo6.V(null, null, 2131742637, uwc.r(user)), h8cVar);
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(cn.M(20.0f), cn.M(16.0f), cn.M(20.0f), cn.M(16.0f));
        int M = cn.M(16.0f);
        int i5 = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i5, h8cVar));
        j9c M2 = n9c.M(i5);
        j.setBackground(Z);
        n9c.j(j, Z, M2, null, h8cVar);
        if (equals) {
            i2 = 2131742429;
        } else {
            i2 = 2131742625;
        }
        TextView v = fh5.v(context, xo6.M0(i2, null), 14, h8cVar);
        v.setGravity(3);
        v.setTypeface(cn.o());
        if (equals) {
            i3 = l8c.F6;
        } else {
            i3 = l8c.k7;
        }
        n9c.X(v, i3, h8cVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, mgf.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = xo6.M0(2131742624, null);
            i4 = 16;
        }
        TextView v2 = fh5.v(context, M0, i4, h8cVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, mgf.o(-1, -2));
        ph5 ph5Var = new ph5(context, 320);
        ph5Var.addView(j);
        linearLayout.addView(ph5Var, mgf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        wy7 wy7Var = new wy7(context);
        wy7Var.getContent().addView(linearLayout, mgf.c(-2.0f, -1));
        xy7Var.z0(wy7Var);
        LinearLayout j2 = dg9.j(context, 1);
        if (equals) {
            TextView v3 = fh5.v(context, xo6.M0(2131742448, null), 14, h8cVar);
            v3.setGravity(3);
            n9c.X(v3, l8c.t6, h8cVar);
            j2.addView(v3, mgf.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.setRoundRadius(24);
        f81Var.e();
        f81Var.setText(xo6.M0(2131752532, null));
        final f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(xo6.M0(2131742431, null));
        linearLayout2.addView(f81Var, mgf.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(g, mgf.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        xy7Var.B0(j2);
        final sh5 sh5Var = new sh5(xy7Var, qh5Var);
        final qn4 qn4Var = new qn4(sh5Var, g, f81Var, (byte) 20);
        sh5Var.g = qn4Var;
        f81Var.setOnClickListener(new ih5(sh5Var, (byte) 1));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final sh5 sh5Var2 = sh5Var;
                if (!sh5Var2.a() && !sh5Var2.d) {
                    sh5Var2.d = true;
                    final f81 f81Var2 = g;
                    f81Var2.setLoading(true);
                    final qn4 qn4Var2 = qn4Var;
                    qn4Var2.run();
                    final int i6 = i;
                    final xy7 xy7Var2 = xy7Var;
                    final h8c h8cVar2 = h8cVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            sh5 sh5Var3 = sh5Var2;
                            f81 f81Var3 = f81Var2;
                            xy7 xy7Var3 = xy7Var2;
                            h8c h8cVar3 = h8cVar2;
                            qn4 qn4Var3 = qn4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            ye5 ye5Var = (ye5) obj;
                            String str4 = (String) obj2;
                            if (!sh5Var3.e) {
                                if (ye5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        ye5 b = ye5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new an0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, sh5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    d61.c0(xo6.M0(2131742302, null));
                                    sh5Var3.d = false;
                                    if (!sh5Var3.f) {
                                        sh5Var3.f = true;
                                        sh5Var3.b.a();
                                    }
                                    if (!sh5Var3.e) {
                                        sh5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                sh5Var3.d = false;
                                f81Var3.setLoading(false);
                                if (str4 != null) {
                                    d61.d0(str4, xy7Var3.H, h8cVar3);
                                }
                                qn4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(xy7Var, sh5Var);
        qn4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final eh5 eh5Var, final String str, final byte[] bArr, final h8c h8cVar, qh5 qh5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final xy7 xy7Var = new xy7(context, h8cVar, new View[0]);
        xy7Var.A0(l8c.u0(l8c.U6, h8cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, xo6.V(null, null, 2131742636, uwc.r(user)), h8cVar);
        ved vedVar = new ved(context, 2131232850, 24);
        vedVar.getCardHolderView().setMaxLines(2);
        vedVar.getCardHolderView().setSingleLine(false);
        List<dh5> list = eh5Var.b;
        vedVar.setCardHolder(pgd.h0(((dh5) list.get(0)).a));
        kp balanceView = vedVar.getBalanceView();
        long j = eh5Var.c;
        balanceView.setText(fh5.j(j));
        vedVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(vedVar, mgf.o(-1, -2));
        LinearLayout F2 = fh5.F(context, xo6.M0(2131742648, null), h8cVar);
        for (dh5 dh5Var : list) {
            if (dh5Var.b != null && dh5Var.d == null) {
                i2 = 2131742593;
            } else {
                i2 = 2131742338;
            }
            String M0 = xo6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = fh5.C(dh5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(fh5.b(context, M0, xo6.V(null, null, 2131742333, objArr), fh5.a(-dh5Var.e), dh5Var.d, h8cVar), mgf.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        ph5 ph5Var = new ph5(context, 240);
        ph5Var.addView(linearLayout3);
        linearLayout.addView(ph5Var, mgf.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        wy7 wy7Var = new wy7(context);
        wy7Var.getContent().addView(linearLayout, mgf.c(-2.0f, -1));
        xy7Var.z0(wy7Var);
        LinearLayout j2 = dg9.j(context, 1);
        TextView v = fh5.v(context, null, 14, h8cVar);
        n9c.X(v, l8c.t6, h8cVar);
        j2.addView(v, mgf.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.setRoundRadius(24);
        f81Var.e();
        f81Var.setText(xo6.M0(2131742583, null));
        linearLayout4.addView(f81Var, mgf.m(1.0f, 0, 44, 0, 6, 0));
        final f81 g = xyb.g(24, h8cVar, context, true);
        g.setText(xo6.M0(2131742608, null));
        linearLayout4.addView(g, mgf.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        xy7Var.B0(j2);
        final sh5 sh5Var = new sh5(xy7Var, qh5Var);
        final int[] iArr = {0};
        final dr1 dr1Var = new dr1(sh5Var, g, iArr, f81Var, (byte) 28);
        Runnable[] runnableArr = {new gm7(sh5Var, iArr, v, dr1Var, F, eh5Var, (byte) 17)};
        hh5 hh5Var = new hh5(iArr, F, eh5Var, runnableArr, (byte) 0);
        j38.f(i).a(hh5Var, j38.i4);
        sh5Var.h = new n53(i, hh5Var, (byte) 14);
        sh5Var.g = dr1Var;
        f81Var.setOnClickListener(new ih5(sh5Var, (byte) 0));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final sh5 sh5Var2 = sh5.this;
                if (!sh5Var2.a() && !sh5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final h8c h8cVar2 = h8cVar;
                    if (i3 == 2) {
                        ied.W0(i4, h8cVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final eh5 eh5Var2 = eh5Var;
                        long j3 = eh5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            d61.c0(xo6.M0(2131742301, null));
                            sh5Var2.d = false;
                            if (!sh5Var2.f) {
                                sh5Var2.f = true;
                                sh5Var2.b.a();
                            }
                            if (!sh5Var2.e) {
                                sh5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        sh5Var2.d = true;
                        f81 f81Var2 = g;
                        f81Var2.setLoading(true);
                        dr1 dr1Var2 = dr1Var;
                        dr1Var2.run();
                        final xy7 xy7Var2 = xy7Var;
                        final dx0 dx0Var = new dx0(sh5Var2, f81Var2, xy7Var2, h8cVar2, dr1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.H(true, false, false, new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final sh5 sh5Var3 = sh5.this;
                                dx0 dx0Var2 = dx0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final eh5 eh5Var3 = eh5Var2;
                                final TLRPC.User user3 = user2;
                                final int i5 = i4;
                                final xy7 xy7Var3 = xy7Var2;
                                final h8c h8cVar3 = h8cVar2;
                                ye5 ye5Var = (ye5) obj;
                                String str4 = (String) obj2;
                                if (!sh5Var3.e) {
                                    if (ye5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                dx0Var2.a(xo6.M0(2131742302, null));
                                                return;
                                            }
                                            final ye5 b = ye5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final ye5 ye5Var2 = ye5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = th5.f(ye5Var2, str5, bArr4);
                                                    final sh5 sh5Var4 = sh5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final eh5 eh5Var4 = eh5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final xy7 xy7Var4 = xy7Var3;
                                                    final h8c h8cVar4 = h8cVar3;
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            sh5 sh5Var5 = sh5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            ye5 ye5Var3 = ye5Var2;
                                                            eh5 eh5Var5 = eh5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            xy7 xy7Var5 = xy7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            h8c h8cVar5 = h8cVar4;
                                                            try {
                                                                if (!sh5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(ye5Var3, eh5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new gh5(i7, cVar4, xy7Var5, sh5Var5, str6, bArr5, bArr6, h8cVar5));
                                                                }
                                                            } finally {
                                                                ye5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        d61.c0(xo6.M0(2131742302, null));
                                        sh5Var3.d = false;
                                        if (!sh5Var3.f) {
                                            sh5Var3.f = true;
                                            sh5Var3.b.a();
                                        }
                                        if (!sh5Var3.e) {
                                            sh5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    dx0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(xy7Var, sh5Var);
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

    public static byte[] f(ye5 ye5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(ye5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }
}
