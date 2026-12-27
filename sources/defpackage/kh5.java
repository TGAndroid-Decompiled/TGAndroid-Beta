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
public abstract class kh5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, krd krdVar) {
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(38.0f));
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        vg0Var.g(user, je0Var);
        linearLayout.addView(vg0Var, tzg.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = wg5.v(context, charSequence, 20, krdVar);
        v.setTypeface(an.o());
        linearLayout.addView(v, tzg.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = zfe.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(wg5.g(context, "@" + p, krdVar), tzg.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), tzg.o(-1, 12));
    }

    public static void b(uy7 uy7Var, jh5 jh5Var) {
        uy7Var.f0 = false;
        uy7Var.A0 = new qv(jh5Var, (byte) 2);
        uy7Var.setOnDismissListener(new n1(jh5Var, (byte) 23));
        uy7Var.show();
        an.i3(new xe5(jh5Var, uy7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final krd krdVar, hh5 hh5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final uy7 uy7Var = new uy7(context, krdVar, new View[0]);
        uy7Var.A0(ord.u0(ord.U6, krdVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, qo6.V(null, null, 2131742640, zfe.r(user)), krdVar);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(20.0f), an.M(16.0f), an.M(20.0f), an.M(16.0f));
        int M = an.M(16.0f);
        int i5 = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i5, krdVar));
        msd M2 = qsd.M(i5);
        j.setBackground(Z);
        qsd.j(j, Z, M2, null, krdVar);
        if (equals) {
            i2 = 2131742432;
        } else {
            i2 = 2131742628;
        }
        TextView v = wg5.v(context, qo6.M0(i2, null), 14, krdVar);
        v.setGravity(3);
        v.setTypeface(an.o());
        if (equals) {
            i3 = ord.F6;
        } else {
            i3 = ord.k7;
        }
        qsd.X(v, i3, krdVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, tzg.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = qo6.M0(2131742627, null);
            i4 = 16;
        }
        TextView v2 = wg5.v(context, M0, i4, krdVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, tzg.o(-1, -2));
        gh5 gh5Var = new gh5(context, 320);
        gh5Var.addView(j);
        linearLayout.addView(gh5Var, tzg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        ty7 ty7Var = new ty7(context);
        ty7Var.getContent().addView(linearLayout, tzg.c(-2.0f, -1));
        uy7Var.z0(ty7Var);
        LinearLayout j2 = de9.j(context, 1);
        if (equals) {
            TextView v3 = wg5.v(context, qo6.M0(2131742451, null), 14, krdVar);
            v3.setGravity(3);
            qsd.X(v3, ord.t6, krdVar);
            j2.addView(v3, tzg.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        z71Var.e();
        z71Var.setText(qo6.M0(2131752532, null));
        final z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131742434, null));
        linearLayout2.addView(z71Var, tzg.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(g, tzg.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        uy7Var.B0(j2);
        final jh5 jh5Var = new jh5(uy7Var, hh5Var);
        final jn4 jn4Var = new jn4(jh5Var, g, z71Var, (byte) 20);
        jh5Var.g = jn4Var;
        z71Var.setOnClickListener(new zg5(jh5Var, (byte) 1));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final jh5 jh5Var2 = jh5Var;
                if (!jh5Var2.a() && !jh5Var2.d) {
                    jh5Var2.d = true;
                    final z71 z71Var2 = g;
                    z71Var2.setLoading(true);
                    final jn4 jn4Var2 = jn4Var;
                    jn4Var2.run();
                    final int i6 = i;
                    final uy7 uy7Var2 = uy7Var;
                    final krd krdVar2 = krdVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            jh5 jh5Var3 = jh5Var2;
                            z71 z71Var3 = z71Var2;
                            uy7 uy7Var3 = uy7Var2;
                            krd krdVar3 = krdVar2;
                            jn4 jn4Var3 = jn4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            re5 re5Var = (re5) obj;
                            String str4 = (String) obj2;
                            if (!jh5Var3.e) {
                                if (re5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        re5 b = re5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new wm0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, jh5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    x51.c0(qo6.M0(2131742305, null));
                                    jh5Var3.d = false;
                                    if (!jh5Var3.f) {
                                        jh5Var3.f = true;
                                        jh5Var3.b.a();
                                    }
                                    if (!jh5Var3.e) {
                                        jh5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                jh5Var3.d = false;
                                z71Var3.setLoading(false);
                                if (str4 != null) {
                                    x51.d0(str4, uy7Var3.H, krdVar3);
                                }
                                jn4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(uy7Var, jh5Var);
        jn4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final vg5 vg5Var, final String str, final byte[] bArr, final krd krdVar, hh5 hh5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final uy7 uy7Var = new uy7(context, krdVar, new View[0]);
        uy7Var.A0(ord.u0(ord.U6, krdVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, qo6.V(null, null, 2131742639, zfe.r(user)), krdVar);
        cye cyeVar = new cye(context, 2131232850, 24);
        cyeVar.getCardHolderView().setMaxLines(2);
        cyeVar.getCardHolderView().setSingleLine(false);
        List<ug5> list = vg5Var.b;
        cyeVar.setCardHolder(yze.i0(((ug5) list.get(0)).a));
        ip balanceView = cyeVar.getBalanceView();
        long j = vg5Var.c;
        balanceView.setText(wg5.j(j));
        cyeVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(cyeVar, tzg.o(-1, -2));
        LinearLayout F2 = wg5.F(context, qo6.M0(2131742651, null), krdVar);
        for (ug5 ug5Var : list) {
            if (ug5Var.b != null && ug5Var.d == null) {
                i2 = 2131742596;
            } else {
                i2 = 2131742341;
            }
            String M0 = qo6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = wg5.C(ug5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(wg5.b(context, M0, qo6.V(null, null, 2131742336, objArr), wg5.a(-ug5Var.e), ug5Var.d, krdVar), tzg.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        gh5 gh5Var = new gh5(context, 240);
        gh5Var.addView(linearLayout3);
        linearLayout.addView(gh5Var, tzg.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        ty7 ty7Var = new ty7(context);
        ty7Var.getContent().addView(linearLayout, tzg.c(-2.0f, -1));
        uy7Var.z0(ty7Var);
        LinearLayout j2 = de9.j(context, 1);
        TextView v = wg5.v(context, null, 14, krdVar);
        qsd.X(v, ord.t6, krdVar);
        j2.addView(v, tzg.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        z71Var.e();
        z71Var.setText(qo6.M0(2131742586, null));
        linearLayout4.addView(z71Var, tzg.m(1.0f, 0, 44, 0, 6, 0));
        final z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131742611, null));
        linearLayout4.addView(g, tzg.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        uy7Var.B0(j2);
        final jh5 jh5Var = new jh5(uy7Var, hh5Var);
        final int[] iArr = {0};
        final xq1 xq1Var = new xq1(jh5Var, g, iArr, z71Var, (byte) 28);
        Runnable[] runnableArr = {new ul7(jh5Var, iArr, v, xq1Var, F, vg5Var, (byte) 17)};
        yg5 yg5Var = new yg5(iArr, F, vg5Var, runnableArr, (byte) 0);
        e38.f(i).a(yg5Var, e38.i4);
        jh5Var.h = new f53(i, yg5Var, (byte) 14);
        jh5Var.g = xq1Var;
        z71Var.setOnClickListener(new zg5(jh5Var, (byte) 0));
        g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final jh5 jh5Var2 = jh5.this;
                if (!jh5Var2.a() && !jh5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final krd krdVar2 = krdVar;
                    if (i3 == 2) {
                        pxe.Y0(i4, krdVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final vg5 vg5Var2 = vg5Var;
                        long j3 = vg5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            x51.c0(qo6.M0(2131742304, null));
                            jh5Var2.d = false;
                            if (!jh5Var2.f) {
                                jh5Var2.f = true;
                                jh5Var2.b.a();
                            }
                            if (!jh5Var2.e) {
                                jh5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        jh5Var2.d = true;
                        z71 z71Var2 = g;
                        z71Var2.setLoading(true);
                        xq1 xq1Var2 = xq1Var;
                        xq1Var2.run();
                        final uy7 uy7Var2 = uy7Var;
                        final yw0 yw0Var = new yw0(jh5Var2, z71Var2, uy7Var2, krdVar2, xq1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.H(true, false, false, new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final jh5 jh5Var3 = jh5.this;
                                yw0 yw0Var2 = yw0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final vg5 vg5Var3 = vg5Var2;
                                final TLRPC.User user3 = user2;
                                final int i5 = i4;
                                final uy7 uy7Var3 = uy7Var2;
                                final krd krdVar3 = krdVar2;
                                re5 re5Var = (re5) obj;
                                String str4 = (String) obj2;
                                if (!jh5Var3.e) {
                                    if (re5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                yw0Var2.a(qo6.M0(2131742305, null));
                                                return;
                                            }
                                            final re5 b = re5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final re5 re5Var2 = re5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = kh5.f(re5Var2, str5, bArr4);
                                                    final jh5 jh5Var4 = jh5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final vg5 vg5Var4 = vg5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final uy7 uy7Var4 = uy7Var3;
                                                    final krd krdVar4 = krdVar3;
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            jh5 jh5Var5 = jh5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            re5 re5Var3 = re5Var2;
                                                            vg5 vg5Var5 = vg5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            uy7 uy7Var5 = uy7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            krd krdVar5 = krdVar4;
                                                            try {
                                                                if (!jh5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(re5Var3, vg5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new xg5(i7, cVar4, uy7Var5, jh5Var5, str6, bArr5, bArr6, krdVar5));
                                                                }
                                                            } finally {
                                                                re5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        x51.c0(qo6.M0(2131742305, null));
                                        jh5Var3.d = false;
                                        if (!jh5Var3.f) {
                                            jh5Var3.f = true;
                                            jh5Var3.b.a();
                                        }
                                        if (!jh5Var3.e) {
                                            jh5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    yw0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(uy7Var, jh5Var);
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

    public static byte[] f(re5 re5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(re5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }
}
