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
public abstract class m85 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, ysb ysbVar) {
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(38.0f));
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        linearLayout.addView(ne0Var, uxe.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = y75.v(context, charSequence, 20, ysbVar);
        v.setTypeface(gl.o());
        linearLayout.addView(v, uxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = ogc.p(user);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(y75.g(context, "@" + p, ysbVar), uxe.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), uxe.o(-1, 12));
    }

    public static void b(fo7 fo7Var, l85 l85Var) {
        fo7Var.c0 = false;
        fo7Var.x0 = new st(l85Var, (byte) 2);
        fo7Var.setOnDismissListener(new o1(l85Var, (byte) 23));
        fo7Var.show();
        gl.e3(new oh4(l85Var, fo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final ysb ysbVar, j85 j85Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final fo7 fo7Var = new fo7(context, ysbVar, new View[0]);
        fo7Var.z0(ctb.v0(ctb.a7, ysbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ve6.V(null, null, 2131742839, ogc.r(user)), ysbVar);
        LinearLayout i5 = mm9.i(context, 1);
        i5.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
        int M = gl.M(16.0f);
        int i6 = ctb.d6;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i6, ysbVar));
        wtb M2 = aub.M(i6);
        i5.setBackground(b0);
        aub.j(i5, b0, M2, null, ysbVar);
        if (equals) {
            i2 = 2131742633;
        } else {
            i2 = 2131742827;
        }
        TextView v = y75.v(context, ve6.M0(i2, null), 14, ysbVar);
        v.setGravity(3);
        v.setTypeface(gl.o());
        if (equals) {
            i3 = ctb.L6;
        } else {
            i3 = ctb.q7;
        }
        aub.X(v, i3, ysbVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        i5.addView(v, uxe.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = ve6.M0(2131742826, null);
            i4 = 16;
        }
        TextView v2 = y75.v(context, M0, i4, ysbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i5.addView(v2, uxe.o(-1, -2));
        i85 i85Var = new i85(context, 320);
        i85Var.addView(i5);
        linearLayout.addView(i85Var, uxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        eo7 eo7Var = new eo7(context);
        eo7Var.getContent().addView(linearLayout, uxe.c(-2.0f, -1));
        fo7Var.y0(eo7Var);
        LinearLayout i7 = mm9.i(context, 1);
        if (equals) {
            TextView v3 = y75.v(context, ve6.M0(2131742652, null), 14, ysbVar);
            v3.setGravity(3);
            aub.X(v3, ctb.z6, ysbVar);
            i7.addView(v3, uxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ve6.M0(2131752562, null));
        final o51 i8 = nsb.i(24, ysbVar, context, true);
        i8.setText(ve6.M0(2131742635, null));
        linearLayout2.addView(o51Var, uxe.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i8, uxe.m(1.0f, 0, 44, 6, 0, 0));
        i7.addView(linearLayout2);
        fo7Var.A0(i7);
        final l85 l85Var = new l85(fo7Var, j85Var);
        final ug4 ug4Var = new ug4(l85Var, i8, o51Var, (byte) 20);
        l85Var.g = ug4Var;
        o51Var.setOnClickListener(new b85(l85Var, (byte) 1));
        i8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final l85 l85Var2 = l85Var;
                if (!l85Var2.a() && !l85Var2.d) {
                    l85Var2.d = true;
                    final o51 o51Var2 = i8;
                    o51Var2.setLoading(true);
                    final ug4 ug4Var2 = ug4Var;
                    ug4Var2.run();
                    final int i9 = i;
                    final fo7 fo7Var2 = fo7Var;
                    final ysb ysbVar2 = ysbVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final TLRPC.User user2 = user;
                    final c cVar = D;
                    final byte[] bArr2 = bArr;
                    cVar.F(true, false, false, new lhc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            l85 l85Var3 = l85Var2;
                            o51 o51Var3 = o51Var2;
                            fo7 fo7Var3 = fo7Var2;
                            ysb ysbVar3 = ysbVar2;
                            ug4 ug4Var3 = ug4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i10 = i9;
                            TLRPC.User user3 = user2;
                            JSONObject jSONObject3 = jSONObject2;
                            s55 s55Var = (s55) obj;
                            String str4 = (String) obj2;
                            if (!l85Var3.e) {
                                if (s55Var != null && str4 == null) {
                                    if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                        s55 b = s55Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i10).getCurrentTime();
                                        Utilities.e.c(new h94(b, str3, bArr3, jSONObject3, "bot" + user3.id, currentTime, l85Var3, cVar2));
                                        return;
                                    }
                                    p31.c0(ve6.M0(2131742509, null));
                                    l85Var3.d = false;
                                    if (!l85Var3.f) {
                                        l85Var3.f = true;
                                        l85Var3.b.a();
                                    }
                                    if (!l85Var3.e) {
                                        l85Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                l85Var3.d = false;
                                o51Var3.setLoading(false);
                                if (str4 != null) {
                                    p31.d0(str4, fo7Var3.E, ysbVar3);
                                }
                                ug4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(fo7Var, l85Var);
        ug4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final x75 x75Var, final String str, final byte[] bArr, final ysb ysbVar, j85 j85Var) {
        int i2;
        final c D = c.D(i);
        char c = 0;
        final fo7 fo7Var = new fo7(context, ysbVar, new View[0]);
        fo7Var.z0(ctb.v0(ctb.a7, ysbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ve6.V(null, null, 2131742838, ogc.r(user)), ysbVar);
        owc owcVar = new owc(context, 2131232837, 24);
        owcVar.getCardHolderView().setMaxLines(2);
        owcVar.getCardHolderView().setSingleLine(false);
        List<w75> list = x75Var.b;
        owcVar.setCardHolder(lyc.Z(((w75) list.get(0)).a));
        hn balanceView = owcVar.getBalanceView();
        long j = x75Var.c;
        balanceView.setText(y75.j(j));
        owcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(owcVar, uxe.o(-1, -2));
        LinearLayout F = y75.F(context, ve6.M0(2131742850, null), ysbVar);
        for (w75 w75Var : list) {
            if (w75Var.b != null && w75Var.d == null) {
                i2 = 2131742796;
            } else {
                i2 = 2131742545;
            }
            String M0 = ve6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = y75.C(w75Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(y75.b(context, M0, ve6.V(null, null, 2131742540, objArr), y75.a(-w75Var.e), w75Var.d, ysbVar), uxe.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        i85 i85Var = new i85(context, 240);
        i85Var.addView(linearLayout3);
        linearLayout.addView(i85Var, uxe.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        eo7 eo7Var = new eo7(context);
        eo7Var.getContent().addView(linearLayout, uxe.c(-2.0f, -1));
        fo7Var.y0(eo7Var);
        LinearLayout i3 = mm9.i(context, 1);
        TextView v = y75.v(context, null, 14, ysbVar);
        aub.X(v, ctb.z6, ysbVar);
        i3.addView(v, uxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setText(ve6.M0(2131742786, null));
        linearLayout4.addView(o51Var, uxe.m(1.0f, 0, 44, 0, 6, 0));
        final o51 i4 = nsb.i(24, ysbVar, context, true);
        i4.setText(ve6.M0(2131742811, null));
        linearLayout4.addView(i4, uxe.m(1.0f, 0, 44, 6, 0, 0));
        i3.addView(linearLayout4);
        fo7Var.A0(i3);
        final l85 l85Var = new l85(fo7Var, j85Var);
        final int[] iArr = {0};
        final po1 po1Var = new po1(l85Var, i4, iArr, o51Var, (byte) 29);
        final Runnable[] runnableArr = {new jc7(l85Var, iArr, v, po1Var, D, x75Var, (byte) 16)};
        jr7 jr7Var = new jr7() {
            @Override
            public final void didReceivedNotification(int i5, int i6, Object[] objArr2) {
                if (iArr[0] == 2 && D.A() >= x75Var.c) {
                    runnableArr[0].run();
                }
            }
        };
        nr7.f(i).a(jr7Var, nr7.c4);
        l85Var.h = new lm3(i, jr7Var, (byte) 13);
        l85Var.g = po1Var;
        o51Var.setOnClickListener(new b85(l85Var, (byte) 0));
        i4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final l85 l85Var2 = l85.this;
                if (!l85Var2.a() && !l85Var2.d) {
                    int i5 = iArr[0];
                    final int i6 = i;
                    final ysb ysbVar2 = ysbVar;
                    if (i5 == 2) {
                        cwc.N0(i6, ysbVar2, context);
                    } else if (i5 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                        final x75 x75Var2 = x75Var;
                        long j2 = x75Var2.a;
                        if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                            p31.c0(ve6.M0(2131742508, null));
                            l85Var2.d = false;
                            if (!l85Var2.f) {
                                l85Var2.f = true;
                                l85Var2.b.a();
                            }
                            if (!l85Var2.e) {
                                l85Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        l85Var2.d = true;
                        o51 o51Var2 = i4;
                        o51Var2.setLoading(true);
                        po1 po1Var2 = po1Var;
                        po1Var2.run();
                        final fo7 fo7Var2 = fo7Var;
                        final tu0 tu0Var = new tu0(l85Var2, o51Var2, fo7Var2, ysbVar2, po1Var2, (byte) 7);
                        final c cVar = D;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final TLRPC.User user2 = user;
                        cVar.F(true, false, false, new lhc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final l85 l85Var3 = l85.this;
                                tu0 tu0Var2 = tu0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final x75 x75Var3 = x75Var2;
                                final TLRPC.User user3 = user2;
                                final int i7 = i6;
                                final fo7 fo7Var3 = fo7Var2;
                                final ysb ysbVar3 = ysbVar2;
                                s55 s55Var = (s55) obj;
                                String str4 = (String) obj2;
                                if (!l85Var3.e) {
                                    if (s55Var != null && str4 == null) {
                                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                tu0Var2.a(ve6.M0(2131742509, null));
                                                return;
                                            }
                                            final s55 b = s55Var.b();
                                            Utilities.e.c(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final s55 s55Var2 = s55.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = m85.f(s55Var2, str5, bArr4);
                                                    final l85 l85Var4 = l85Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final x75 x75Var4 = x75Var3;
                                                    final TLRPC.User user4 = user3;
                                                    final int i8 = i7;
                                                    final c cVar3 = cVar2;
                                                    final fo7 fo7Var4 = fo7Var3;
                                                    final ysb ysbVar4 = ysbVar3;
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            l85 l85Var5 = l85.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            s55 s55Var3 = s55Var2;
                                                            x75 x75Var5 = x75Var4;
                                                            TLRPC.User user5 = user4;
                                                            int i9 = i8;
                                                            c cVar4 = cVar3;
                                                            fo7 fo7Var5 = fo7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            ysb ysbVar5 = ysbVar4;
                                                            try {
                                                                if (!l85Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(s55Var3, x75Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new z75(i9, cVar4, fo7Var5, l85Var5, str6, bArr5, bArr6, ysbVar5));
                                                                }
                                                            } finally {
                                                                s55Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        p31.c0(ve6.M0(2131742509, null));
                                        l85Var3.d = false;
                                        if (!l85Var3.f) {
                                            l85Var3.f = true;
                                            l85Var3.b.a();
                                        }
                                        if (!l85Var3.e) {
                                            l85Var3.a.dismiss();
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
        b(fo7Var, l85Var);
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

    public static byte[] f(s55 s55Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(s55Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ae4.g(e, true);
            return null;
        }
    }
}
