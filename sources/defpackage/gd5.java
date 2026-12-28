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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public abstract class gd5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, qzc qzcVar, CharSequence charSequence, wie wieVar) {
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(38.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        cg0Var.g(qzcVar, sd0Var);
        linearLayout.addView(cg0Var, nqh.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = sc5.v(context, charSequence, 20, wieVar);
        v.setTypeface(nm.o());
        linearLayout.addView(v, nqh.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = n6f.p(qzcVar);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(sc5.g(context, "@" + p, wieVar), nqh.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), nqh.o(-1, 12));
    }

    public static void b(or7 or7Var, fd5 fd5Var) {
        or7Var.f0 = false;
        or7Var.A0 = new cv(fd5Var, (byte) 2);
        or7Var.setOnDismissListener(new n1(fd5Var, (byte) 23));
        or7Var.show();
        nm.i3(new va5(fd5Var, or7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final qzc qzcVar, final JSONObject jSONObject, final String str, final byte[] bArr, final wie wieVar, dd5 dd5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final or7 or7Var = new or7(context, wieVar, new View[0]);
        or7Var.A0(aje.u0(aje.U6, wieVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, qzcVar, ki6.V(null, null, 2131742640, n6f.r(qzcVar)), wieVar);
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(20.0f), nm.M(16.0f), nm.M(20.0f), nm.M(16.0f));
        int M = nm.M(16.0f);
        int i5 = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i5, wieVar));
        yje M2 = cke.M(i5);
        j.setBackground(Z);
        cke.j(j, Z, M2, null, wieVar);
        if (equals) {
            i2 = 2131742432;
        } else {
            i2 = 2131742628;
        }
        TextView v = sc5.v(context, ki6.M0(i2, null), 14, wieVar);
        v.setGravity(3);
        v.setTypeface(nm.o());
        if (equals) {
            i3 = aje.F6;
        } else {
            i3 = aje.k7;
        }
        cke.X(v, i3, wieVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, nqh.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = ki6.M0(2131742627, null);
            i4 = 16;
        }
        TextView v2 = sc5.v(context, M0, i4, wieVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, nqh.o(-1, -2));
        cd5 cd5Var = new cd5(context, 320);
        cd5Var.addView(j);
        linearLayout.addView(cd5Var, nqh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        nr7 nr7Var = new nr7(context);
        nr7Var.getContent().addView(linearLayout, nqh.c(-2.0f, -1));
        or7Var.z0(nr7Var);
        LinearLayout j2 = g59.j(context, 1);
        if (equals) {
            TextView v3 = sc5.v(context, ki6.M0(2131742451, null), 14, wieVar);
            v3.setGravity(3);
            cke.X(v3, aje.t6, wieVar);
            j2.addView(v3, nqh.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        v61Var.e();
        v61Var.setText(ki6.M0(2131752532, null));
        final v61 h = emb.h(24, wieVar, context, true);
        h.setText(ki6.M0(2131742434, null));
        linearLayout2.addView(v61Var, nqh.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(h, nqh.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        or7Var.B0(j2);
        final fd5 fd5Var = new fd5(or7Var, dd5Var);
        final rj4 rj4Var = new rj4(fd5Var, h, v61Var, (byte) 20);
        fd5Var.g = rj4Var;
        v61Var.setOnClickListener(new vc5(fd5Var, (byte) 1));
        h.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final fd5 fd5Var2 = fd5Var;
                if (!fd5Var2.a() && !fd5Var2.d) {
                    fd5Var2.d = true;
                    final v61 v61Var2 = h;
                    v61Var2.setLoading(true);
                    final rj4 rj4Var2 = rj4Var;
                    rj4Var2.run();
                    final int i6 = i;
                    final or7 or7Var2 = or7Var;
                    final qzc qzcVar2 = qzcVar;
                    final wie wieVar2 = wieVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            fd5 fd5Var3 = fd5Var2;
                            v61 v61Var3 = v61Var2;
                            or7 or7Var3 = or7Var2;
                            wie wieVar3 = wieVar2;
                            rj4 rj4Var3 = rj4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            qzc qzcVar3 = qzcVar2;
                            JSONObject jSONObject3 = jSONObject2;
                            oa5 oa5Var = (oa5) obj;
                            String str4 = (String) obj2;
                            if (!fd5Var3.e) {
                                if (oa5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        oa5 b = oa5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new am0(b, str3, bArr3, jSONObject3, "bot" + qzcVar3.id, currentTime, fd5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    u41.c0(ki6.M0(2131742305, null));
                                    fd5Var3.d = false;
                                    if (!fd5Var3.f) {
                                        fd5Var3.f = true;
                                        fd5Var3.b.a();
                                    }
                                    if (!fd5Var3.e) {
                                        fd5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                fd5Var3.d = false;
                                v61Var3.setLoading(false);
                                if (str4 != null) {
                                    u41.d0(str4, or7Var3.H, wieVar3);
                                }
                                rj4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(or7Var, fd5Var);
        rj4Var.run();
    }

    public static void d(final Context context, final int i, final qzc qzcVar, final rc5 rc5Var, final String str, final byte[] bArr, final wie wieVar, dd5 dd5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final or7 or7Var = new or7(context, wieVar, new View[0]);
        or7Var.A0(aje.u0(aje.U6, wieVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, qzcVar, ki6.V(null, null, 2131742639, n6f.r(qzcVar)), wieVar);
        oof oofVar = new oof(context, 2131232850, 24);
        oofVar.getCardHolderView().setMaxLines(2);
        oofVar.getCardHolderView().setSingleLine(false);
        List<qc5> list = rc5Var.b;
        oofVar.setCardHolder(lqf.i0(((qc5) list.get(0)).a));
        vo balanceView = oofVar.getBalanceView();
        long j = rc5Var.c;
        balanceView.setText(sc5.j(j));
        oofVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(oofVar, nqh.o(-1, -2));
        LinearLayout F2 = sc5.F(context, ki6.M0(2131742651, null), wieVar);
        for (qc5 qc5Var : list) {
            if (qc5Var.b != null && qc5Var.d == null) {
                i2 = 2131742596;
            } else {
                i2 = 2131742341;
            }
            String M0 = ki6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = sc5.C(qc5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(sc5.b(context, M0, ki6.V(null, null, 2131742336, objArr), sc5.a(-qc5Var.e), qc5Var.d, wieVar), nqh.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        cd5 cd5Var = new cd5(context, 240);
        cd5Var.addView(linearLayout3);
        linearLayout.addView(cd5Var, nqh.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        nr7 nr7Var = new nr7(context);
        nr7Var.getContent().addView(linearLayout, nqh.c(-2.0f, -1));
        or7Var.z0(nr7Var);
        LinearLayout j2 = g59.j(context, 1);
        TextView v = sc5.v(context, null, 14, wieVar);
        cke.X(v, aje.t6, wieVar);
        j2.addView(v, nqh.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.setRoundRadius(24);
        v61Var.e();
        v61Var.setText(ki6.M0(2131742586, null));
        linearLayout4.addView(v61Var, nqh.m(1.0f, 0, 44, 0, 6, 0));
        final v61 h = emb.h(24, wieVar, context, true);
        h.setText(ki6.M0(2131742611, null));
        linearLayout4.addView(h, nqh.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        or7Var.B0(j2);
        final fd5 fd5Var = new fd5(or7Var, dd5Var);
        final int[] iArr = {0};
        final mp1 mp1Var = new mp1(fd5Var, h, iArr, v61Var, (byte) 28);
        Runnable[] runnableArr = {new jf7(fd5Var, iArr, v, mp1Var, F, rc5Var, (byte) 17)};
        uc5 uc5Var = new uc5(iArr, F, rc5Var, runnableArr, (byte) 0);
        yv7.f(i).a(uc5Var, yv7.i4);
        fd5Var.h = new k23(i, uc5Var, (byte) 14);
        fd5Var.g = mp1Var;
        v61Var.setOnClickListener(new vc5(fd5Var, (byte) 0));
        h.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final fd5 fd5Var2 = fd5.this;
                if (!fd5Var2.a() && !fd5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final wie wieVar2 = wieVar;
                    if (i3 == 2) {
                        cof.Y0(i4, wieVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final rc5 rc5Var2 = rc5Var;
                        long j3 = rc5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            u41.c0(ki6.M0(2131742304, null));
                            fd5Var2.d = false;
                            if (!fd5Var2.f) {
                                fd5Var2.f = true;
                                fd5Var2.b.a();
                            }
                            if (!fd5Var2.e) {
                                fd5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        fd5Var2.d = true;
                        v61 v61Var2 = h;
                        v61Var2.setLoading(true);
                        mp1 mp1Var2 = mp1Var;
                        mp1Var2.run();
                        final or7 or7Var2 = or7Var;
                        final yv0 yv0Var = new yv0(fd5Var2, v61Var2, or7Var2, wieVar2, mp1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final qzc qzcVar2 = qzcVar;
                        cVar.H(true, false, false, new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final fd5 fd5Var3 = fd5.this;
                                yv0 yv0Var2 = yv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final rc5 rc5Var3 = rc5Var2;
                                final qzc qzcVar3 = qzcVar2;
                                final int i5 = i4;
                                final or7 or7Var3 = or7Var2;
                                final wie wieVar3 = wieVar2;
                                oa5 oa5Var = (oa5) obj;
                                String str4 = (String) obj2;
                                if (!fd5Var3.e) {
                                    if (oa5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                yv0Var2.a(ki6.M0(2131742305, null));
                                                return;
                                            }
                                            final oa5 b = oa5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final oa5 oa5Var2 = oa5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = gd5.f(oa5Var2, str5, bArr4);
                                                    final fd5 fd5Var4 = fd5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final rc5 rc5Var4 = rc5Var3;
                                                    final qzc qzcVar4 = qzcVar3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final or7 or7Var4 = or7Var3;
                                                    final wie wieVar4 = wieVar3;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            fd5 fd5Var5 = fd5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            oa5 oa5Var3 = oa5Var2;
                                                            rc5 rc5Var5 = rc5Var4;
                                                            qzc qzcVar5 = qzcVar4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            or7 or7Var5 = or7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            wie wieVar5 = wieVar4;
                                                            try {
                                                                if (!fd5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(oa5Var3, rc5Var5, "widget:" + qzcVar5.id + ":" + Utilities.b.nextLong(), new tc5(i7, cVar4, or7Var5, fd5Var5, str6, bArr5, bArr6, wieVar5));
                                                                }
                                                            } finally {
                                                                oa5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        u41.c0(ki6.M0(2131742305, null));
                                        fd5Var3.d = false;
                                        if (!fd5Var3.f) {
                                            fd5Var3.f = true;
                                            fd5Var3.b.a();
                                        }
                                        if (!fd5Var3.e) {
                                            fd5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    yv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(or7Var, fd5Var);
        runnableArr[0].run();
    }

    public static ssc e() {
        ?? tLObject = new TLObject();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        tLObject.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        tLObject.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return tLObject;
    }

    public static byte[] f(oa5 oa5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(oa5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }
}
