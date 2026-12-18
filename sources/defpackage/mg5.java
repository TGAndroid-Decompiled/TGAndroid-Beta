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
public abstract class mg5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, f6c f6cVar) {
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(38.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        xf0Var.g(user, ld0Var);
        linearLayout.addView(xf0Var, zdf.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = wf5.v(context, charSequence, 20, f6cVar);
        v.setTypeface(cm.o());
        linearLayout.addView(v, zdf.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = muc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(wf5.g(context, "@" + p, f6cVar), zdf.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), zdf.o(-1, 12));
    }

    public static void b(mx7 mx7Var, lg5 lg5Var) {
        mx7Var.f0 = false;
        mx7Var.A0 = new su(lg5Var, (byte) 2);
        mx7Var.setOnDismissListener(new n1(lg5Var, (byte) 23));
        mx7Var.show();
        cm.g3(new dg5(lg5Var, mx7Var, (byte) 0), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final f6c f6cVar, jg5 jg5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final mx7 mx7Var = new mx7(context, f6cVar, new View[0]);
        mx7Var.y0(j6c.u0(j6c.U6, f6cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, on6.V(null, null, 2131742713, muc.r(user)), f6cVar);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(20.0f), cm.M(16.0f), cm.M(20.0f), cm.M(16.0f));
        int M = cm.M(16.0f);
        int i5 = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i5, f6cVar));
        i7c M2 = m7c.M(i5);
        k.setBackground(Y);
        m7c.j(k, Y, M2, null, f6cVar);
        if (equals) {
            i2 = 2131742505;
        } else {
            i2 = 2131742701;
        }
        TextView v = wf5.v(context, on6.M0(i2, null), 14, f6cVar);
        v.setGravity(3);
        v.setTypeface(cm.o());
        if (equals) {
            i3 = j6c.F6;
        } else {
            i3 = j6c.k7;
        }
        m7c.X(v, i3, f6cVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        k.addView(v, zdf.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = on6.M0(2131742700, null);
            i4 = 16;
        }
        TextView v2 = wf5.v(context, M0, i4, f6cVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        k.addView(v2, zdf.o(-1, -2));
        ig5 ig5Var = new ig5(context, 320);
        ig5Var.addView(k);
        linearLayout.addView(ig5Var, zdf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        lx7 lx7Var = new lx7(context);
        lx7Var.getContent().addView(linearLayout, zdf.c(-2.0f, -1));
        mx7Var.x0(lx7Var);
        LinearLayout k2 = le9.k(context, 1);
        if (equals) {
            TextView v3 = wf5.v(context, on6.M0(2131742524, null), 14, f6cVar);
            v3.setGravity(3);
            m7c.X(v3, j6c.t6, f6cVar);
            k2.addView(v3, zdf.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        f71Var.e();
        f71Var.setText(on6.M0(2131752564, null));
        final f71 f2 = cyb.f(24, f6cVar, context, true);
        f2.setText(on6.M0(2131742507, null));
        linearLayout2.addView(f71Var, zdf.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(f2, zdf.m(1.0f, 0, 44, 6, 0, 0));
        k2.addView(linearLayout2);
        mx7Var.A0(k2);
        final lg5 lg5Var = new lg5(mx7Var, jg5Var);
        final dn4 dn4Var = new dn4(lg5Var, f2, f71Var, (byte) 18);
        lg5Var.g = dn4Var;
        f71Var.setOnClickListener(new ag5(lg5Var, (byte) 1));
        f2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final lg5 lg5Var2 = lg5Var;
                if (!lg5Var2.a() && !lg5Var2.d) {
                    lg5Var2.d = true;
                    final f71 f71Var2 = f2;
                    f71Var2.setLoading(true);
                    final dn4 dn4Var2 = dn4Var;
                    dn4Var2.run();
                    final int i6 = i;
                    final mx7 mx7Var2 = mx7Var;
                    final f6c f6cVar2 = f6cVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new rvc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            lg5 lg5Var3 = lg5Var2;
                            f71 f71Var3 = f71Var2;
                            mx7 mx7Var3 = mx7Var2;
                            f6c f6cVar3 = f6cVar2;
                            dn4 dn4Var3 = dn4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            pd5 pd5Var = (pd5) obj;
                            String str4 = (String) obj2;
                            if (!lg5Var3.e) {
                                if (pd5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        pd5 b = pd5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new zl0(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, lg5Var3, cVar2, (byte) 2));
                                        return;
                                    }
                                    d51.c0(on6.M0(2131742378, null));
                                    lg5Var3.d = false;
                                    if (!lg5Var3.f) {
                                        lg5Var3.f = true;
                                        lg5Var3.b.a();
                                    }
                                    if (!lg5Var3.e) {
                                        lg5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                lg5Var3.d = false;
                                f71Var3.setLoading(false);
                                if (str4 != null) {
                                    d51.d0(str4, mx7Var3.H, f6cVar3);
                                }
                                dn4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(mx7Var, lg5Var);
        dn4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final vf5 vf5Var, final String str, final byte[] bArr, final f6c f6cVar, jg5 jg5Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final mx7 mx7Var = new mx7(context, f6cVar, new View[0]);
        mx7Var.y0(j6c.u0(j6c.U6, f6cVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, on6.V(null, null, 2131742712, muc.r(user)), f6cVar);
        hcd hcdVar = new hcd(context, 2131232849, 24);
        hcdVar.getCardHolderView().setMaxLines(2);
        hcdVar.getCardHolderView().setSingleLine(false);
        List<uf5> list = vf5Var.b;
        hcdVar.setCardHolder(ced.h0(((uf5) list.get(0)).a));
        ko balanceView = hcdVar.getBalanceView();
        long j = vf5Var.c;
        balanceView.setText(wf5.j(j));
        hcdVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(hcdVar, zdf.o(-1, -2));
        LinearLayout F = wf5.F(context, on6.M0(2131742724, null), f6cVar);
        for (uf5 uf5Var : list) {
            if (uf5Var.b != null && uf5Var.d == null) {
                i2 = 2131742669;
            } else {
                i2 = 2131742414;
            }
            String M0 = on6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = wf5.C(uf5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(wf5.b(context, M0, on6.V(null, null, 2131742409, objArr), wf5.a(-uf5Var.e), uf5Var.d, f6cVar), zdf.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        ig5 ig5Var = new ig5(context, 240);
        ig5Var.addView(linearLayout3);
        linearLayout.addView(ig5Var, zdf.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        lx7 lx7Var = new lx7(context);
        lx7Var.getContent().addView(linearLayout, zdf.c(-2.0f, -1));
        mx7Var.x0(lx7Var);
        LinearLayout k = le9.k(context, 1);
        TextView v = wf5.v(context, null, 14, f6cVar);
        m7c.X(v, j6c.t6, f6cVar);
        k.addView(v, zdf.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(16.0f));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setRoundRadius(24);
        f71Var.e();
        f71Var.setText(on6.M0(2131742659, null));
        linearLayout4.addView(f71Var, zdf.m(1.0f, 0, 44, 0, 6, 0));
        final f71 f = cyb.f(24, f6cVar, context, true);
        f.setText(on6.M0(2131742684, null));
        linearLayout4.addView(f, zdf.m(1.0f, 0, 44, 6, 0, 0));
        k.addView(linearLayout4);
        mx7Var.A0(k);
        final lg5 lg5Var = new lg5(mx7Var, jg5Var);
        final int[] iArr = {0};
        final yf5 yf5Var = new yf5(lg5Var, f, iArr, f71Var);
        Runnable[] runnableArr = {new rl7(lg5Var, iArr, v, yf5Var, D, vf5Var, (byte) 16)};
        zf5 zf5Var = new zf5(iArr, D, vf5Var, runnableArr, (byte) 0);
        v18.f(i).a(zf5Var, v18.e4);
        lg5Var.h = new k43(i, zf5Var, (byte) 15);
        lg5Var.g = yf5Var;
        f71Var.setOnClickListener(new ag5(lg5Var, (byte) 0));
        f.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final lg5 lg5Var2 = lg5.this;
                if (!lg5Var2.a() && !lg5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final f6c f6cVar2 = f6cVar;
                    if (i3 == 2) {
                        vbd.W0(i4, f6cVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final vf5 vf5Var2 = vf5Var;
                        long j2 = vf5Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            d51.c0(on6.M0(2131742377, null));
                            lg5Var2.d = false;
                            if (!lg5Var2.f) {
                                lg5Var2.f = true;
                                lg5Var2.b.a();
                            }
                            if (!lg5Var2.e) {
                                lg5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        lg5Var2.d = true;
                        f71 f71Var2 = f;
                        f71Var2.setLoading(true);
                        yf5 yf5Var2 = yf5Var;
                        yf5Var2.run();
                        final mx7 mx7Var2 = mx7Var;
                        final ew0 ew0Var = new ew0(lg5Var2, f71Var2, mx7Var2, f6cVar2, yf5Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new rvc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final lg5 lg5Var3 = lg5.this;
                                ew0 ew0Var2 = ew0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final vf5 vf5Var3 = vf5Var2;
                                final TLRPC.User user3 = user2;
                                final int i5 = i4;
                                final mx7 mx7Var3 = mx7Var2;
                                final f6c f6cVar3 = f6cVar2;
                                pd5 pd5Var = (pd5) obj;
                                String str4 = (String) obj2;
                                if (!lg5Var3.e) {
                                    if (pd5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                ew0Var2.a(on6.M0(2131742378, null));
                                                return;
                                            }
                                            final pd5 b = pd5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final pd5 pd5Var2 = pd5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f2 = mg5.f(pd5Var2, str5, bArr4);
                                                    final lg5 lg5Var4 = lg5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final vf5 vf5Var4 = vf5Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final mx7 mx7Var4 = mx7Var3;
                                                    final f6c f6cVar4 = f6cVar3;
                                                    cm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            lg5 lg5Var5 = lg5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            pd5 pd5Var3 = pd5Var2;
                                                            vf5 vf5Var5 = vf5Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            mx7 mx7Var5 = mx7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f2;
                                                            f6c f6cVar5 = f6cVar4;
                                                            try {
                                                                if (!lg5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(pd5Var3, vf5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new xf5(i7, cVar4, mx7Var5, lg5Var5, str6, bArr5, bArr6, f6cVar5));
                                                                }
                                                            } finally {
                                                                pd5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        d51.c0(on6.M0(2131742378, null));
                                        lg5Var3.d = false;
                                        if (!lg5Var3.f) {
                                            lg5Var3.f = true;
                                            lg5Var3.b.a();
                                        }
                                        if (!lg5Var3.e) {
                                            lg5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    ew0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(mx7Var, lg5Var);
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

    public static byte[] f(pd5 pd5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(pd5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }
}
