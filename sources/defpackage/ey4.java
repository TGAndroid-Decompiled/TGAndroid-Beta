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
public final class ey4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ey4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        dy0 dy0Var;
        bl3 bl3Var;
        my0 my0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                wqb wqbVar = (wqb) this.d;
                if (((hy4) this.b).A1.a == pk.a) {
                    new y1b(context, wqbVar).show();
                    return;
                }
                return;
            case 1:
                rz4 rz4Var = (rz4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                kf9 kf9Var = (kf9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    bw5 G = bw5.G(frameLayout, rz4Var.J0, kf9Var);
                    kf9Var.b(G, new zy4(Q, (byte) 0), new wf4(rz4Var, kf9Var, G, (byte) 11));
                    return;
                }
                return;
            case 2:
                uz4 uz4Var = (uz4) this.b;
                uz4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = nd6.M0(2131749300, null);
                alertDialog$Builder.a.U = hm.S2(nd6.M0(2131749301, null));
                alertDialog$Builder.j(nd6.M0(2131749302, null), new ux4(uz4Var, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ym7 ym7Var = (ym7) this.c;
                wqb wqbVar2 = (wqb) this.d;
                if (hm.g(((JSONObject) this.b).optString("text"))) {
                    new d41(ym7Var.F, wqbVar2).i(nd6.M0(2131742608, null)).j();
                    return;
                }
                return;
            case 4:
                ((j78) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((my0) this.d).dismiss();
                return;
            case 5:
                re8 re8Var = (re8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (re8Var.B1) {
                    zn2 zn2Var = new zn2(context2, re8Var.G1);
                    zn2Var.F0(re8Var.A1.a, 2);
                    zn2Var.r1 = new ry(re8Var, bitmap, (byte) 6);
                    zn2Var.q1 = new wz5(re8Var, (byte) 1);
                    zn2Var.show();
                    return;
                }
                Runnable runnable = re8Var.K1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                g76 g76Var = (g76) this.b;
                my0 my0Var2 = (my0) this.c;
                e eVar = (e) this.d;
                try {
                    if (g76Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", g76Var.b));
                        if (my0Var2 != null && (dy0Var = my0Var2.c) != null) {
                            new d41(dy0Var, null).k(false).j();
                        } else {
                            d41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 7:
                fl6 fl6Var = (fl6) this.b;
                fl6Var.getClass();
                ((bw5) this.c).u();
                int i = ((ee7) this.d).a;
                if (fl6Var.c.getCurrentPosition() == 0 && (bl3Var = fl6Var.M) != null) {
                    bl3Var.Q4(i);
                    return;
                }
                if (fl6Var.M == null) {
                    fl6Var.t0(null);
                }
                fl6Var.L = Integer.valueOf(i);
                fl6Var.u0(0, true);
                fl6Var.c.F(0);
                return;
            case 8:
                n77 n77Var = (n77) this.b;
                s77 s77Var = (s77) this.c;
                s77 s77Var2 = (s77) this.d;
                t77 t77Var = n77Var.d0;
                w67 w67Var = t77Var.d;
                boolean z = w67Var.l;
                boolean z2 = !z;
                w67Var.l = z2;
                if (!z) {
                    if (!w67Var.k) {
                        w67Var.k = true;
                        t77Var.y = true;
                    }
                } else {
                    if (t77Var.y) {
                        w67Var.k = false;
                    }
                    t77Var.y = false;
                }
                s77Var.a(z2, true);
                s77Var2.a(w67Var.k, true);
                n77Var.i();
                n77Var.l(true);
                return;
            case 9:
                d97 d97Var = (d97) this.b;
                jk.Q((Context) this.c, d97Var.w1, new lh6(d97Var, (byte) 15), (wqb) this.d, 0).p1();
                return;
            case 10:
                my0[] my0VarArr = (my0[]) this.b;
                rfc rfcVar = (rfc) this.c;
                String str = (String) this.d;
                my0 my0Var3 = my0VarArr[0];
                if (my0Var3 != null) {
                    my0Var3.dismiss();
                    my0VarArr[0] = null;
                    rfcVar.a(str);
                    return;
                }
                return;
            case 11:
                my0[] my0VarArr2 = (my0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((c61) this.b).R && (my0Var = my0VarArr2[0]) != null) {
                    my0Var.dismiss();
                    my0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                wdb wdbVar = (wdb) this.b;
                Context context3 = (Context) this.c;
                j98 j98Var = (j98) this.d;
                if (wdbVar.r1) {
                    zn2 zn2Var2 = new zn2(context3, wdbVar.w1);
                    wdbVar.J1 = zn2Var2;
                    zn2Var2.F0(wdbVar.q1.a, 2);
                    zn2Var2.r1 = new ry(wdbVar, j98Var, (byte) 7);
                    zn2Var2.q1 = new cd0(wdbVar, j98Var, (byte) 3);
                    zn2Var2.show();
                    return;
                }
                Runnable runnable3 = wdbVar.A1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                x88 x88Var = ((r88) this.b).x;
                x88Var.x0((ucb) this.c, (TL_stories.StoryItem) this.d);
                r88 r88Var = x88Var.j1;
                if (r88Var != null) {
                    r88Var.a();
                    return;
                }
                return;
            case 14:
                r88 r88Var2 = (r88) this.b;
                lfb lfbVar = (lfb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                d41 Y = d41.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, hm.N2(nd6.M0(2131745629, null), -1, 0, new h78(r88Var2, lfbVar, (byte) 2), null)).j();
                    return;
                }
                return;
            case 15:
                ((f98) this.b).F0((TLRPC.ChatFull) this.c, (le5) this.d);
                return;
            case 16:
                vf8 vf8Var = (vf8) this.b;
                Context context4 = (Context) this.c;
                wqb wqbVar3 = (wqb) this.d;
                kv4 kv4Var = vf8Var.h;
                if (kv4Var == null) {
                    kv4 kv4Var2 = new kv4(context4, wqbVar3, nd6.M0(2131743230, null), vf8Var.f);
                    vf8Var.h = kv4Var2;
                    kv4Var2.n(new z48(vf8Var, (byte) 23));
                    kv4Var = vf8Var.h;
                    kv4Var.p1 = vf8Var.n;
                }
                kv4Var.show();
                return;
            case 17:
                qw8 qw8Var = (qw8) this.b;
                ((bw5) this.c).u();
                xia xiaVar = qw8Var.a;
                jw8 jw8Var = new jw8(qw8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = uw8.V;
                xiaVar.h(jw8Var, null);
                return;
            case 18:
                ((ds2) this.b).m();
                ((cp9) this.c).C((ci9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((bw9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                return;
            case 20:
                ((t5a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                d6a d6aVar = (d6a) this.b;
                qv0 qv0Var = new qv0(d6aVar, (byte) 11);
                r6a r6aVar = d6aVar.b;
                new qz3(qv0Var, r6aVar.getContext(), r6aVar.s, (ArrayList) this.c).show();
                ((bw5) this.d).u();
                return;
            case 22:
                final my0 my0Var4 = (my0) this.c;
                final c61 c61Var = (c61) this.d;
                my0Var4.c0 = false;
                c61Var.setLoading(true);
                ((rza) this.b).a(new rfc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final c61 c61Var2 = c61Var;
                        final my0 my0Var5 = my0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    my0Var5.dismiss();
                                    return;
                                } else {
                                    hm.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            c61 c61Var3 = c61Var2;
                                            my0 my0Var6 = my0Var5;
                                            switch (b2) {
                                                case 0:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    my0Var5.dismiss();
                                    return;
                                } else {
                                    hm.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            c61 c61Var3 = c61Var2;
                                            my0 my0Var6 = my0Var5;
                                            switch (b2) {
                                                case 0:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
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
                final my0 my0Var5 = (my0) this.c;
                final c61 c61Var2 = (c61) this.d;
                my0Var5.c0 = false;
                c61Var2.setLoading(true);
                ((oza) this.b).a(new rfc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final c61 c61Var22 = c61Var2;
                        final my0 my0Var52 = my0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    my0Var52.dismiss();
                                    return;
                                } else {
                                    hm.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            c61 c61Var3 = c61Var22;
                                            my0 my0Var6 = my0Var52;
                                            switch (b2) {
                                                case 0:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    my0Var52.dismiss();
                                    return;
                                } else {
                                    hm.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            c61 c61Var3 = c61Var22;
                                            my0 my0Var6 = my0Var52;
                                            switch (b2) {
                                                case 0:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    my0Var6.c0 = false;
                                                    c61Var3.setLoading(false);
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
                p6c p6cVar = (p6c) this.b;
                ld6 ld6Var = (ld6) this.d;
                s6c s6cVar = p6cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = s6cVar.u1;
                r6c r6cVar = s6cVar.H1;
                if (!TextUtils.equals(str2, ld6Var.f)) {
                    View view3 = r6cVar.d;
                    if (view3 == s6cVar.y1 || view3 == s6cVar.s1) {
                        s6cVar.v1 = s6cVar.u1;
                    }
                    n6c n6cVar = p6cVar.e;
                    String str3 = ld6Var.f;
                    s6cVar.u1 = str3;
                    n6cVar.setText(s6c.F0(s6c.K0(str3, null, null)));
                    if (s6cVar.q1 != null) {
                        view2 = s6cVar.r1;
                    } else {
                        view2 = s6cVar.x1;
                    }
                    r6cVar.D(view2);
                    s6c.P0(s6cVar.u1);
                    s6cVar.T0();
                    return;
                }
                return;
            case 25:
                at1 at1Var = (at1) this.b;
                b8c b8cVar = (b8c) this.c;
                m8 m8Var = (m8) this.d;
                long j = at1Var.b;
                b8cVar.J(j, true, false);
                TLRPC.Chat N0 = ye7.t1(at1Var.a).N0(Long.valueOf(-j));
                if (N0 != null) {
                    if (de2.V(N0)) {
                        M0 = nd6.M0(2131743573, null);
                    } else {
                        M0 = nd6.M0(2131743571, null);
                    }
                } else {
                    M0 = nd6.M0(2131743572, null);
                }
                d41.b0(at1Var.c).K(2131624104, hm.S2(M0), nd6.M0(2131743508, null), new wbb(at1Var, b8cVar, (byte) 26)).j();
                m8Var.d(true);
                return;
            case 26:
                ((ytc) this.b).y0((Context) this.c, (moa) this.d, view);
                return;
            case 27:
                bw5 bw5Var = (bw5) this.d;
                z53 z53Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(z53Var.f, str4)) {
                    z53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", z53Var.g()).apply();
                    } catch (Exception e2) {
                        fd4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    z53Var.b.T();
                }
                bw5Var.u();
                return;
            default:
                ((ie[]) this.c)[0].dismiss();
                hm.g(((qwc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
