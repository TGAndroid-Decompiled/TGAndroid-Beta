package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class n15 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public n15(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        my0 my0Var;
        am3 am3Var;
        vy0 vy0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                ewb ewbVar = (ewb) this.d;
                if (((q15) this.b).w1.a == ik.a) {
                    new j7b(context, ewbVar).show();
                    return;
                }
                return;
            case 1:
                a35 a35Var = (a35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hk9 hk9Var = (hk9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    uz5 I = uz5.I(frameLayout, a35Var.H0, hk9Var);
                    i25 i25Var = new i25(Q, (byte) 0);
                    long j = hk9Var.s + hk9Var.w;
                    b59 b59Var = new b59(i25Var, (byte) 15);
                    yi9 yi9Var = new yi9(hk9Var, i25Var, (byte) 9);
                    if (hk9Var.r > 0 && j > 0) {
                        String M02 = jh6.M0(2131750242, null);
                        String E = jh6.E(hk9Var.r, ' ');
                        int i = jwb.F8;
                        int i2 = jwb.E8;
                        I.a(2131232745, null, M02, E, i, i2, b59Var);
                        I.a(2131231837, null, jh6.M0(2131750243, null), hk.j(j, ik.b).o(2).d(), i, i2, yi9Var);
                        h45 h45Var = a35Var.A2;
                        if (h45Var == null) {
                            a35Var.N();
                            h45Var = new h45(a35Var.X0, o2e.l(a35Var.H0), a35Var.H0, am.M(6.0f));
                            a35Var.A2 = h45Var;
                        }
                        if (!h45Var.d(hk9Var, hk9Var.getContent(), a35Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        yi9Var.run();
                        return;
                    } else {
                        b59Var.run();
                        return;
                    }
                }
                return;
            case 2:
                e35 e35Var = (e35) this.b;
                e35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = jh6.M0(2131749308, null);
                alertDialog$Builder.a.U = am.V2(jh6.M0(2131749309, null));
                alertDialog$Builder.j(jh6.M0(2131749310, null), new c35(e35Var, (byte) 0));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                hq7 hq7Var = (hq7) this.c;
                ewb ewbVar2 = (ewb) this.d;
                if (am.g(((JSONObject) this.b).optString("text"))) {
                    new m41(hq7Var.E, ewbVar2).i(jh6.M0(2131742559, null)).j();
                    return;
                }
                return;
            case 4:
                ((mc8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((vy0) this.d).dismiss();
                return;
            case 5:
                vj8 vj8Var = (vj8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (vj8Var.l1) {
                    to2 to2Var = new to2(context2, vj8Var.q1);
                    to2Var.z0(vj8Var.k1.a, 2);
                    to2Var.n1 = new ny(vj8Var, bitmap, (byte) 6);
                    to2Var.m1 = new o36(vj8Var, (byte) 1);
                    to2Var.show();
                    return;
                }
                Runnable runnable = vj8Var.u1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                bb6 bb6Var = (bb6) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (bb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bb6Var.b));
                        if (vy0Var2 != null && (my0Var = vy0Var2.c) != null) {
                            new m41(my0Var, null).k(false).j();
                        } else {
                            m41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 7:
                bp6 bp6Var = (bp6) this.b;
                bp6Var.getClass();
                ((uz5) this.c).v();
                int i3 = ((qh7) this.d).a;
                if (bp6Var.c.getCurrentPosition() == bp6Var.w && (am3Var = bp6Var.N) != null) {
                    am3Var.R4(i3);
                    return;
                }
                if (bp6Var.N == null) {
                    bp6Var.u0(null);
                }
                bp6Var.M = Integer.valueOf(i3);
                bp6Var.v0(bp6Var.w ? 1 : 0, true);
                bp6Var.c.C(bp6Var.w ? 1 : 0);
                return;
            case 8:
                ya7 ya7Var = (ya7) this.b;
                db7 db7Var = (db7) this.c;
                db7 db7Var2 = (db7) this.d;
                eb7 eb7Var = ya7Var.d0;
                ga7 ga7Var = eb7Var.d;
                boolean z = ga7Var.l;
                boolean z2 = !z;
                ga7Var.l = z2;
                if (!z) {
                    if (!ga7Var.k) {
                        ga7Var.k = true;
                        eb7Var.y = true;
                    }
                } else {
                    if (eb7Var.y) {
                        ga7Var.k = false;
                    }
                    eb7Var.y = false;
                }
                db7Var.a(z2, true);
                db7Var2.a(ga7Var.k, true);
                ya7Var.i();
                ya7Var.l(true);
                return;
            case 9:
                oc7 oc7Var = (oc7) this.b;
                ck.Q((Context) this.c, oc7Var.s1, new cp6(oc7Var, (byte) 13), (ewb) this.d, 0).U0();
                return;
            case 10:
                vy0[] vy0VarArr = (vy0[]) this.b;
                xkc xkcVar = (xkc) this.c;
                String str = (String) this.d;
                vy0 vy0Var3 = vy0VarArr[0];
                if (vy0Var3 != null) {
                    vy0Var3.dismiss();
                    vy0VarArr[0] = null;
                    xkcVar.a(str);
                    return;
                }
                return;
            case 11:
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((l61) this.b).R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                fjb fjbVar = (fjb) this.b;
                Context context3 = (Context) this.c;
                le8 le8Var = (le8) this.d;
                if (fjbVar.b1) {
                    to2 to2Var2 = new to2(context3, fjbVar.g1);
                    fjbVar.t1 = to2Var2;
                    to2Var2.z0(fjbVar.a1.a, 2);
                    to2Var2.n1 = new ny(fjbVar, le8Var, (byte) 7);
                    to2Var2.m1 = new kd0(fjbVar, le8Var, (byte) 3);
                    to2Var2.show();
                    return;
                }
                Runnable runnable3 = fjbVar.k1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                zd8 zd8Var = ((ud8) this.b).x;
                zd8Var.r0((cib) this.c, (TL_stories.StoryItem) this.d);
                ud8 ud8Var = zd8Var.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                    return;
                }
                return;
            case 14:
                ud8 ud8Var2 = (ud8) this.b;
                ukb ukbVar = (ukb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(2131624057, 36, am.Q2(jh6.M0(2131745589, null), -1, 0, new m38(ud8Var2, ukbVar, (byte) 19), null)).j();
                    return;
                }
                return;
            case 15:
                ((he8) this.b).z0((TLRPC.ChatFull) this.c, (ei5) this.d);
                return;
            case 16:
                bl8 bl8Var = (bl8) this.b;
                Context context4 = (Context) this.c;
                ewb ewbVar3 = (ewb) this.d;
                sx4 sx4Var = bl8Var.h;
                if (sx4Var == null) {
                    sx4 sx4Var2 = new sx4(context4, ewbVar3, jh6.M0(2131743181, null), bl8Var.f);
                    bl8Var.h = sx4Var2;
                    sx4Var2.n(new ok8(bl8Var, (byte) 2));
                    sx4Var = bl8Var.h;
                    sx4Var.l1 = bl8Var.n;
                }
                sx4Var.show();
                return;
            case 17:
                z19 z19Var = (z19) this.b;
                ((uz5) this.c).v();
                aoa aoaVar = z19Var.a;
                u19 u19Var = new u19(z19Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = d29.a0;
                aoaVar.i(u19Var, null);
                return;
            case 18:
                ((x5c) this.b).a();
                ((xt9) this.c).C((xm9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((w0a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                return;
            case 20:
                ((saa) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                cba cbaVar = (cba) this.b;
                zv0 zv0Var = new zv0(cbaVar, (byte) 12);
                qba qbaVar = cbaVar.b;
                new w04(zv0Var, qbaVar.getContext(), qbaVar.s, (ArrayList) this.c).show();
                ((uz5) this.d).v();
                return;
            case 22:
                final vy0 vy0Var4 = (vy0) this.c;
                final l61 l61Var = (l61) this.d;
                vy0Var4.b0 = false;
                l61Var.setLoading(true);
                ((b5b) this.b).a(new xkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final l61 l61Var2 = l61Var;
                        final vy0 vy0Var5 = vy0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var5.dismiss();
                                    return;
                                } else {
                                    am.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    vy0Var5.dismiss();
                                    return;
                                } else {
                                    am.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 23:
                final vy0 vy0Var5 = (vy0) this.c;
                final l61 l61Var2 = (l61) this.d;
                vy0Var5.b0 = false;
                l61Var2.setLoading(true);
                ((z4b) this.b).a(new xkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final l61 l61Var22 = l61Var2;
                        final vy0 vy0Var52 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var52.dismiss();
                                    return;
                                } else {
                                    am.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    vy0Var52.dismiss();
                                    return;
                                } else {
                                    am.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 24:
                ubc ubcVar = (ubc) this.b;
                gh6 gh6Var = (gh6) this.d;
                xbc xbcVar = ubcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = xbcVar.q1;
                wbc wbcVar = xbcVar.D1;
                if (!TextUtils.equals(str2, gh6Var.f)) {
                    View view3 = wbcVar.d;
                    if (view3 == xbcVar.u1 || view3 == xbcVar.o1) {
                        xbcVar.r1 = xbcVar.q1;
                    }
                    sbc sbcVar = ubcVar.e;
                    String str3 = gh6Var.f;
                    xbcVar.q1 = str3;
                    sbcVar.setText(xbc.A0(xbc.F0(str3, null, null, false)));
                    if (xbcVar.m1 != null) {
                        view2 = xbcVar.n1;
                    } else {
                        view2 = xbcVar.t1;
                    }
                    wbcVar.D(view2);
                    xbc.K0(xbcVar.q1);
                    xbcVar.O0();
                    return;
                }
                return;
            case 25:
                it1 it1Var = (it1) this.b;
                hdc hdcVar = (hdc) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = it1Var.b;
                hdcVar.K(j2, true, false);
                TLRPC.Chat M03 = li7.s1(it1Var.a).M0(Long.valueOf(-j2));
                if (M03 != null) {
                    if (ve2.V(M03)) {
                        M0 = jh6.M0(2131743524, null);
                    } else {
                        M0 = jh6.M0(2131743522, null);
                    }
                } else {
                    M0 = jh6.M0(2131743523, null);
                }
                m41.b0(it1Var.c).K(2131624105, am.V2(M0), jh6.M0(2131743459, null), new nqb(it1Var, hdcVar, (byte) 21)).j();
                o8Var.d(true);
                return;
            case 26:
                ((hzc) this.b).z0((Context) this.c, (xta) this.d, view);
                return;
            case 27:
                uz5 uz5Var = (uz5) this.d;
                z63 z63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(z63Var.f, str4)) {
                    z63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", z63Var.g()).apply();
                    } catch (Exception e2) {
                        lf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    z63Var.b.W();
                }
                uz5Var.v();
                return;
            default:
                ((ce[]) this.c)[0].dismiss();
                am.g(((x1d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
