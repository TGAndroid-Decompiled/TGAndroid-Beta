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
public abstract class oa5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, s8d s8dVar, CharSequence charSequence, wue wueVar) {
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(38.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        wf0Var.g(s8dVar, nd0Var);
        linearLayout.addView(wf0Var, g2i.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = aa5.v(context, charSequence, 20, wueVar);
        v.setTypeface(pm.o());
        linearLayout.addView(v, g2i.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = iif.p(s8dVar);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(aa5.g(context, "@" + p, wueVar), g2i.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), g2i.o(-1, 12));
    }

    public static void b(no7 no7Var, na5 na5Var) {
        no7Var.f0 = false;
        no7Var.A0 = new dv(na5Var, (byte) 2);
        no7Var.setOnDismissListener(new n1(na5Var, (byte) 23));
        no7Var.show();
        pm.i3(new b85(na5Var, no7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final s8d s8dVar, final JSONObject jSONObject, final String str, final byte[] bArr, final wue wueVar, la5 la5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final no7 no7Var = new no7(context, wueVar, new View[0]);
        no7Var.z0(ave.u0(ave.U6, wueVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, s8dVar, rf6.V(null, null, 2131742603, iif.r(s8dVar)), wueVar);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(20.0f), pm.M(16.0f), pm.M(20.0f), pm.M(16.0f));
        int M = pm.M(16.0f);
        int i5 = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i5, wueVar));
        xve M2 = bwe.M(i5);
        j.setBackground(Z);
        bwe.j(j, Z, M2, null, wueVar);
        if (equals) {
            i2 = 2131742395;
        } else {
            i2 = 2131742591;
        }
        TextView v = aa5.v(context, rf6.M0(i2, null), 14, wueVar);
        v.setGravity(3);
        v.setTypeface(pm.o());
        if (equals) {
            i3 = ave.F6;
        } else {
            i3 = ave.k7;
        }
        bwe.X(v, i3, wueVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, g2i.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = rf6.M0(2131742590, null);
            i4 = 16;
        }
        TextView v2 = aa5.v(context, M0, i4, wueVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, g2i.o(-1, -2));
        ka5 ka5Var = new ka5(context, 320);
        ka5Var.addView(j);
        linearLayout.addView(ka5Var, g2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        mo7 mo7Var = new mo7(context);
        mo7Var.getContent().addView(linearLayout, g2i.c(-2.0f, -1));
        no7Var.y0(mo7Var);
        LinearLayout j2 = dd8.j(context, 1);
        if (equals) {
            TextView v3 = aa5.v(context, rf6.M0(2131742414, null), 14, wueVar);
            v3.setGravity(3);
            bwe.X(v3, ave.t6, wueVar);
            j2.addView(v3, g2i.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        k61Var.e();
        k61Var.setText(rf6.M0(2131752532, null));
        final k61 i6 = loa.i(24, wueVar, context, true);
        i6.setText(rf6.M0(2131742397, null));
        linearLayout2.addView(k61Var, g2i.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, g2i.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        no7Var.A0(j2);
        final na5 na5Var = new na5(no7Var, la5Var);
        final ih4 ih4Var = new ih4(na5Var, i6, k61Var, (byte) 21);
        na5Var.g = ih4Var;
        k61Var.setOnClickListener(new da5(na5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final na5 na5Var2 = na5Var;
                if (!na5Var2.a() && !na5Var2.d) {
                    na5Var2.d = true;
                    final k61 k61Var2 = i6;
                    k61Var2.setLoading(true);
                    final ih4 ih4Var2 = ih4Var;
                    ih4Var2.run();
                    final int i7 = i;
                    final no7 no7Var2 = no7Var;
                    final s8d s8dVar2 = s8dVar;
                    final wue wueVar2 = wueVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new rjf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            na5 na5Var3 = na5Var2;
                            k61 k61Var3 = k61Var2;
                            no7 no7Var3 = no7Var2;
                            wue wueVar3 = wueVar2;
                            ih4 ih4Var3 = ih4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i8 = i7;
                            s8d s8dVar3 = s8dVar2;
                            JSONObject jSONObject3 = jSONObject2;
                            v75 v75Var = (v75) obj;
                            String str4 = (String) obj2;
                            if (!na5Var3.e) {
                                if (v75Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        v75 b = v75Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                                        Utilities.e.b(new ul0(b, str3, bArr3, jSONObject3, "bot" + s8dVar3.id, currentTime, na5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    j41.d0(rf6.M0(2131742268, null));
                                    na5Var3.d = false;
                                    if (!na5Var3.f) {
                                        na5Var3.f = true;
                                        na5Var3.b.a();
                                    }
                                    if (!na5Var3.e) {
                                        na5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                na5Var3.d = false;
                                k61Var3.setLoading(false);
                                if (str4 != null) {
                                    j41.e0(str4, no7Var3.H, wueVar3);
                                }
                                ih4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(no7Var, na5Var);
        ih4Var.run();
    }

    public static void d(final Context context, final int i, final s8d s8dVar, final z95 z95Var, final String str, final byte[] bArr, final wue wueVar, la5 la5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final no7 no7Var = new no7(context, wueVar, new View[0]);
        no7Var.z0(ave.u0(ave.U6, wueVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, s8dVar, rf6.V(null, null, 2131742602, iif.r(s8dVar)), wueVar);
        i0g i0gVar = new i0g(context, 2131232850, 24);
        i0gVar.getCardHolderView().setMaxLines(2);
        i0gVar.getCardHolderView().setSingleLine(false);
        List<y95> list = z95Var.b;
        i0gVar.setCardHolder(c2g.f0(((y95) list.get(0)).a));
        xo balanceView = i0gVar.getBalanceView();
        long j = z95Var.c;
        balanceView.setText(aa5.j(j));
        i0gVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(i0gVar, g2i.o(-1, -2));
        LinearLayout F2 = aa5.F(context, rf6.M0(2131742614, null), wueVar);
        for (y95 y95Var : list) {
            if (y95Var.b != null && y95Var.d == null) {
                i2 = 2131742559;
            } else {
                i2 = 2131742304;
            }
            String M0 = rf6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = aa5.C(y95Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(aa5.b(context, M0, rf6.V(null, null, 2131742299, objArr), aa5.a(-y95Var.e), y95Var.d, wueVar), g2i.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        ka5 ka5Var = new ka5(context, 240);
        ka5Var.addView(linearLayout3);
        linearLayout.addView(ka5Var, g2i.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        mo7 mo7Var = new mo7(context);
        mo7Var.getContent().addView(linearLayout, g2i.c(-2.0f, -1));
        no7Var.y0(mo7Var);
        LinearLayout j2 = dd8.j(context, 1);
        TextView v = aa5.v(context, null, 14, wueVar);
        bwe.X(v, ave.t6, wueVar);
        j2.addView(v, g2i.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(16.0f));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        k61Var.e();
        k61Var.setText(rf6.M0(2131742549, null));
        linearLayout4.addView(k61Var, g2i.m(1.0f, 0, 44, 0, 6, 0));
        final k61 i3 = loa.i(24, wueVar, context, true);
        i3.setText(rf6.M0(2131742574, null));
        linearLayout4.addView(i3, g2i.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        no7Var.A0(j2);
        final na5 na5Var = new na5(no7Var, la5Var);
        final int[] iArr = {0};
        final wo1 wo1Var = new wo1(na5Var, i3, iArr, k61Var, (byte) 28);
        Runnable[] runnableArr = {new vb7(na5Var, iArr, v, wo1Var, F, z95Var, (byte) 17)};
        ca5 ca5Var = new ca5(iArr, F, z95Var, runnableArr, (byte) 0);
        ws7.f(i).a(ca5Var, ws7.i4);
        na5Var.h = new w03(i, ca5Var, (byte) 14);
        na5Var.g = wo1Var;
        k61Var.setOnClickListener(new da5(na5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final na5 na5Var2 = na5.this;
                if (!na5Var2.a() && !na5Var2.d) {
                    int i4 = iArr[0];
                    final int i5 = i;
                    final wue wueVar2 = wueVar;
                    if (i4 == 2) {
                        wzf.Y0(i5, wueVar2, context);
                    } else if (i4 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                        final z95 z95Var2 = z95Var;
                        long j3 = z95Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            j41.d0(rf6.M0(2131742267, null));
                            na5Var2.d = false;
                            if (!na5Var2.f) {
                                na5Var2.f = true;
                                na5Var2.b.a();
                            }
                            if (!na5Var2.e) {
                                na5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        na5Var2.d = true;
                        k61 k61Var2 = i3;
                        k61Var2.setLoading(true);
                        wo1 wo1Var2 = wo1Var;
                        wo1Var2.run();
                        final no7 no7Var2 = no7Var;
                        final nv0 nv0Var = new nv0(na5Var2, k61Var2, no7Var2, wueVar2, wo1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final s8d s8dVar2 = s8dVar;
                        cVar.H(true, false, false, new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final na5 na5Var3 = na5.this;
                                nv0 nv0Var2 = nv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final z95 z95Var3 = z95Var2;
                                final s8d s8dVar3 = s8dVar2;
                                final int i6 = i5;
                                final no7 no7Var3 = no7Var2;
                                final wue wueVar3 = wueVar2;
                                v75 v75Var = (v75) obj;
                                String str4 = (String) obj2;
                                if (!na5Var3.e) {
                                    if (v75Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                nv0Var2.a(rf6.M0(2131742268, null));
                                                return;
                                            }
                                            final v75 b = v75Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final v75 v75Var2 = v75.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = oa5.f(v75Var2, str5, bArr4);
                                                    final na5 na5Var4 = na5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final z95 z95Var4 = z95Var3;
                                                    final s8d s8dVar4 = s8dVar3;
                                                    final int i7 = i6;
                                                    final c cVar3 = cVar2;
                                                    final no7 no7Var4 = no7Var3;
                                                    final wue wueVar4 = wueVar3;
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            na5 na5Var5 = na5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            v75 v75Var3 = v75Var2;
                                                            z95 z95Var5 = z95Var4;
                                                            s8d s8dVar5 = s8dVar4;
                                                            int i8 = i7;
                                                            c cVar4 = cVar3;
                                                            no7 no7Var5 = no7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            wue wueVar5 = wueVar4;
                                                            try {
                                                                if (!na5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(v75Var3, z95Var5, "widget:" + s8dVar5.id + ":" + Utilities.b.nextLong(), new ba5(i8, cVar4, no7Var5, na5Var5, str6, bArr5, bArr6, wueVar5));
                                                                }
                                                            } finally {
                                                                v75Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        j41.d0(rf6.M0(2131742268, null));
                                        na5Var3.d = false;
                                        if (!na5Var3.f) {
                                            na5Var3.f = true;
                                            na5Var3.b.a();
                                        }
                                        if (!na5Var3.e) {
                                            na5Var3.a.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                    nv0Var2.a(str4);
                                }
                            }
                        });
                    }
                }
            }
        });
        b(no7Var, na5Var);
        runnableArr[0].run();
    }

    public static u1d e() {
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

    public static byte[] f(v75 v75Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(v75Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }
}
