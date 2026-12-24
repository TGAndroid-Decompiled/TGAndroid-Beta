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
public final class p25 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public p25(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        iy0 iy0Var;
        om3 om3Var;
        ry0 ry0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                k0c k0cVar = (k0c) this.d;
                if (((s25) this.b).w1.a == jk.a) {
                    new vab(context, k0cVar).show();
                    return;
                }
                return;
            case 1:
                a45 a45Var = (a45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jn9 jn9Var = (jn9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g16 I = g16.I(frameLayout, a45Var.H0, jn9Var);
                    i35 i35Var = new i35(R, (byte) 0);
                    long j = jn9Var.r + jn9Var.s;
                    j69 j69Var = new j69(i35Var, (byte) 17);
                    yc9 yc9Var = new yc9(jn9Var, i35Var, (byte) 15);
                    if (jn9Var.n > 0 && j > 0) {
                        String M02 = wi6.M0(2131750201, null);
                        String E = wi6.E(jn9Var.n, ' ');
                        int i = p0c.z8;
                        int i2 = p0c.y8;
                        I.a(2131232749, null, M02, E, i, i2, j69Var);
                        I.a(2131231841, null, wi6.M0(2131750202, null), ik.j(j, jk.b).o(2).d(), i, i2, yc9Var);
                        g55 g55Var = a45Var.A2;
                        if (g55Var == null) {
                            a45Var.O();
                            g55Var = new g55(a45Var.X0, v7e.m(a45Var.H0), a45Var.H0, bm.M(6.0f));
                            a45Var.A2 = g55Var;
                        }
                        if (!g55Var.d(jn9Var, jn9Var.getContent(), a45Var.O(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        yc9Var.run();
                        return;
                    } else {
                        j69Var.run();
                        return;
                    }
                }
                return;
            case 2:
                e45 e45Var = (e45) this.b;
                e45Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = wi6.M0(2131749250, null);
                alertDialog$Builder.a.U = bm.W2(wi6.M0(2131749251, null));
                alertDialog$Builder.j(wi6.M0(2131749252, null), new c45(e45Var, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ls7 ls7Var = (ls7) this.c;
                k0c k0cVar2 = (k0c) this.d;
                if (bm.g(((JSONObject) this.b).optString("text"))) {
                    new j41(ls7Var.E, k0cVar2).i(wi6.M0(2131742459, null)).j();
                    return;
                }
                return;
            case 4:
                ((jf8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((ry0) this.d).dismiss();
                return;
            case 5:
                sm8 sm8Var = (sm8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (sm8Var.n1) {
                    dp2 dp2Var = new dp2(context2, sm8Var.s1);
                    dp2Var.A0(sm8Var.m1.a, 2);
                    dp2Var.n1 = new oy(sm8Var, bitmap, (byte) 6);
                    dp2Var.m1 = new a56(sm8Var, (byte) 1);
                    dp2Var.show();
                    return;
                }
                Runnable runnable = sm8Var.w1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                oc6 oc6Var = (oc6) this.b;
                ry0 ry0Var2 = (ry0) this.c;
                e eVar = (e) this.d;
                try {
                    if (oc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", oc6Var.b));
                        if (ry0Var2 != null && (iy0Var = ry0Var2.c) != null) {
                            new j41(iy0Var, null).k(false).j();
                        } else {
                            j41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 7:
                qq6 qq6Var = (qq6) this.b;
                qq6Var.getClass();
                ((g16) this.c).v();
                int i3 = ((vj7) this.d).a;
                if (qq6Var.c.getCurrentPosition() == qq6Var.w && (om3Var = qq6Var.N) != null) {
                    om3Var.R4(i3);
                    return;
                }
                if (qq6Var.N == null) {
                    qq6Var.u0(null);
                }
                qq6Var.M = Integer.valueOf(i3);
                qq6Var.v0(qq6Var.w ? 1 : 0, true);
                qq6Var.c.E(qq6Var.w ? 1 : 0);
                return;
            case 8:
                bd7 bd7Var = (bd7) this.b;
                gd7 gd7Var = (gd7) this.c;
                gd7 gd7Var2 = (gd7) this.d;
                hd7 hd7Var = bd7Var.d0;
                jc7 jc7Var = hd7Var.d;
                boolean z = jc7Var.l;
                boolean z2 = !z;
                jc7Var.l = z2;
                if (!z) {
                    if (!jc7Var.k) {
                        jc7Var.k = true;
                        hd7Var.y = true;
                    }
                } else {
                    if (hd7Var.y) {
                        jc7Var.k = false;
                    }
                    hd7Var.y = false;
                }
                gd7Var.a(z2, true);
                gd7Var2.a(jc7Var.k, true);
                bd7Var.i();
                bd7Var.l(true);
                return;
            case 9:
                se7 se7Var = (se7) this.b;
                dk.Q((Context) this.c, se7Var.s1, new rq6(se7Var, (byte) 14), (k0c) this.d, 0).i1();
                return;
            case 10:
                ry0[] ry0VarArr = (ry0[]) this.b;
                cqc cqcVar = (cqc) this.c;
                String str = (String) this.d;
                ry0 ry0Var3 = ry0VarArr[0];
                if (ry0Var3 != null) {
                    ry0Var3.dismiss();
                    ry0VarArr[0] = null;
                    cqcVar.a(str);
                    return;
                }
                return;
            case 11:
                ry0[] ry0VarArr2 = (ry0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((l61) this.b).R && (ry0Var = ry0VarArr2[0]) != null) {
                    ry0Var.dismiss();
                    ry0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                bnb bnbVar = (bnb) this.b;
                Context context3 = (Context) this.c;
                hh8 hh8Var = (hh8) this.d;
                if (bnbVar.e1) {
                    dp2 dp2Var2 = new dp2(context3, bnbVar.j1);
                    bnbVar.w1 = dp2Var2;
                    dp2Var2.A0(bnbVar.d1.a, 2);
                    dp2Var2.n1 = new oy(bnbVar, hh8Var, (byte) 7);
                    dp2Var2.m1 = new ld0(bnbVar, hh8Var, (byte) 3);
                    dp2Var2.show();
                    return;
                }
                Runnable runnable3 = bnbVar.n1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                vg8 vg8Var = ((qg8) this.b).x;
                vg8Var.r0((zlb) this.c, (TL_stories.StoryItem) this.d);
                qg8 qg8Var = vg8Var.U0;
                if (qg8Var != null) {
                    qg8Var.a();
                    return;
                }
                return;
            case 14:
                qg8 qg8Var2 = (qg8) this.b;
                qob qobVar = (qob) this.d;
                ((c8) this.c).performHapticFeedback(3);
                j41 Y = j41.Y();
                if (Y != null) {
                    Y.Q(2131624058, 36, bm.R2(wi6.M0(2131745523, null), -1, 0, new b08(qg8Var2, qobVar, (byte) 25), null)).j();
                    return;
                }
                return;
            case 15:
                ((dh8) this.b).A0((TLRPC.ChatFull) this.c, (pj5) this.d);
                return;
            case 16:
                xn8 xn8Var = (xn8) this.b;
                Context context4 = (Context) this.c;
                k0c k0cVar3 = (k0c) this.d;
                py4 py4Var = xn8Var.h;
                if (py4Var == null) {
                    py4 py4Var2 = new py4(context4, k0cVar3, wi6.M0(2131743084, null), xn8Var.f);
                    xn8Var.h = py4Var2;
                    py4Var2.n(new zm8(xn8Var, (byte) 4));
                    py4Var = xn8Var.h;
                    py4Var.l1 = xn8Var.n;
                }
                py4Var.show();
                return;
            case 17:
                x49 x49Var = (x49) this.b;
                ((g16) this.c).v();
                mra mraVar = x49Var.a;
                s49 s49Var = new s49(x49Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = b59.a0;
                mraVar.i(s49Var, null);
                return;
            case 18:
                ((qac) this.b).b();
                ((dx9) this.c).C((dq9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((b4a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((xda) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                iea ieaVar = (iea) this.b;
                vv0 vv0Var = new vv0(ieaVar, (byte) 12);
                wea weaVar = ieaVar.b;
                new l14(vv0Var, weaVar.getContext(), weaVar.s, (ArrayList) this.c).show();
                ((g16) this.d).v();
                return;
            case 22:
                final ry0 ry0Var4 = (ry0) this.c;
                final l61 l61Var = (l61) this.d;
                ry0Var4.b0 = false;
                l61Var.setLoading(true);
                ((n8b) this.b).a(new cqc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final l61 l61Var2 = l61Var;
                        final ry0 ry0Var5 = ry0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ry0Var5.dismiss();
                                    return;
                                } else {
                                    bm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var2;
                                            ry0 ry0Var6 = ry0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ry0Var5.dismiss();
                                    return;
                                } else {
                                    bm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var2;
                                            ry0 ry0Var6 = ry0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ry0Var6.b0 = false;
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
                final ry0 ry0Var5 = (ry0) this.c;
                final l61 l61Var2 = (l61) this.d;
                ry0Var5.b0 = false;
                l61Var2.setLoading(true);
                ((l8b) this.b).a(new cqc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final l61 l61Var22 = l61Var2;
                        final ry0 ry0Var52 = ry0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ry0Var52.dismiss();
                                    return;
                                } else {
                                    bm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var22;
                                            ry0 ry0Var6 = ry0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ry0Var52.dismiss();
                                    return;
                                } else {
                                    bm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            l61 l61Var3 = l61Var22;
                                            ry0 ry0Var6 = ry0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ry0Var6.b0 = false;
                                                    l61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ry0Var6.b0 = false;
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
                ngc ngcVar = (ngc) this.b;
                ti6 ti6Var = (ti6) this.d;
                qgc qgcVar = ngcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = qgcVar.q1;
                pgc pgcVar = qgcVar.D1;
                if (!TextUtils.equals(str2, ti6Var.f)) {
                    View view3 = pgcVar.d;
                    if (view3 == qgcVar.u1 || view3 == qgcVar.o1) {
                        qgcVar.r1 = qgcVar.q1;
                    }
                    lgc lgcVar = ngcVar.e;
                    String str3 = ti6Var.f;
                    qgcVar.q1 = str3;
                    lgcVar.setText(qgc.B0(qgc.G0(str3, null, null)));
                    if (qgcVar.m1 != null) {
                        view2 = qgcVar.n1;
                    } else {
                        view2 = qgcVar.t1;
                    }
                    pgcVar.D(view2);
                    qgc.L0(qgcVar.q1);
                    qgcVar.P0();
                    return;
                }
                return;
            case 25:
                bt1 bt1Var = (bt1) this.b;
                bic bicVar = (bic) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = bt1Var.b;
                bicVar.K(j2, true, false);
                TLRPC.Chat M03 = pk7.u1(bt1Var.a).M0(Long.valueOf(-j2));
                if (M03 != null) {
                    if (bf2.V(M03)) {
                        M0 = wi6.M0(2131743427, null);
                    } else {
                        M0 = wi6.M0(2131743425, null);
                    }
                } else {
                    M0 = wi6.M0(2131743426, null);
                }
                j41.b0(bt1Var.c).K(2131624106, bm.W2(M0), wi6.M0(2131743362, null), new pfc(bt1Var, bicVar, (byte) 3)).j();
                o8Var.d(true);
                return;
            case 26:
                ((s4d) this.b).z0((Context) this.c, (kxa) this.d, view);
                return;
            case 27:
                g16 g16Var = (g16) this.d;
                i73 i73Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(i73Var.f, str4)) {
                    i73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", i73Var.g()).apply();
                    } catch (Exception e2) {
                        zf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    i73Var.b.Z();
                }
                g16Var.v();
                return;
            default:
                ((de[]) this.c)[0].dismiss();
                bm.g(((l7d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
