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
public final class uz4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uz4(Object obj, Object obj2, Object obj3, byte b) {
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
                stb stbVar = (stb) this.d;
                if (((xz4) this.b).w1.a == wj.a) {
                    new w4b(context, stbVar).show();
                    return;
                }
                return;
            case 1:
                h15 h15Var = (h15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                bi9 bi9Var = (bi9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    cy5 I = cy5.I(frameLayout, h15Var.H0, bi9Var);
                    bi9Var.b(I, new p05(Q, (byte) 0), new ph4(h15Var, bi9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                k15 k15Var = (k15) this.b;
                k15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = pf6.M0(2131749324, null);
                alertDialog$Builder.a.U = ol.T2(pf6.M0(2131749325, null));
                alertDialog$Builder.j(pf6.M0(2131749326, null), new iw3(k15Var, (byte) 29));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                vo7 vo7Var = (vo7) this.c;
                stb stbVar2 = (stb) this.d;
                if (ol.g(((JSONObject) this.b).optString("text"))) {
                    new b41(vo7Var.E, stbVar2).i(pf6.M0(2131742626, null)).j();
                    return;
                }
                return;
            case 4:
                ((aa8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((ky0) this.d).dismiss();
                return;
            case 5:
                kh8 kh8Var = (kh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (kh8Var.F1) {
                    jo2 jo2Var = new jo2(context2, kh8Var.K1);
                    jo2Var.z0(kh8Var.E1.a, 2);
                    jo2Var.n1 = new dy(kh8Var, bitmap, (byte) 6);
                    jo2Var.m1 = new w16(kh8Var, (byte) 1);
                    jo2Var.show();
                    return;
                }
                Runnable runnable = kh8Var.O1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                g96 g96Var = (g96) this.b;
                ky0 ky0Var2 = (ky0) this.c;
                e eVar = (e) this.d;
                try {
                    if (g96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", g96Var.b));
                        if (ky0Var2 != null && (by0Var = ky0Var2.c) != null) {
                            new b41(by0Var, null).k(false).j();
                        } else {
                            b41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 7:
                fn6 fn6Var = (fn6) this.b;
                fn6Var.getClass();
                ((cy5) this.c).v();
                int i = ((fg7) this.d).a;
                if (fn6Var.c.getCurrentPosition() == fn6Var.w && (rl3Var = fn6Var.N) != null) {
                    rl3Var.Q4(i);
                    return;
                }
                if (fn6Var.N == null) {
                    fn6Var.t0(null);
                }
                fn6Var.M = Integer.valueOf(i);
                fn6Var.u0(fn6Var.w ? 1 : 0, true);
                fn6Var.c.D(fn6Var.w ? 1 : 0);
                return;
            case 8:
                p97 p97Var = (p97) this.b;
                u97 u97Var = (u97) this.c;
                u97 u97Var2 = (u97) this.d;
                v97 v97Var = p97Var.d0;
                x87 x87Var = v97Var.d;
                boolean z = x87Var.l;
                boolean z2 = !z;
                x87Var.l = z2;
                if (!z) {
                    if (!x87Var.k) {
                        x87Var.k = true;
                        v97Var.y = true;
                    }
                } else {
                    if (v97Var.y) {
                        x87Var.k = false;
                    }
                    v97Var.y = false;
                }
                u97Var.a(z2, true);
                u97Var2.a(x87Var.k, true);
                p97Var.i();
                p97Var.l(true);
                return;
            case 9:
                db7 db7Var = (db7) this.b;
                qj.Q((Context) this.c, db7Var.s1, new aq6(db7Var, (byte) 12), (stb) this.d, 0).W0();
                return;
            case 10:
                ky0[] ky0VarArr = (ky0[]) this.b;
                qic qicVar = (qic) this.c;
                String str = (String) this.d;
                ky0 ky0Var3 = ky0VarArr[0];
                if (ky0Var3 != null) {
                    ky0Var3.dismiss();
                    ky0VarArr[0] = null;
                    qicVar.a(str);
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
                sgb sgbVar = (sgb) this.b;
                Context context3 = (Context) this.c;
                ac8 ac8Var = (ac8) this.d;
                if (sgbVar.v1) {
                    jo2 jo2Var2 = new jo2(context3, sgbVar.A1);
                    sgbVar.N1 = jo2Var2;
                    jo2Var2.z0(sgbVar.u1.a, 2);
                    jo2Var2.n1 = new dy(sgbVar, ac8Var, (byte) 7);
                    jo2Var2.m1 = new zc0(sgbVar, ac8Var, (byte) 3);
                    jo2Var2.show();
                    return;
                }
                Runnable runnable3 = sgbVar.E1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                ob8 ob8Var = ((ib8) this.b).x;
                ob8Var.z0((qfb) this.c, (TL_stories.StoryItem) this.d);
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    return;
                }
                return;
            case 14:
                ib8 ib8Var2 = (ib8) this.b;
                hib hibVar = (hib) this.d;
                ((a8) this.c).performHapticFeedback(3);
                b41 Y = b41.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, ol.O2(pf6.M0(2131745648, null), -1, 0, new d78(ib8Var2, hibVar, (byte) 6), null)).j();
                    return;
                }
                return;
            case 15:
                ((wb8) this.b).z0((TLRPC.ChatFull) this.c, (mg5) this.d);
                return;
            case 16:
                oi8 oi8Var = (oi8) this.b;
                Context context4 = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                bx4 bx4Var = oi8Var.h;
                if (bx4Var == null) {
                    bx4 bx4Var2 = new bx4(context4, stbVar3, pf6.M0(2131743248, null), oi8Var.f);
                    oi8Var.h = bx4Var2;
                    bx4Var2.n(new v58(oi8Var, (byte) 25));
                    bx4Var = oi8Var.h;
                    bx4Var.l1 = oi8Var.n;
                }
                bx4Var.show();
                return;
            case 17:
                kz8 kz8Var = (kz8) this.b;
                ((cy5) this.c).v();
                rla rlaVar = kz8Var.a;
                dz8 dz8Var = new dz8(kz8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = oz8.V;
                rlaVar.h(dz8Var, null);
                return;
            case 18:
                ((o3c) this.b).a();
                ((ur9) this.c).C((vk9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((sy9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((m8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                w8a w8aVar = (w8a) this.b;
                ov0 ov0Var = new ov0(w8aVar, (byte) 11);
                k9a k9aVar = w8aVar.b;
                new o04(ov0Var, k9aVar.getContext(), k9aVar.s, (ArrayList) this.c).show();
                ((cy5) this.d).v();
                return;
            case 22:
                final ky0 ky0Var4 = (ky0) this.c;
                final a61 a61Var = (a61) this.d;
                ky0Var4.b0 = false;
                a61Var.setLoading(true);
                ((o2b) this.b).a(new qic() {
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
                ((l2b) this.b).a(new qic() {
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
                m9c m9cVar = (m9c) this.b;
                mf6 mf6Var = (mf6) this.d;
                p9c p9cVar = m9cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p9cVar.q1;
                o9c o9cVar = p9cVar.D1;
                if (!TextUtils.equals(str2, mf6Var.f)) {
                    View view3 = o9cVar.d;
                    if (view3 == p9cVar.u1 || view3 == p9cVar.o1) {
                        p9cVar.r1 = p9cVar.q1;
                    }
                    k9c k9cVar = m9cVar.e;
                    String str3 = mf6Var.f;
                    p9cVar.q1 = str3;
                    k9cVar.setText(p9c.z0(p9c.E0(str3, null, null)));
                    if (p9cVar.m1 != null) {
                        view2 = p9cVar.n1;
                    } else {
                        view2 = p9cVar.t1;
                    }
                    o9cVar.D(view2);
                    p9c.J0(p9cVar.q1);
                    p9cVar.N0();
                    return;
                }
                return;
            case 25:
                at1 at1Var = (at1) this.b;
                zac zacVar = (zac) this.c;
                m8 m8Var = (m8) this.d;
                long j = at1Var.b;
                zacVar.J(j, true, false);
                TLRPC.Chat M02 = zg7.s1(at1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ne2.V(M02)) {
                        M0 = pf6.M0(2131743591, null);
                    } else {
                        M0 = pf6.M0(2131743589, null);
                    }
                } else {
                    M0 = pf6.M0(2131743590, null);
                }
                b41.b0(at1Var.c).K(2131624104, ol.T2(M0), pf6.M0(2131743526, null), new cac(at1Var, zacVar, (byte) 0)).j();
                m8Var.d(true);
                return;
            case 26:
                ((ywc) this.b).y0((Context) this.c, (ira) this.d, view);
                return;
            case 27:
                cy5 cy5Var = (cy5) this.d;
                r63 r63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ve4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                cy5Var.v();
                return;
            default:
                ((pd[]) this.c)[0].dismiss();
                ol.g(((szc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
