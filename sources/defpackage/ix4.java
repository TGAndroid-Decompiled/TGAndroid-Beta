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
public final class ix4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ix4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        ex0 ex0Var;
        dk3 dk3Var;
        nx0 nx0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                kqb kqbVar = (kqb) this.d;
                if (((lx4) this.b).A1.a == oj.a) {
                    new s1b(context, kqbVar).show();
                    return;
                }
                return;
            case 1:
                vy4 vy4Var = (vy4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                af9 af9Var = (af9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    gv5 I = gv5.I(frameLayout, vy4Var.J0, af9Var);
                    af9Var.b(I, new dy4(Q, (byte) 0), new of4(vy4Var, af9Var, I, (byte) 11));
                    return;
                }
                return;
            case 2:
                yy4 yy4Var = (yy4) this.b;
                yy4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = sc6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(sc6.M0(2131749325, null));
                alertDialog$Builder.j(sc6.M0(2131749326, null), new ou3(yy4Var, (byte) 29));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                dm7 dm7Var = (dm7) this.c;
                kqb kqbVar2 = (kqb) this.d;
                if (gl.g(((JSONObject) this.b).optString("text"))) {
                    new e31(dm7Var.F, kqbVar2).i(sc6.M0(2131742632, null)).j();
                    return;
                }
                return;
            case 4:
                ((z68) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((nx0) this.d).dismiss();
                return;
            case 5:
                he8 he8Var = (he8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (he8Var.v1) {
                    bn2 bn2Var = new bn2(context2, he8Var.A1);
                    bn2Var.F0(he8Var.u1.a, 2);
                    bn2Var.r1 = new qx(he8Var, bitmap, (byte) 6);
                    bn2Var.q1 = new bz5(he8Var, (byte) 1);
                    bn2Var.show();
                    return;
                }
                Runnable runnable = he8Var.E1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                l66 l66Var = (l66) this.b;
                nx0 nx0Var2 = (nx0) this.c;
                e eVar = (e) this.d;
                try {
                    if (l66Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l66Var.b));
                        if (nx0Var2 != null && (ex0Var = nx0Var2.c) != null) {
                            new e31(ex0Var, null).k(false).j();
                        } else {
                            e31.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 7:
                kk6 kk6Var = (kk6) this.b;
                kk6Var.getClass();
                ((gv5) this.c).v();
                int i = ((id7) this.d).a;
                if (kk6Var.c.getCurrentPosition() == kk6Var.w && (dk3Var = kk6Var.N) != null) {
                    dk3Var.P4(i);
                    return;
                }
                if (kk6Var.N == null) {
                    kk6Var.r0(null);
                }
                kk6Var.M = Integer.valueOf(i);
                kk6Var.s0(kk6Var.w ? 1 : 0, true);
                kk6Var.c.F(kk6Var.w ? 1 : 0);
                return;
            case 8:
                t67 t67Var = (t67) this.b;
                y67 y67Var = (y67) this.c;
                y67 y67Var2 = (y67) this.d;
                z67 z67Var = t67Var.d0;
                c67 c67Var = z67Var.d;
                boolean z = c67Var.l;
                boolean z2 = !z;
                c67Var.l = z2;
                if (!z) {
                    if (!c67Var.k) {
                        c67Var.k = true;
                        z67Var.y = true;
                    }
                } else {
                    if (z67Var.y) {
                        c67Var.k = false;
                    }
                    z67Var.y = false;
                }
                y67Var.a(z2, true);
                y67Var2.a(c67Var.k, true);
                t67Var.i();
                t67Var.l(true);
                return;
            case 9:
                h87 h87Var = (h87) this.b;
                ij.Q((Context) this.c, h87Var.w1, new gn6(h87Var, (byte) 12), (kqb) this.d, 0).o1();
                return;
            case 10:
                nx0[] nx0VarArr = (nx0[]) this.b;
                gfc gfcVar = (gfc) this.c;
                String str = (String) this.d;
                nx0 nx0Var3 = nx0VarArr[0];
                if (nx0Var3 != null) {
                    nx0Var3.dismiss();
                    nx0VarArr[0] = null;
                    gfcVar.a(str);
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
                ndb ndbVar = (ndb) this.b;
                Context context3 = (Context) this.c;
                y88 y88Var = (y88) this.d;
                if (ndbVar.l1) {
                    bn2 bn2Var2 = new bn2(context3, ndbVar.q1);
                    ndbVar.D1 = bn2Var2;
                    bn2Var2.F0(ndbVar.k1.a, 2);
                    bn2Var2.r1 = new qx(ndbVar, y88Var, (byte) 7);
                    bn2Var2.q1 = new cc0(ndbVar, y88Var, (byte) 3);
                    bn2Var2.show();
                    return;
                }
                Runnable runnable3 = ndbVar.u1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                m88 m88Var = ((h88) this.b).x;
                m88Var.x0((mcb) this.c, (TL_stories.StoryItem) this.d);
                h88 h88Var = m88Var.d1;
                if (h88Var != null) {
                    h88Var.a();
                    return;
                }
                return;
            case 14:
                h88 h88Var2 = (h88) this.b;
                cfb cfbVar = (cfb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                e31 Y = e31.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, gl.O2(sc6.M0(2131745653, null), -1, 0, new b48(h88Var2, cfbVar, (byte) 5), null)).j();
                    return;
                }
                return;
            case 15:
                ((u88) this.b).F0((TLRPC.ChatFull) this.c, (pd5) this.d);
                return;
            case 16:
                lf8 lf8Var = (lf8) this.b;
                Context context4 = (Context) this.c;
                kqb kqbVar3 = (kqb) this.d;
                xu4 xu4Var = lf8Var.h;
                if (xu4Var == null) {
                    xu4 xu4Var2 = new xu4(context4, kqbVar3, sc6.M0(2131743254, null), lf8Var.f);
                    lf8Var.h = xu4Var2;
                    xu4Var2.n(new h58(lf8Var, (byte) 21));
                    xu4Var = lf8Var.h;
                    xu4Var.p1 = lf8Var.n;
                }
                xu4Var.show();
                return;
            case 17:
                gw8 gw8Var = (gw8) this.b;
                ((gv5) this.c).v();
                pia piaVar = gw8Var.a;
                zv8 zv8Var = new zv8(gw8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = kw8.V;
                piaVar.h(zv8Var, null);
                return;
            case 18:
                ((gr2) this.b).n();
                ((so9) this.c).C((uh9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((rv9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.c0();
                return;
            case 20:
                ((m5a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                w5a w5aVar = (w5a) this.b;
                qu0 qu0Var = new qu0(w5aVar, (byte) 11);
                k6a k6aVar = w5aVar.b;
                new uy3(qu0Var, k6aVar.getContext(), k6aVar.s, (ArrayList) this.c).show();
                ((gv5) this.d).v();
                return;
            case 22:
                final nx0 nx0Var4 = (nx0) this.c;
                final d51 d51Var = (d51) this.d;
                nx0Var4.c0 = false;
                d51Var.setLoading(true);
                ((jza) this.b).a(new gfc() {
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
                                    gl.e3(new Runnable() {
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
                                    gl.e3(new Runnable() {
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
                ((gza) this.b).a(new gfc() {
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
                                    gl.e3(new Runnable() {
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
                                    gl.e3(new Runnable() {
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
                f6c f6cVar = (f6c) this.b;
                qc6 qc6Var = (qc6) this.d;
                i6c i6cVar = f6cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = i6cVar.u1;
                h6c h6cVar = i6cVar.H1;
                if (!TextUtils.equals(str2, qc6Var.f)) {
                    View view3 = h6cVar.d;
                    if (view3 == i6cVar.y1 || view3 == i6cVar.s1) {
                        i6cVar.v1 = i6cVar.u1;
                    }
                    d6c d6cVar = f6cVar.e;
                    String str3 = qc6Var.f;
                    i6cVar.u1 = str3;
                    d6cVar.setText(i6c.F0(i6c.K0(str3, null, null)));
                    if (i6cVar.q1 != null) {
                        view2 = i6cVar.r1;
                    } else {
                        view2 = i6cVar.x1;
                    }
                    h6cVar.D(view2);
                    i6c.P0(i6cVar.u1);
                    i6cVar.T0();
                    return;
                }
                return;
            case 25:
                cs1 cs1Var = (cs1) this.b;
                r7c r7cVar = (r7c) this.c;
                m8 m8Var = (m8) this.d;
                long j = cs1Var.b;
                r7cVar.J(j, true, false);
                TLRPC.Chat M02 = ce7.s1(cs1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (fd2.V(M02)) {
                        M0 = sc6.M0(2131743597, null);
                    } else {
                        M0 = sc6.M0(2131743595, null);
                    }
                } else {
                    M0 = sc6.M0(2131743596, null);
                }
                e31.b0(cs1Var.c).K(2131624104, gl.T2(M0), sc6.M0(2131743532, null), new pbb(cs1Var, r7cVar, (byte) 28)).j();
                m8Var.d(true);
                return;
            case 26:
                ((otc) this.b).x0((Context) this.c, (doa) this.d, view);
                return;
            case 27:
                gv5 gv5Var = (gv5) this.d;
                b53 b53Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(b53Var.f, str4)) {
                    b53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", b53Var.g()).apply();
                    } catch (Exception e2) {
                        yc4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    b53Var.b.T();
                }
                gv5Var.v();
                return;
            default:
                ((hd[]) this.c)[0].dismiss();
                gl.g(((gwc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
