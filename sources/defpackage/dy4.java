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
public final class dy4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dy4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        ex0 ex0Var;
        gk3 gk3Var;
        nx0 nx0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                trb trbVar = (trb) this.d;
                if (((gy4) this.b).A1.a == pj.a) {
                    new y2b(context, trbVar).show();
                    return;
                }
                return;
            case 1:
                qz4 qz4Var = (qz4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hg9 hg9Var = (hg9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    jw5 I = jw5.I(frameLayout, qz4Var.J0, hg9Var);
                    hg9Var.b(I, new yy4(Q, (byte) 0), new uf4(qz4Var, hg9Var, I, (byte) 11));
                    return;
                }
                return;
            case 2:
                tz4 tz4Var = (tz4) this.b;
                tz4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = xd6.M0(2131749324, null);
                alertDialog$Builder.a.U = hl.T2(xd6.M0(2131749325, null));
                alertDialog$Builder.j(xd6.M0(2131749326, null), new yu3(tz4Var, (byte) 28));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                fn7 fn7Var = (fn7) this.c;
                trb trbVar2 = (trb) this.d;
                if (hl.g(((JSONObject) this.b).optString("text"))) {
                    new e31(fn7Var.F, trbVar2).i(xd6.M0(2131742632, null)).j();
                    return;
                }
                return;
            case 4:
                ((g88) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((nx0) this.d).dismiss();
                return;
            case 5:
                pf8 pf8Var = (pf8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (pf8Var.B1) {
                    cn2 cn2Var = new cn2(context2, pf8Var.G1);
                    cn2Var.F0(pf8Var.A1.a, 2);
                    cn2Var.r1 = new qx(pf8Var, bitmap, (byte) 6);
                    cn2Var.q1 = new e06(pf8Var, (byte) 1);
                    cn2Var.show();
                    return;
                }
                Runnable runnable = pf8Var.K1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                p76 p76Var = (p76) this.b;
                nx0 nx0Var2 = (nx0) this.c;
                e eVar = (e) this.d;
                try {
                    if (p76Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", p76Var.b));
                        if (nx0Var2 != null && (ex0Var = nx0Var2.c) != null) {
                            new e31(ex0Var, null).k(false).j();
                        } else {
                            e31.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 7:
                ol6 ol6Var = (ol6) this.b;
                ol6Var.getClass();
                ((jw5) this.c).v();
                int i = ((ke7) this.d).a;
                if (ol6Var.c.getCurrentPosition() == ol6Var.w && (gk3Var = ol6Var.N) != null) {
                    gk3Var.P4(i);
                    return;
                }
                if (ol6Var.N == null) {
                    ol6Var.s0(null);
                }
                ol6Var.M = Integer.valueOf(i);
                ol6Var.t0(ol6Var.w ? 1 : 0, true);
                ol6Var.c.F(ol6Var.w ? 1 : 0);
                return;
            case 8:
                v77 v77Var = (v77) this.b;
                a87 a87Var = (a87) this.c;
                a87 a87Var2 = (a87) this.d;
                b87 b87Var = v77Var.d0;
                e77 e77Var = b87Var.d;
                boolean z = e77Var.l;
                boolean z2 = !z;
                e77Var.l = z2;
                if (!z) {
                    if (!e77Var.k) {
                        e77Var.k = true;
                        b87Var.y = true;
                    }
                } else {
                    if (b87Var.y) {
                        e77Var.k = false;
                    }
                    b87Var.y = false;
                }
                a87Var.a(z2, true);
                a87Var2.a(e77Var.k, true);
                v77Var.i();
                v77Var.l(true);
                return;
            case 9:
                j97 j97Var = (j97) this.b;
                jj.Q((Context) this.c, j97Var.w1, new fp6(j97Var, (byte) 11), (trb) this.d, 0).p1();
                return;
            case 10:
                nx0[] nx0VarArr = (nx0[]) this.b;
                ngc ngcVar = (ngc) this.c;
                String str = (String) this.d;
                nx0 nx0Var3 = nx0VarArr[0];
                if (nx0Var3 != null) {
                    nx0Var3.dismiss();
                    nx0VarArr[0] = null;
                    ngcVar.a(str);
                    return;
                }
                return;
            case 11:
                nx0[] nx0VarArr2 = (nx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((d51) this.b).R && (nx0Var = nx0VarArr2[0]) != null) {
                    nx0Var.dismiss();
                    nx0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                ueb uebVar = (ueb) this.b;
                Context context3 = (Context) this.c;
                fa8 fa8Var = (fa8) this.d;
                if (uebVar.r1) {
                    cn2 cn2Var2 = new cn2(context3, uebVar.w1);
                    uebVar.J1 = cn2Var2;
                    cn2Var2.F0(uebVar.q1.a, 2);
                    cn2Var2.r1 = new qx(uebVar, fa8Var, (byte) 7);
                    cn2Var2.q1 = new cc0(uebVar, fa8Var, (byte) 3);
                    cn2Var2.show();
                    return;
                }
                Runnable runnable3 = uebVar.A1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                t98 t98Var = ((o98) this.b).x;
                t98Var.x0((sdb) this.c, (TL_stories.StoryItem) this.d);
                o98 o98Var = t98Var.j1;
                if (o98Var != null) {
                    o98Var.a();
                    return;
                }
                return;
            case 14:
                o98 o98Var2 = (o98) this.b;
                jgb jgbVar = (jgb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                e31 Y = e31.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, hl.O2(xd6.M0(2131745653, null), -1, 0, new i58(o98Var2, jgbVar, (byte) 6), null)).j();
                    return;
                }
                return;
            case 15:
                ((ba8) this.b).F0((TLRPC.ChatFull) this.c, (te5) this.d);
                return;
            case 16:
                tg8 tg8Var = (tg8) this.b;
                Context context4 = (Context) this.c;
                trb trbVar3 = (trb) this.d;
                kv4 kv4Var = tg8Var.h;
                if (kv4Var == null) {
                    kv4 kv4Var2 = new kv4(context4, trbVar3, xd6.M0(2131743254, null), tg8Var.f);
                    tg8Var.h = kv4Var2;
                    kv4Var2.n(new a68(tg8Var, (byte) 22));
                    kv4Var = tg8Var.h;
                    kv4Var.p1 = tg8Var.n;
                }
                kv4Var.show();
                return;
            case 17:
                px8 px8Var = (px8) this.b;
                ((jw5) this.c).v();
                wja wjaVar = px8Var.a;
                ix8 ix8Var = new ix8(px8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = tx8.V;
                wjaVar.h(ix8Var, null);
                return;
            case 18:
                ((m1c) this.b).a();
                ((aq9) this.c).C((bj9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((zw9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.d0();
                return;
            case 20:
                ((t6a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                d7a d7aVar = (d7a) this.b;
                qu0 qu0Var = new qu0(d7aVar, (byte) 11);
                r7a r7aVar = d7aVar.b;
                new xy3(qu0Var, r7aVar.getContext(), r7aVar.s, (ArrayList) this.c).show();
                ((jw5) this.d).v();
                return;
            case 22:
                final nx0 nx0Var4 = (nx0) this.c;
                final d51 d51Var = (d51) this.d;
                nx0Var4.c0 = false;
                d51Var.setLoading(true);
                ((q0b) this.b).a(new ngc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final d51 d51Var2 = d51Var;
                        final nx0 nx0Var5 = nx0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    nx0Var5.dismiss();
                                    return;
                                } else {
                                    hl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            d51 d51Var3 = d51Var2;
                                            nx0 nx0Var6 = nx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    nx0Var5.dismiss();
                                    return;
                                } else {
                                    hl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            d51 d51Var3 = d51Var2;
                                            nx0 nx0Var6 = nx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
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
                final nx0 nx0Var5 = (nx0) this.c;
                final d51 d51Var2 = (d51) this.d;
                nx0Var5.c0 = false;
                d51Var2.setLoading(true);
                ((n0b) this.b).a(new ngc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final d51 d51Var22 = d51Var2;
                        final nx0 nx0Var52 = nx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    nx0Var52.dismiss();
                                    return;
                                } else {
                                    hl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            d51 d51Var3 = d51Var22;
                                            nx0 nx0Var6 = nx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    nx0Var52.dismiss();
                                    return;
                                } else {
                                    hl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            d51 d51Var3 = d51Var22;
                                            nx0 nx0Var6 = nx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    nx0Var6.c0 = false;
                                                    d51Var3.setLoading(false);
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
                m7c m7cVar = (m7c) this.b;
                ud6 ud6Var = (ud6) this.d;
                p7c p7cVar = m7cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p7cVar.u1;
                o7c o7cVar = p7cVar.H1;
                if (!TextUtils.equals(str2, ud6Var.f)) {
                    View view3 = o7cVar.d;
                    if (view3 == p7cVar.y1 || view3 == p7cVar.s1) {
                        p7cVar.v1 = p7cVar.u1;
                    }
                    k7c k7cVar = m7cVar.e;
                    String str3 = ud6Var.f;
                    p7cVar.u1 = str3;
                    k7cVar.setText(p7c.F0(p7c.K0(str3, null, null)));
                    if (p7cVar.q1 != null) {
                        view2 = p7cVar.r1;
                    } else {
                        view2 = p7cVar.x1;
                    }
                    o7cVar.D(view2);
                    p7c.P0(p7cVar.u1);
                    p7cVar.T0();
                    return;
                }
                return;
            case 25:
                cs1 cs1Var = (cs1) this.b;
                y8c y8cVar = (y8c) this.c;
                m8 m8Var = (m8) this.d;
                long j = cs1Var.b;
                y8cVar.J(j, true, false);
                TLRPC.Chat M02 = ef7.s1(cs1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (gd2.V(M02)) {
                        M0 = xd6.M0(2131743597, null);
                    } else {
                        M0 = xd6.M0(2131743595, null);
                    }
                } else {
                    M0 = xd6.M0(2131743596, null);
                }
                e31.b0(cs1Var.c).K(2131624104, hl.T2(M0), xd6.M0(2131743532, null), new pcb(cs1Var, y8cVar, (byte) 29)).j();
                m8Var.d(true);
                return;
            case 26:
                ((zuc) this.b).x0((Context) this.c, (kpa) this.d, view);
                return;
            case 27:
                jw5 jw5Var = (jw5) this.d;
                d53 d53Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(d53Var.f, str4)) {
                    d53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", d53Var.g()).apply();
                    } catch (Exception e2) {
                        ed4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    d53Var.b.W();
                }
                jw5Var.v();
                return;
            default:
                ((id[]) this.c)[0].dismiss();
                hl.g(((rxc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
