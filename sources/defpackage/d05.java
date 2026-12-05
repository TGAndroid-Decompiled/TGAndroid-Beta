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
public final class d05 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d05(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        cy0 cy0Var;
        rl3 rl3Var;
        ly0 ly0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                hvb hvbVar = (hvb) this.d;
                if (((g05) this.b).w1.a == xj.a) {
                    new i6b(context, hvbVar).show();
                    return;
                }
                return;
            case 1:
                q15 q15Var = (q15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hj9 hj9Var = (hj9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ny5 I = ny5.I(frameLayout, q15Var.H0, hj9Var);
                    hj9Var.b(I, new y05(Q, (byte) 0), new ai4(q15Var, hj9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                t15 t15Var = (t15) this.b;
                t15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ag6.M0(2131749324, null);
                alertDialog$Builder.a.U = pl.U2(ag6.M0(2131749325, null));
                alertDialog$Builder.j(ag6.M0(2131749326, null), new kw3(t15Var, (byte) 29));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                gp7 gp7Var = (gp7) this.c;
                hvb hvbVar2 = (hvb) this.d;
                if (pl.g(((JSONObject) this.b).optString("text"))) {
                    new c41(gp7Var.E, hvbVar2).i(ag6.M0(2131742581, null)).j();
                    return;
                }
                return;
            case 4:
                ((jb8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((ly0) this.d).dismiss();
                return;
            case 5:
                ri8 ri8Var = (ri8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (ri8Var.F1) {
                    ko2 ko2Var = new ko2(context2, ri8Var.K1);
                    ko2Var.z0(ri8Var.E1.a, 2);
                    ko2Var.n1 = new ey(ri8Var, bitmap, (byte) 6);
                    ko2Var.m1 = new g26(ri8Var, (byte) 1);
                    ko2Var.show();
                    return;
                }
                Runnable runnable = ri8Var.O1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                r96 r96Var = (r96) this.b;
                ly0 ly0Var2 = (ly0) this.c;
                e eVar = (e) this.d;
                try {
                    if (r96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", r96Var.b));
                        if (ly0Var2 != null && (cy0Var = ly0Var2.c) != null) {
                            new c41(cy0Var, null).k(false).j();
                        } else {
                            c41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 7:
                qn6 qn6Var = (qn6) this.b;
                qn6Var.getClass();
                ((ny5) this.c).v();
                int i = ((qg7) this.d).a;
                if (qn6Var.c.getCurrentPosition() == qn6Var.w && (rl3Var = qn6Var.N) != null) {
                    rl3Var.Q4(i);
                    return;
                }
                if (qn6Var.N == null) {
                    qn6Var.t0(null);
                }
                qn6Var.M = Integer.valueOf(i);
                qn6Var.u0(qn6Var.w ? 1 : 0, true);
                qn6Var.c.D(qn6Var.w ? 1 : 0);
                return;
            case 8:
                aa7 aa7Var = (aa7) this.b;
                fa7 fa7Var = (fa7) this.c;
                fa7 fa7Var2 = (fa7) this.d;
                ga7 ga7Var = aa7Var.d0;
                i97 i97Var = ga7Var.d;
                boolean z = i97Var.l;
                boolean z2 = !z;
                i97Var.l = z2;
                if (!z) {
                    if (!i97Var.k) {
                        i97Var.k = true;
                        ga7Var.y = true;
                    }
                } else {
                    if (ga7Var.y) {
                        i97Var.k = false;
                    }
                    ga7Var.y = false;
                }
                fa7Var.a(z2, true);
                fa7Var2.a(i97Var.k, true);
                aa7Var.i();
                aa7Var.l(true);
                return;
            case 9:
                pb7 pb7Var = (pb7) this.b;
                rj.Q((Context) this.c, pb7Var.s1, new mq6(pb7Var, (byte) 12), (hvb) this.d, 0).W0();
                return;
            case 10:
                ly0[] ly0VarArr = (ly0[]) this.b;
                fkc fkcVar = (fkc) this.c;
                String str = (String) this.d;
                ly0 ly0Var3 = ly0VarArr[0];
                if (ly0Var3 != null) {
                    ly0Var3.dismiss();
                    ly0VarArr[0] = null;
                    fkcVar.a(str);
                    return;
                }
                return;
            case 11:
                ly0[] ly0VarArr2 = (ly0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((b61) this.b).R && (ly0Var = ly0VarArr2[0]) != null) {
                    ly0Var.dismiss();
                    ly0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                fib fibVar = (fib) this.b;
                Context context3 = (Context) this.c;
                id8 id8Var = (id8) this.d;
                if (fibVar.v1) {
                    ko2 ko2Var2 = new ko2(context3, fibVar.A1);
                    fibVar.N1 = ko2Var2;
                    ko2Var2.z0(fibVar.u1.a, 2);
                    ko2Var2.n1 = new ey(fibVar, id8Var, (byte) 7);
                    ko2Var2.m1 = new ad0(fibVar, id8Var, (byte) 3);
                    ko2Var2.show();
                    return;
                }
                Runnable runnable3 = fibVar.E1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                wc8 wc8Var = ((rc8) this.b).x;
                wc8Var.z0((dhb) this.c, (TL_stories.StoryItem) this.d);
                rc8 rc8Var = wc8Var.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                    return;
                }
                return;
            case 14:
                rc8 rc8Var2 = (rc8) this.b;
                ujb ujbVar = (ujb) this.d;
                ((b8) this.c).performHapticFeedback(3);
                c41 Y = c41.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, pl.P2(ag6.M0(2131745605, null), -1, 0, new s38(rc8Var2, ujbVar, (byte) 16), null)).j();
                    return;
                }
                return;
            case 15:
                ((ed8) this.b).z0((TLRPC.ChatFull) this.c, (ug5) this.d);
                return;
            case 16:
                wj8 wj8Var = (wj8) this.b;
                Context context4 = (Context) this.c;
                hvb hvbVar3 = (hvb) this.d;
                kx4 kx4Var = wj8Var.h;
                if (kx4Var == null) {
                    kx4 kx4Var2 = new kx4(context4, hvbVar3, ag6.M0(2131743203, null), wj8Var.f);
                    wj8Var.h = kx4Var2;
                    kx4Var2.n(new s58(wj8Var, (byte) 29));
                    kx4Var = wj8Var.h;
                    kx4Var.l1 = wj8Var.n;
                }
                kx4Var.show();
                return;
            case 17:
                s09 s09Var = (s09) this.b;
                ((ny5) this.c).v();
                ana anaVar = s09Var.a;
                n09 n09Var = new n09(s09Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = w09.W;
                anaVar.i(n09Var, null);
                return;
            case 18:
                ((c5c) this.b).a();
                ((zs9) this.c).C((bm9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((n8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((zz9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((t9a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                daa daaVar = (daa) this.b;
                pv0 pv0Var = new pv0(daaVar, (byte) 11);
                raa raaVar = daaVar.b;
                new p04(pv0Var, raaVar.getContext(), raaVar.s, (ArrayList) this.c).show();
                ((ny5) this.d).v();
                return;
            case 22:
                final ly0 ly0Var4 = (ly0) this.c;
                final b61 b61Var = (b61) this.d;
                ly0Var4.b0 = false;
                b61Var.setLoading(true);
                ((b4b) this.b).a(new fkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final b61 b61Var2 = b61Var;
                        final ly0 ly0Var5 = ly0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ly0Var5.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var2;
                                            ly0 ly0Var6 = ly0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ly0Var5.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var2;
                                            ly0 ly0Var6 = ly0Var5;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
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
                final ly0 ly0Var5 = (ly0) this.c;
                final b61 b61Var2 = (b61) this.d;
                ly0Var5.b0 = false;
                b61Var2.setLoading(true);
                ((z3b) this.b).a(new fkc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final b61 b61Var22 = b61Var2;
                        final ly0 ly0Var52 = ly0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    ly0Var52.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var22;
                                            ly0 ly0Var6 = ly0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    ly0Var52.dismiss();
                                    return;
                                } else {
                                    pl.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            b61 b61Var3 = b61Var22;
                                            ly0 ly0Var6 = ly0Var52;
                                            switch (b2) {
                                                case 0:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    ly0Var6.b0 = false;
                                                    b61Var3.setLoading(false);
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
                abc abcVar = (abc) this.b;
                xf6 xf6Var = (xf6) this.d;
                dbc dbcVar = abcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = dbcVar.q1;
                cbc cbcVar = dbcVar.D1;
                if (!TextUtils.equals(str2, xf6Var.f)) {
                    View view3 = cbcVar.d;
                    if (view3 == dbcVar.u1 || view3 == dbcVar.o1) {
                        dbcVar.r1 = dbcVar.q1;
                    }
                    yac yacVar = abcVar.e;
                    String str3 = xf6Var.f;
                    dbcVar.q1 = str3;
                    yacVar.setText(dbc.A0(dbc.F0(str3, null, null)));
                    if (dbcVar.m1 != null) {
                        view2 = dbcVar.n1;
                    } else {
                        view2 = dbcVar.t1;
                    }
                    cbcVar.D(view2);
                    dbc.K0(dbcVar.q1);
                    dbcVar.O0();
                    return;
                }
                return;
            case 25:
                at1 at1Var = (at1) this.b;
                ncc nccVar = (ncc) this.c;
                n8 n8Var = (n8) this.d;
                long j = at1Var.b;
                nccVar.K(j, true, false);
                TLRPC.Chat M02 = kh7.s1(at1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ne2.V(M02)) {
                        M0 = ag6.M0(2131743546, null);
                    } else {
                        M0 = ag6.M0(2131743544, null);
                    }
                } else {
                    M0 = ag6.M0(2131743545, null);
                }
                c41.b0(at1Var.c).K(2131624104, pl.U2(M0), ag6.M0(2131743481, null), new q0c(at1Var, nccVar, (byte) 11)).j();
                n8Var.d(true);
                return;
            case 26:
                ((pyc) this.b).y0((Context) this.c, (usa) this.d, view);
                return;
            case 27:
                ny5 ny5Var = (ny5) this.d;
                r63 r63Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ef4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                ny5Var.v();
                return;
            default:
                ((qd[]) this.c)[0].dismiss();
                pl.g(((g1d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
