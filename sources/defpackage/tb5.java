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
public abstract class tb5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, yxb yxbVar) {
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        linearLayout.addView(mf0Var, h3f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = eb5.v(context, charSequence, 20, yxbVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, h3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = rlc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(eb5.g(context, "@" + p, yxbVar), h3f.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), h3f.o(-1, 12));
    }

    public static void b(gr7 gr7Var, sb5 sb5Var) {
        gr7Var.c0 = false;
        gr7Var.x0 = new qu(sb5Var, (byte) 2);
        gr7Var.setOnDismissListener(new o1(sb5Var, (byte) 23));
        gr7Var.show();
        bm.g3(new ri4(sb5Var, gr7Var, (byte) 23), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final yxb yxbVar, qb5 qb5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final gr7 gr7Var = new gr7(context, yxbVar, new View[0]);
        gr7Var.z0(cyb.u0(cyb.U6, yxbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, hi6.V(null, null, 2131742749, rlc.r(user)), yxbVar);
        LinearLayout i5 = ps9.i(context, 1);
        i5.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i6 = cyb.X5;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i6, yxbVar));
        azb M2 = ezb.M(i6);
        i5.setBackground(Y);
        ezb.j(i5, Y, M2, null, yxbVar);
        if (equals) {
            i2 = 2131742543;
        } else {
            i2 = 2131742737;
        }
        TextView v = eb5.v(context, hi6.M0(i2, null), 14, yxbVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        if (equals) {
            i3 = cyb.F6;
        } else {
            i3 = cyb.k7;
        }
        ezb.X(v, i3, yxbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, h3f.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = hi6.M0(2131742736, null);
            i4 = 16;
        }
        TextView v2 = eb5.v(context, M0, i4, yxbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, h3f.o(-1, -2));
        pb5 pb5Var = new pb5(context, 320);
        pb5Var.addView(i5);
        linearLayout.addView(pb5Var, h3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        fr7 fr7Var = new fr7(context);
        fr7Var.getContent().addView(linearLayout, h3f.c(-2.0f, -1));
        gr7Var.y0(fr7Var);
        LinearLayout i7 = ps9.i(context, 1);
        if (equals) {
            TextView v3 = eb5.v(context, hi6.M0(2131742562, null), 14, yxbVar);
            v3.setGravity(3);
            ezb.X(v3, cyb.t6, yxbVar);
            i7.addView(v3, h3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(hi6.M0(2131752564, null));
        final o61 i8 = j4c.i(24, yxbVar, context, true);
        i8.setText(hi6.M0(2131742545, null));
        linearLayout2.addView(o61Var, h3f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, h3f.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        gr7Var.A0(i7);
        final sb5 sb5Var = new sb5(gr7Var, qb5Var);
        final oj4 oj4Var = new oj4(sb5Var, i8, o61Var, (byte) 18);
        sb5Var.g = oj4Var;
        o61Var.setOnClickListener(new ib5(sb5Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final sb5 sb5Var2 = sb5Var;
                if (!sb5Var2.a() && !sb5Var2.d) {
                    sb5Var2.d = true;
                    final o61 o61Var2 = i8;
                    o61Var2.setLoading(true);
                    final oj4 oj4Var2 = oj4Var;
                    oj4Var2.run();
                    final int i9 = i;
                    final gr7 gr7Var2 = gr7Var;
                    final yxb yxbVar2 = yxbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new qmc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            sb5 sb5Var3 = sb5Var2;
                            o61 o61Var3 = o61Var2;
                            gr7 gr7Var3 = gr7Var2;
                            yxb yxbVar3 = yxbVar2;
                            oj4 oj4Var3 = oj4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            y85 y85Var = (y85) obj;
                            String str4 = (String) obj2;
                            if (!sb5Var3.e) {
                                if (y85Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        y85 b = y85Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.b(new kl0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, sb5Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    m41.c0(hi6.M0(2131742416, null));
                                    sb5Var3.d = false;
                                    if (!sb5Var3.f) {
                                        sb5Var3.f = true;
                                        sb5Var3.b.a();
                                    }
                                    if (!sb5Var3.e) {
                                        sb5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                sb5Var3.d = false;
                                o61Var3.setLoading(false);
                                if (str4 != null) {
                                    m41.d0(str4, gr7Var3.E, yxbVar3);
                                }
                                oj4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(gr7Var, sb5Var);
        oj4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final db5 db5Var, final String str, final byte[] bArr, final yxb yxbVar, qb5 qb5Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final gr7 gr7Var = new gr7(context, yxbVar, new View[0]);
        gr7Var.z0(cyb.u0(cyb.U6, yxbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, hi6.V(null, null, 2131742748, rlc.r(user)), yxbVar);
        u1d u1dVar = new u1d(context, 2131232845, 24);
        u1dVar.getCardHolderView().setMaxLines(2);
        u1dVar.getCardHolderView().setSingleLine(false);
        List<cb5> list = db5Var.b;
        u1dVar.setCardHolder(r3d.b0(((cb5) list.get(0)).a));
        jo balanceView = u1dVar.getBalanceView();
        long j = db5Var.c;
        balanceView.setText(eb5.j(j));
        u1dVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(u1dVar, h3f.o(-1, -2));
        LinearLayout F = eb5.F(context, hi6.M0(2131742760, null), yxbVar);
        for (cb5 cb5Var : list) {
            if (cb5Var.b != null && cb5Var.d == null) {
                i2 = 2131742706;
            } else {
                i2 = 2131742452;
            }
            String M0 = hi6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = eb5.C(cb5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(eb5.b(context, M0, hi6.V(null, null, 2131742447, objArr), eb5.a(-cb5Var.e), cb5Var.d, yxbVar), h3f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        pb5 pb5Var = new pb5(context, 240);
        pb5Var.addView(linearLayout3);
        linearLayout.addView(pb5Var, h3f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        fr7 fr7Var = new fr7(context);
        fr7Var.getContent().addView(linearLayout, h3f.c(-2.0f, -1));
        gr7Var.y0(fr7Var);
        LinearLayout i3 = ps9.i(context, 1);
        TextView v = eb5.v(context, null, 14, yxbVar);
        ezb.X(v, cyb.t6, yxbVar);
        i3.addView(v, h3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(hi6.M0(2131742696, null));
        linearLayout4.addView(o61Var, h3f.m(1.0f, 0, 44, 0, 6, 0));
        final o61 i4 = j4c.i(24, yxbVar, context, true);
        i4.setText(hi6.M0(2131742721, null));
        linearLayout4.addView(i4, h3f.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        gr7Var.A0(i3);
        final sb5 sb5Var = new sb5(gr7Var, qb5Var);
        final int[] iArr = {0};
        final gb5 gb5Var = new gb5(sb5Var, i4, iArr, o61Var);
        Runnable[] runnableArr = {new zf7(sb5Var, iArr, v, gb5Var, D, db5Var, (byte) 16)};
        hb5 hb5Var = new hb5(iArr, D, db5Var, runnableArr, (byte) 0);
        rv7.f(i).a(hb5Var, rv7.e4);
        sb5Var.h = new f33(i, hb5Var, (byte) 15);
        sb5Var.g = gb5Var;
        o61Var.setOnClickListener(new ib5(sb5Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final sb5 sb5Var2 = sb5.this;
                if (!sb5Var2.a() && !sb5Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final yxb yxbVar2 = yxbVar;
                    if (i5 == 2) {
                        i1d.P0(i6, yxbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final db5 db5Var2 = db5Var;
                        long j2 = db5Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            m41.c0(hi6.M0(2131742415, null));
                            sb5Var2.d = false;
                            if (!sb5Var2.f) {
                                sb5Var2.f = true;
                                sb5Var2.b.a();
                            }
                            if (!sb5Var2.e) {
                                sb5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        sb5Var2.d = true;
                        o61 o61Var2 = i4;
                        o61Var2.setLoading(true);
                        gb5 gb5Var2 = gb5Var;
                        gb5Var2.run();
                        final gr7 gr7Var2 = gr7Var;
                        final qv0 qv0Var = new qv0(sb5Var2, o61Var2, gr7Var2, yxbVar2, gb5Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new qmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final sb5 sb5Var3 = sb5.this;
                                qv0 qv0Var2 = qv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final db5 db5Var3 = db5Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final gr7 gr7Var3 = gr7Var2;
                                final yxb yxbVar3 = yxbVar2;
                                y85 y85Var = (y85) obj;
                                String str4 = (String) obj2;
                                if (!sb5Var3.e) {
                                    if (y85Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                qv0Var2.a(hi6.M0(2131742416, null));
                                                return;
                                            }
                                            final y85 b = y85Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final y85 y85Var2 = y85.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = tb5.f(y85Var2, str5, bArr4);
                                                    final sb5 sb5Var4 = sb5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final db5 db5Var4 = db5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final gr7 gr7Var4 = gr7Var3;
                                                    final yxb yxbVar4 = yxbVar3;
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            sb5 sb5Var5 = sb5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            y85 y85Var3 = y85Var2;
                                                            db5 db5Var5 = db5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            gr7 gr7Var5 = gr7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            yxb yxbVar5 = yxbVar4;
                                                            try {
                                                                if (!sb5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(y85Var3, db5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new fb5(i9, cVar4, gr7Var5, sb5Var5, str6, bArr5, bArr6, yxbVar5));
                                                                }
                                                            } finally {
                                                                y85Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        m41.c0(hi6.M0(2131742416, null));
                                        sb5Var3.d = false;
                                        if (!sb5Var3.f) {
                                            sb5Var3.f = true;
                                            sb5Var3.b.a();
                                        }
                                        if (!sb5Var3.e) {
                                            sb5Var3.a.dismiss();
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
        b(gr7Var, sb5Var);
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

    public static byte[] f(y85 y85Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(y85Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            bg4.g(e, true);
            return null;
        }
    }
}
