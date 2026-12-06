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
public final class j05 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public j05(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        hy0 hy0Var;
        xl3 xl3Var;
        qy0 qy0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                nvb nvbVar = (nvb) this.d;
                if (((m05) this.b).w1.a == dk.a) {
                    new r6b(context, nvbVar).show();
                    return;
                }
                return;
            case 1:
                w15 w15Var = (w15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                sj9 sj9Var = (sj9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    sy5 I = sy5.I(frameLayout, w15Var.H0, sj9Var);
                    sj9Var.b(I, new e15(Q, (byte) 0), new ei4(w15Var, sj9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                z15 z15Var = (z15) this.b;
                z15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = fg6.M0(2131749325, null);
                alertDialog$Builder.a.U = ul.U2(fg6.M0(2131749326, null));
                alertDialog$Builder.j(fg6.M0(2131749327, null), new ow3(z15Var, (byte) 29));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                mp7 mp7Var = (mp7) this.c;
                nvb nvbVar2 = (nvb) this.d;
                if (ul.g(((JSONObject) this.b).optString("text"))) {
                    new h41(mp7Var.E, nvbVar2).i(fg6.M0(2131742582, null)).j();
                    return;
                }
                return;
            case 4:
                ((qb8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((qy0) this.d).dismiss();
                return;
            case 5:
                zi8 zi8Var = (zi8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (zi8Var.l1) {
                    oo2 oo2Var = new oo2(context2, zi8Var.q1);
                    oo2Var.z0(zi8Var.k1.a, 2);
                    oo2Var.n1 = new jy(zi8Var, bitmap, (byte) 6);
                    oo2Var.m1 = new l26(zi8Var, (byte) 1);
                    oo2Var.show();
                    return;
                }
                Runnable runnable = zi8Var.u1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                w96 w96Var = (w96) this.b;
                qy0 qy0Var2 = (qy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (w96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", w96Var.b));
                        if (qy0Var2 != null && (hy0Var = qy0Var2.c) != null) {
                            new h41(hy0Var, null).k(false).j();
                        } else {
                            h41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 7:
                wn6 wn6Var = (wn6) this.b;
                wn6Var.getClass();
                ((sy5) this.c).v();
                int i = ((wg7) this.d).a;
                if (wn6Var.c.getCurrentPosition() == wn6Var.w && (xl3Var = wn6Var.N) != null) {
                    xl3Var.Q4(i);
                    return;
                }
                if (wn6Var.N == null) {
                    wn6Var.t0(null);
                }
                wn6Var.M = Integer.valueOf(i);
                wn6Var.u0(wn6Var.w ? 1 : 0, true);
                wn6Var.c.E(wn6Var.w ? 1 : 0);
                return;
            case 8:
                ga7 ga7Var = (ga7) this.b;
                la7 la7Var = (la7) this.c;
                la7 la7Var2 = (la7) this.d;
                ma7 ma7Var = ga7Var.d0;
                o97 o97Var = ma7Var.d;
                boolean z = o97Var.l;
                boolean z2 = !z;
                o97Var.l = z2;
                if (!z) {
                    if (!o97Var.k) {
                        o97Var.k = true;
                        ma7Var.y = true;
                    }
                } else {
                    if (ma7Var.y) {
                        o97Var.k = false;
                    }
                    ma7Var.y = false;
                }
                la7Var.a(z2, true);
                la7Var2.a(o97Var.k, true);
                ga7Var.i();
                ga7Var.l(true);
                return;
            case 9:
                vb7 vb7Var = (vb7) this.b;
                xj.Q((Context) this.c, vb7Var.s1, new sq6(vb7Var, (byte) 12), (nvb) this.d, 0).P0();
                return;
            case 10:
                qy0[] qy0VarArr = (qy0[]) this.b;
                mkc mkcVar = (mkc) this.c;
                String str = (String) this.d;
                qy0 qy0Var3 = qy0VarArr[0];
                if (qy0Var3 != null) {
                    qy0Var3.dismiss();
                    qy0VarArr[0] = null;
                    mkcVar.a(str);
                    return;
                }
                return;
            case 11:
                qy0[] qy0VarArr2 = (qy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((g61) this.b).R && (qy0Var = qy0VarArr2[0]) != null) {
                    qy0Var.dismiss();
                    qy0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                oib oibVar = (oib) this.b;
                Context context3 = (Context) this.c;
                pd8 pd8Var = (pd8) this.d;
                if (oibVar.b1) {
                    oo2 oo2Var2 = new oo2(context3, oibVar.g1);
                    oibVar.t1 = oo2Var2;
                    oo2Var2.z0(oibVar.a1.a, 2);
                    oo2Var2.n1 = new jy(oibVar, pd8Var, (byte) 7);
                    oo2Var2.m1 = new fd0(oibVar, pd8Var, (byte) 3);
                    oo2Var2.show();
                    return;
                }
                Runnable runnable3 = oibVar.k1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                dd8 dd8Var = ((yc8) this.b).x;
                dd8Var.r0((mhb) this.c, (TL_stories.StoryItem) this.d);
                yc8 yc8Var = dd8Var.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                    return;
                }
                return;
            case 14:
                yc8 yc8Var2 = (yc8) this.b;
                dkb dkbVar = (dkb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                h41 Y = h41.Y();
                if (Y != null) {
                    Y.Q(2131624057, 36, ul.P2(fg6.M0(2131745606, null), -1, 0, new b58(yc8Var2, dkbVar, (byte) 16), null)).j();
                    return;
                }
                return;
            case 15:
                ((ld8) this.b).z0((TLRPC.ChatFull) this.c, (ah5) this.d);
                return;
            case 16:
                ek8 ek8Var = (ek8) this.b;
                Context context4 = (Context) this.c;
                nvb nvbVar3 = (nvb) this.d;
                qx4 qx4Var = ek8Var.h;
                if (qx4Var == null) {
                    qx4 qx4Var2 = new qx4(context4, nvbVar3, fg6.M0(2131743204, null), ek8Var.f);
                    ek8Var.h = qx4Var2;
                    qx4Var2.n(new dk8(ek8Var, (byte) 0));
                    qx4Var = ek8Var.h;
                    qx4Var.l1 = ek8Var.n;
                }
                qx4Var.show();
                return;
            case 17:
                b19 b19Var = (b19) this.b;
                ((sy5) this.c).v();
                mna mnaVar = b19Var.a;
                w09 w09Var = new w09(b19Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = f19.a0;
                mnaVar.i(w09Var, null);
                return;
            case 18:
                ((j5c) this.b).a();
                ((kt9) this.c).C((mm9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((k0a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((eaa) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                oaa oaaVar = (oaa) this.b;
                uv0 uv0Var = new uv0(oaaVar, (byte) 11);
                cba cbaVar = oaaVar.b;
                new t04(uv0Var, cbaVar.getContext(), cbaVar.s, (ArrayList) this.c).show();
                ((sy5) this.d).v();
                return;
            case 22:
                final qy0 qy0Var4 = (qy0) this.c;
                final g61 g61Var = (g61) this.d;
                qy0Var4.b0 = false;
                g61Var.setLoading(true);
                ((k4b) this.b).a(new mkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final g61 g61Var2 = g61Var;
                        final qy0 qy0Var5 = qy0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    qy0Var5.dismiss();
                                    return;
                                } else {
                                    ul.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            g61 g61Var3 = g61Var2;
                                            qy0 qy0Var6 = qy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    qy0Var5.dismiss();
                                    return;
                                } else {
                                    ul.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            g61 g61Var3 = g61Var2;
                                            qy0 qy0Var6 = qy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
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
                final qy0 qy0Var5 = (qy0) this.c;
                final g61 g61Var2 = (g61) this.d;
                qy0Var5.b0 = false;
                g61Var2.setLoading(true);
                ((i4b) this.b).a(new mkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final g61 g61Var22 = g61Var2;
                        final qy0 qy0Var52 = qy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    qy0Var52.dismiss();
                                    return;
                                } else {
                                    ul.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            g61 g61Var3 = g61Var22;
                                            qy0 qy0Var6 = qy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    qy0Var52.dismiss();
                                    return;
                                } else {
                                    ul.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            g61 g61Var3 = g61Var22;
                                            qy0 qy0Var6 = qy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    qy0Var6.b0 = false;
                                                    g61Var3.setLoading(false);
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
                gbc gbcVar = (gbc) this.b;
                cg6 cg6Var = (cg6) this.d;
                jbc jbcVar = gbcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = jbcVar.q1;
                ibc ibcVar = jbcVar.D1;
                if (!TextUtils.equals(str2, cg6Var.f)) {
                    View view3 = ibcVar.d;
                    if (view3 == jbcVar.u1 || view3 == jbcVar.o1) {
                        jbcVar.r1 = jbcVar.q1;
                    }
                    ebc ebcVar = gbcVar.e;
                    String str3 = cg6Var.f;
                    jbcVar.q1 = str3;
                    ebcVar.setText(jbc.A0(jbc.F0(str3, null, null, false)));
                    if (jbcVar.m1 != null) {
                        view2 = jbcVar.n1;
                    } else {
                        view2 = jbcVar.t1;
                    }
                    ibcVar.D(view2);
                    jbc.K0(jbcVar.q1);
                    jbcVar.O0();
                    return;
                }
                return;
            case 25:
                gt1 gt1Var = (gt1) this.b;
                tcc tccVar = (tcc) this.c;
                o8 o8Var = (o8) this.d;
                long j = gt1Var.b;
                tccVar.K(j, true, false);
                TLRPC.Chat M02 = qh7.s1(gt1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (se2.V(M02)) {
                        M0 = fg6.M0(2131743547, null);
                    } else {
                        M0 = fg6.M0(2131743545, null);
                    }
                } else {
                    M0 = fg6.M0(2131743546, null);
                }
                h41.b0(gt1Var.c).K(2131624105, ul.U2(M0), fg6.M0(2131743482, null), new x0c(gt1Var, tccVar, (byte) 11)).j();
                o8Var.d(true);
                return;
            case 26:
                ((wyc) this.b).y0((Context) this.c, (hta) this.d, view);
                return;
            case 27:
                sy5 sy5Var = (sy5) this.d;
                v63 v63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(v63Var.f, str4)) {
                    v63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", v63Var.g()).apply();
                    } catch (Exception e2) {
                        if4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    v63Var.b.W();
                }
                sy5Var.v();
                return;
            default:
                ((wd[]) this.c)[0].dismiss();
                ul.g(((n1d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
