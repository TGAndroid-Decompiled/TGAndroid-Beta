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
public final class tz4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tz4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        by0 by0Var;
        rl3 rl3Var;
        ky0 ky0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                rtb rtbVar = (rtb) this.d;
                if (((wz4) this.b).w1.a == wj.a) {
                    new v4b(context, rtbVar).show();
                    return;
                }
                return;
            case 1:
                g15 g15Var = (g15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ai9 ai9Var = (ai9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    by5 I = by5.I(frameLayout, g15Var.H0, ai9Var);
                    ai9Var.b(I, new o05(Q, (byte) 0), new oh4(g15Var, ai9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                j15 j15Var = (j15) this.b;
                j15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = of6.M0(2131749324, null);
                alertDialog$Builder.a.U = ol.T2(of6.M0(2131749325, null));
                alertDialog$Builder.j(of6.M0(2131749326, null), new iw3(j15Var, (byte) 29));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                uo7 uo7Var = (uo7) this.c;
                rtb rtbVar2 = (rtb) this.d;
                if (ol.g(((JSONObject) this.b).optString("text"))) {
                    new b41(uo7Var.E, rtbVar2).i(of6.M0(2131742626, null)).j();
                    return;
                }
                return;
            case 4:
                ((z98) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((ky0) this.d).dismiss();
                return;
            case 5:
                jh8 jh8Var = (jh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (jh8Var.F1) {
                    jo2 jo2Var = new jo2(context2, jh8Var.K1);
                    jo2Var.z0(jh8Var.E1.a, 2);
                    jo2Var.n1 = new dy(jh8Var, bitmap, (byte) 6);
                    jo2Var.m1 = new v16(jh8Var, (byte) 1);
                    jo2Var.show();
                    return;
                }
                Runnable runnable = jh8Var.O1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                f96 f96Var = (f96) this.b;
                ky0 ky0Var2 = (ky0) this.c;
                e eVar = (e) this.d;
                try {
                    if (f96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f96Var.b));
                        if (ky0Var2 != null && (by0Var = ky0Var2.c) != null) {
                            new b41(by0Var, null).k(false).j();
                        } else {
                            b41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 7:
                en6 en6Var = (en6) this.b;
                en6Var.getClass();
                ((by5) this.c).v();
                int i = ((eg7) this.d).a;
                if (en6Var.c.getCurrentPosition() == en6Var.w && (rl3Var = en6Var.N) != null) {
                    rl3Var.Q4(i);
                    return;
                }
                if (en6Var.N == null) {
                    en6Var.t0(null);
                }
                en6Var.M = Integer.valueOf(i);
                en6Var.u0(en6Var.w ? 1 : 0, true);
                en6Var.c.D(en6Var.w ? 1 : 0);
                return;
            case 8:
                o97 o97Var = (o97) this.b;
                t97 t97Var = (t97) this.c;
                t97 t97Var2 = (t97) this.d;
                u97 u97Var = o97Var.d0;
                w87 w87Var = u97Var.d;
                boolean z = w87Var.l;
                boolean z2 = !z;
                w87Var.l = z2;
                if (!z) {
                    if (!w87Var.k) {
                        w87Var.k = true;
                        u97Var.y = true;
                    }
                } else {
                    if (u97Var.y) {
                        w87Var.k = false;
                    }
                    u97Var.y = false;
                }
                t97Var.a(z2, true);
                t97Var2.a(w87Var.k, true);
                o97Var.i();
                o97Var.l(true);
                return;
            case 9:
                cb7 cb7Var = (cb7) this.b;
                qj.Q((Context) this.c, cb7Var.s1, new zp6(cb7Var, (byte) 12), (rtb) this.d, 0).W0();
                return;
            case 10:
                ky0[] ky0VarArr = (ky0[]) this.b;
                pic picVar = (pic) this.c;
                String str = (String) this.d;
                ky0 ky0Var3 = ky0VarArr[0];
                if (ky0Var3 != null) {
                    ky0Var3.dismiss();
                    ky0VarArr[0] = null;
                    picVar.a(str);
                    return;
                }
                return;
            case 11:
                ky0[] ky0VarArr2 = (ky0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((a61) this.b).R && (ky0Var = ky0VarArr2[0]) != null) {
                    ky0Var.dismiss();
                    ky0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                rgb rgbVar = (rgb) this.b;
                Context context3 = (Context) this.c;
                zb8 zb8Var = (zb8) this.d;
                if (rgbVar.v1) {
                    jo2 jo2Var2 = new jo2(context3, rgbVar.A1);
                    rgbVar.N1 = jo2Var2;
                    jo2Var2.z0(rgbVar.u1.a, 2);
                    jo2Var2.n1 = new dy(rgbVar, zb8Var, (byte) 7);
                    jo2Var2.m1 = new zc0(rgbVar, zb8Var, (byte) 3);
                    jo2Var2.show();
                    return;
                }
                Runnable runnable3 = rgbVar.E1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                nb8 nb8Var = ((hb8) this.b).x;
                nb8Var.z0((pfb) this.c, (TL_stories.StoryItem) this.d);
                hb8 hb8Var = nb8Var.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                    return;
                }
                return;
            case 14:
                hb8 hb8Var2 = (hb8) this.b;
                gib gibVar = (gib) this.d;
                ((a8) this.c).performHapticFeedback(3);
                b41 Y = b41.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, ol.O2(of6.M0(2131745648, null), -1, 0, new c78(hb8Var2, gibVar, (byte) 6), null)).j();
                    return;
                }
                return;
            case 15:
                ((vb8) this.b).z0((TLRPC.ChatFull) this.c, (lg5) this.d);
                return;
            case 16:
                ni8 ni8Var = (ni8) this.b;
                Context context4 = (Context) this.c;
                rtb rtbVar3 = (rtb) this.d;
                ax4 ax4Var = ni8Var.h;
                if (ax4Var == null) {
                    ax4 ax4Var2 = new ax4(context4, rtbVar3, of6.M0(2131743248, null), ni8Var.f);
                    ni8Var.h = ax4Var2;
                    ax4Var2.n(new u58(ni8Var, (byte) 25));
                    ax4Var = ni8Var.h;
                    ax4Var.l1 = ni8Var.n;
                }
                ax4Var.show();
                return;
            case 17:
                jz8 jz8Var = (jz8) this.b;
                ((by5) this.c).v();
                qla qlaVar = jz8Var.a;
                cz8 cz8Var = new cz8(jz8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = nz8.V;
                qlaVar.h(cz8Var, null);
                return;
            case 18:
                ((n3c) this.b).a();
                ((tr9) this.c).C((uk9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((ry9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((l8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                v8a v8aVar = (v8a) this.b;
                ov0 ov0Var = new ov0(v8aVar, (byte) 11);
                j9a j9aVar = v8aVar.b;
                new o04(ov0Var, j9aVar.getContext(), j9aVar.s, (ArrayList) this.c).show();
                ((by5) this.d).v();
                return;
            case 22:
                final ky0 ky0Var4 = (ky0) this.c;
                final a61 a61Var = (a61) this.d;
                ky0Var4.b0 = false;
                a61Var.setLoading(true);
                ((n2b) this.b).a(new pic() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final a61 a61Var2 = a61Var;
                        final ky0 ky0Var5 = ky0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ky0Var5.dismiss();
                                    return;
                                } else {
                                    ol.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            a61 a61Var3 = a61Var2;
                                            ky0 ky0Var6 = ky0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ky0Var5.dismiss();
                                    return;
                                } else {
                                    ol.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            a61 a61Var3 = a61Var2;
                                            ky0 ky0Var6 = ky0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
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
                final ky0 ky0Var5 = (ky0) this.c;
                final a61 a61Var2 = (a61) this.d;
                ky0Var5.b0 = false;
                a61Var2.setLoading(true);
                ((k2b) this.b).a(new pic() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final a61 a61Var22 = a61Var2;
                        final ky0 ky0Var52 = ky0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ky0Var52.dismiss();
                                    return;
                                } else {
                                    ol.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            a61 a61Var3 = a61Var22;
                                            ky0 ky0Var6 = ky0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ky0Var52.dismiss();
                                    return;
                                } else {
                                    ol.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            a61 a61Var3 = a61Var22;
                                            ky0 ky0Var6 = ky0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ky0Var6.b0 = false;
                                                    a61Var3.setLoading(false);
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
                l9c l9cVar = (l9c) this.b;
                lf6 lf6Var = (lf6) this.d;
                o9c o9cVar = l9cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = o9cVar.q1;
                n9c n9cVar = o9cVar.D1;
                if (!TextUtils.equals(str2, lf6Var.f)) {
                    View view3 = n9cVar.d;
                    if (view3 == o9cVar.u1 || view3 == o9cVar.o1) {
                        o9cVar.r1 = o9cVar.q1;
                    }
                    j9c j9cVar = l9cVar.e;
                    String str3 = lf6Var.f;
                    o9cVar.q1 = str3;
                    j9cVar.setText(o9c.z0(o9c.E0(str3, null, null)));
                    if (o9cVar.m1 != null) {
                        view2 = o9cVar.n1;
                    } else {
                        view2 = o9cVar.t1;
                    }
                    n9cVar.D(view2);
                    o9c.J0(o9cVar.q1);
                    o9cVar.N0();
                    return;
                }
                return;
            case 25:
                at1 at1Var = (at1) this.b;
                yac yacVar = (yac) this.c;
                m8 m8Var = (m8) this.d;
                long j = at1Var.b;
                yacVar.J(j, true, false);
                TLRPC.Chat M02 = yg7.s1(at1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ne2.V(M02)) {
                        M0 = of6.M0(2131743591, null);
                    } else {
                        M0 = of6.M0(2131743589, null);
                    }
                } else {
                    M0 = of6.M0(2131743590, null);
                }
                b41.b0(at1Var.c).K(2131624104, ol.T2(M0), of6.M0(2131743526, null), new bac(at1Var, yacVar, (byte) 0)).j();
                m8Var.d(true);
                return;
            case 26:
                ((xwc) this.b).y0((Context) this.c, (hra) this.d, view);
                return;
            case 27:
                by5 by5Var = (by5) this.d;
                r63 r63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ue4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                by5Var.v();
                return;
            default:
                ((pd[]) this.c)[0].dismiss();
                ol.g(((rzc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
