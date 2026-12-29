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
public abstract class id5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, k2d k2dVar, CharSequence charSequence, ule uleVar) {
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(38.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        cg0Var.g(k2dVar, sd0Var);
        linearLayout.addView(cg0Var, euh.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = uc5.v(context, charSequence, 20, uleVar);
        v.setTypeface(nm.o());
        linearLayout.addView(v, euh.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = faf.p(k2dVar);
        if (!TextUtils.isEmpty(p)) {
            linearLayout.addView(uc5.g(context, "@" + p, uleVar), euh.t(-2, -2, 1, 36, 6, 36, 12));
            return;
        }
        linearLayout.addView(new View(context), euh.o(-1, 12));
    }

    public static void b(ts7 ts7Var, hd5 hd5Var) {
        ts7Var.f0 = false;
        ts7Var.A0 = new cv(hd5Var, (byte) 2);
        ts7Var.setOnDismissListener(new n1(hd5Var, (byte) 23));
        ts7Var.show();
        nm.i3(new va5(hd5Var, ts7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final k2d k2dVar, final JSONObject jSONObject, final String str, final byte[] bArr, final ule uleVar, fd5 fd5Var) {
        int i2;
        int i3;
        float f;
        String M0;
        int i4;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString("type"));
        final ts7 ts7Var = new ts7(context, uleVar, new View[0]);
        ts7Var.A0(yle.u0(yle.U6, uleVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, k2dVar, fj6.V(null, null, 2131742605, faf.r(k2dVar)), uleVar);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(20.0f), nm.M(16.0f), nm.M(20.0f), nm.M(16.0f));
        int M = nm.M(16.0f);
        int i5 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i5, uleVar));
        wme M2 = ane.M(i5);
        j.setBackground(Z);
        ane.j(j, Z, M2, null, uleVar);
        if (equals) {
            i2 = 2131742397;
        } else {
            i2 = 2131742593;
        }
        TextView v = uc5.v(context, fj6.M0(i2, null), 14, uleVar);
        v.setGravity(3);
        v.setTypeface(nm.o());
        if (equals) {
            i3 = yle.F6;
        } else {
            i3 = yle.k7;
        }
        ane.X(v, i3, uleVar);
        if (equals) {
            f = 12.0f;
        } else {
            f = 4.0f;
        }
        j.addView(v, euh.k(0.0f, 0.0f, 0.0f, f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i4 = 14;
        } else {
            M0 = fj6.M0(2131742592, null);
            i4 = 16;
        }
        TextView v2 = uc5.v(context, M0, i4, uleVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, euh.o(-1, -2));
        ed5 ed5Var = new ed5(context, 320);
        ed5Var.addView(j);
        linearLayout.addView(ed5Var, euh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        ss7 ss7Var = new ss7(context);
        ss7Var.getContent().addView(linearLayout, euh.c(-2.0f, -1));
        ts7Var.z0(ss7Var);
        LinearLayout j2 = y69.j(context, 1);
        if (equals) {
            TextView v3 = uc5.v(context, fj6.M0(2131742416, null), 14, uleVar);
            v3.setGravity(3);
            ane.X(v3, yle.t6, uleVar);
            j2.addView(v3, euh.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        w61Var.e();
        w61Var.setText(fj6.M0(2131752532, null));
        final w61 h = mob.h(24, uleVar, context, true);
        h.setText(fj6.M0(2131742399, null));
        linearLayout2.addView(w61Var, euh.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(h, euh.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        ts7Var.B0(j2);
        final hd5 hd5Var = new hd5(ts7Var, fd5Var);
        final oj4 oj4Var = new oj4(hd5Var, h, w61Var, (byte) 21);
        hd5Var.g = oj4Var;
        w61Var.setOnClickListener(new xc5(hd5Var, (byte) 1));
        h.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final hd5 hd5Var2 = hd5Var;
                if (!hd5Var2.a() && !hd5Var2.d) {
                    hd5Var2.d = true;
                    final w61 w61Var2 = h;
                    w61Var2.setLoading(true);
                    final oj4 oj4Var2 = oj4Var;
                    oj4Var2.run();
                    final int i6 = i;
                    final ts7 ts7Var2 = ts7Var;
                    final k2d k2dVar2 = k2dVar;
                    final ule uleVar2 = uleVar;
                    final String str2 = str;
                    final JSONObject jSONObject2 = jSONObject;
                    final c cVar = F;
                    final byte[] bArr2 = bArr;
                    cVar.H(true, false, false, new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            hd5 hd5Var3 = hd5Var2;
                            w61 w61Var3 = w61Var2;
                            ts7 ts7Var3 = ts7Var2;
                            ule uleVar3 = uleVar2;
                            oj4 oj4Var3 = oj4Var2;
                            c cVar2 = cVar;
                            String str3 = str2;
                            byte[] bArr3 = bArr2;
                            int i7 = i6;
                            k2d k2dVar3 = k2dVar2;
                            JSONObject jSONObject3 = jSONObject2;
                            pa5 pa5Var = (pa5) obj;
                            String str4 = (String) obj2;
                            if (!hd5Var3.e) {
                                if (pa5Var != null && str4 == null) {
                                    if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                        pa5 b = pa5Var.b();
                                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                        Utilities.e.b(new am0(b, str3, bArr3, jSONObject3, "bot" + k2dVar3.id, currentTime, hd5Var3, cVar2, (byte) 3));
                                        return;
                                    }
                                    v41.c0(fj6.M0(2131742270, null));
                                    hd5Var3.d = false;
                                    if (!hd5Var3.f) {
                                        hd5Var3.f = true;
                                        hd5Var3.b.a();
                                    }
                                    if (!hd5Var3.e) {
                                        hd5Var3.a.dismiss();
                                        return;
                                    }
                                    return;
                                }
                                hd5Var3.d = false;
                                w61Var3.setLoading(false);
                                if (str4 != null) {
                                    v41.d0(str4, ts7Var3.H, uleVar3);
                                }
                                oj4Var3.run();
                            }
                        }
                    });
                }
            }
        });
        b(ts7Var, hd5Var);
        oj4Var.run();
    }

    public static void d(final Context context, final int i, final k2d k2dVar, final tc5 tc5Var, final String str, final byte[] bArr, final ule uleVar, fd5 fd5Var) {
        int i2;
        final c F = c.F(i);
        char c = 0;
        final ts7 ts7Var = new ts7(context, uleVar, new View[0]);
        ts7Var.A0(yle.u0(yle.U6, uleVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, k2dVar, fj6.V(null, null, 2131742604, faf.r(k2dVar)), uleVar);
        isf isfVar = new isf(context, 2131232850, 24);
        isfVar.getCardHolderView().setMaxLines(2);
        isfVar.getCardHolderView().setSingleLine(false);
        List<sc5> list = tc5Var.b;
        isfVar.setCardHolder(euf.i0(((sc5) list.get(0)).a));
        vo balanceView = isfVar.getBalanceView();
        long j = tc5Var.c;
        balanceView.setText(uc5.j(j));
        isfVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(isfVar, euh.o(-1, -2));
        LinearLayout F2 = uc5.F(context, fj6.M0(2131742616, null), uleVar);
        for (sc5 sc5Var : list) {
            if (sc5Var.b != null && sc5Var.d == null) {
                i2 = 2131742561;
            } else {
                i2 = 2131742306;
            }
            String M0 = fj6.M0(i2, null);
            Object[] objArr = new Object[1];
            objArr[c] = uc5.C(sc5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(uc5.b(context, M0, fj6.V(null, null, 2131742301, objArr), uc5.a(-sc5Var.e), sc5Var.d, uleVar), euh.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        ed5 ed5Var = new ed5(context, 240);
        ed5Var.addView(linearLayout3);
        linearLayout.addView(ed5Var, euh.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        ss7 ss7Var = new ss7(context);
        ss7Var.getContent().addView(linearLayout, euh.c(-2.0f, -1));
        ts7Var.z0(ss7Var);
        LinearLayout j2 = y69.j(context, 1);
        TextView v = uc5.v(context, null, 14, uleVar);
        ane.X(v, yle.t6, uleVar);
        j2.addView(v, euh.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        w61Var.e();
        w61Var.setText(fj6.M0(2131742551, null));
        linearLayout4.addView(w61Var, euh.m(1.0f, 0, 44, 0, 6, 0));
        final w61 h = mob.h(24, uleVar, context, true);
        h.setText(fj6.M0(2131742576, null));
        linearLayout4.addView(h, euh.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        ts7Var.B0(j2);
        final hd5 hd5Var = new hd5(ts7Var, fd5Var);
        final int[] iArr = {0};
        final qp1 qp1Var = new qp1(hd5Var, h, iArr, w61Var, (byte) 28);
        Runnable[] runnableArr = {new qg7(hd5Var, iArr, v, qp1Var, F, tc5Var, (byte) 17)};
        wc5 wc5Var = new wc5(iArr, F, tc5Var, runnableArr, (byte) 0);
        ex7.f(i).a(wc5Var, ex7.i4);
        hd5Var.h = new l23(i, wc5Var, (byte) 14);
        hd5Var.g = qp1Var;
        w61Var.setOnClickListener(new xc5(hd5Var, (byte) 0));
        h.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                final hd5 hd5Var2 = hd5.this;
                if (!hd5Var2.a() && !hd5Var2.d) {
                    int i3 = iArr[0];
                    final int i4 = i;
                    final ule uleVar2 = uleVar;
                    if (i3 == 2) {
                        wrf.Y0(i4, uleVar2, context);
                    } else if (i3 == 1) {
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                        final tc5 tc5Var2 = tc5Var;
                        long j3 = tc5Var2.a;
                        if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                            v41.c0(fj6.M0(2131742269, null));
                            hd5Var2.d = false;
                            if (!hd5Var2.f) {
                                hd5Var2.f = true;
                                hd5Var2.b.a();
                            }
                            if (!hd5Var2.e) {
                                hd5Var2.a.dismiss();
                                return;
                            }
                            return;
                        }
                        hd5Var2.d = true;
                        w61 w61Var2 = h;
                        w61Var2.setLoading(true);
                        qp1 qp1Var2 = qp1Var;
                        qp1Var2.run();
                        final ts7 ts7Var2 = ts7Var;
                        final yv0 yv0Var = new yv0(hd5Var2, w61Var2, ts7Var2, uleVar2, qp1Var2, (byte) 7);
                        final c cVar = F;
                        final String str2 = str;
                        final byte[] bArr2 = bArr;
                        final k2d k2dVar2 = k2dVar;
                        cVar.H(true, false, false, new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                final hd5 hd5Var3 = hd5.this;
                                yv0 yv0Var2 = yv0Var;
                                final c cVar2 = cVar;
                                final String str3 = str2;
                                final byte[] bArr3 = bArr2;
                                final tc5 tc5Var3 = tc5Var2;
                                final k2d k2dVar3 = k2dVar2;
                                final int i5 = i4;
                                final ts7 ts7Var3 = ts7Var2;
                                final ule uleVar3 = uleVar2;
                                pa5 pa5Var = (pa5) obj;
                                String str4 = (String) obj2;
                                if (!hd5Var3.e) {
                                    if (pa5Var != null && str4 == null) {
                                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                            final WalletEngine2 walletEngine2 = cVar2.b;
                                            if (walletEngine2 == null) {
                                                yv0Var2.a(fj6.M0(2131742270, null));
                                                return;
                                            }
                                            final pa5 b = pa5Var.b();
                                            Utilities.e.b(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    final pa5 pa5Var2 = pa5.this;
                                                    final String str5 = str3;
                                                    final byte[] bArr4 = bArr3;
                                                    final byte[] f = id5.f(pa5Var2, str5, bArr4);
                                                    final hd5 hd5Var4 = hd5Var3;
                                                    final WalletEngine2 walletEngine22 = walletEngine2;
                                                    final tc5 tc5Var4 = tc5Var3;
                                                    final k2d k2dVar4 = k2dVar3;
                                                    final int i6 = i5;
                                                    final c cVar3 = cVar2;
                                                    final ts7 ts7Var4 = ts7Var3;
                                                    final ule uleVar4 = uleVar3;
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            hd5 hd5Var5 = hd5.this;
                                                            WalletEngine2 walletEngine23 = walletEngine22;
                                                            pa5 pa5Var3 = pa5Var2;
                                                            tc5 tc5Var5 = tc5Var4;
                                                            k2d k2dVar5 = k2dVar4;
                                                            int i7 = i6;
                                                            c cVar4 = cVar3;
                                                            ts7 ts7Var5 = ts7Var4;
                                                            String str6 = str5;
                                                            byte[] bArr5 = bArr4;
                                                            byte[] bArr6 = f;
                                                            ule uleVar5 = uleVar4;
                                                            try {
                                                                if (!hd5Var5.e) {
                                                                    walletEngine23.prepareTonConnectTransfer(pa5Var3, tc5Var5, "widget:" + k2dVar5.id + ":" + Utilities.b.nextLong(), new vc5(i7, cVar4, ts7Var5, hd5Var5, str6, bArr5, bArr6, uleVar5));
                                                                }
                                                            } finally {
                                                                pa5Var3.close();
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                            return;
                                        }
                                        v41.c0(fj6.M0(2131742270, null));
                                        hd5Var3.d = false;
                                        if (!hd5Var3.f) {
                                            hd5Var3.f = true;
                                            hd5Var3.b.a();
                                        }
                                        if (!hd5Var3.e) {
                                            hd5Var3.a.dismiss();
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
        b(ts7Var, hd5Var);
        runnableArr[0].run();
    }

    public static lvc e() {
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

    public static byte[] f(pa5 pa5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(pa5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }
}
