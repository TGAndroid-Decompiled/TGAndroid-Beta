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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class v05 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public v05(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        jy0 jy0Var;
        jl3 jl3Var;
        sy0 sy0Var;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                wue wueVar = (wue) this.d;
                if (((x05) this.b).z1.a == xk.a) {
                    new d2b(context, wueVar).show();
                    return;
                }
                return;
            case 1:
                d25 d25Var = (d25) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                xg9 xg9Var = (xg9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    wx5 I = wx5.I(frameLayout, d25Var.K0, xg9Var);
                    m15 m15Var = new m15(R, (byte) 0);
                    long j = xg9Var.r + xg9Var.s;
                    nv8 nv8Var = new nv8(m15Var, (byte) 26);
                    e49 e49Var = new e49(xg9Var, m15Var, (byte) 27);
                    if (xg9Var.n > 0 && j > 0) {
                        String M02 = rf6.M0(2131750167, null);
                        String E = rf6.E(xg9Var.n, ' ');
                        int i = ave.z8;
                        int i2 = ave.y8;
                        I.a(2131232750, null, M02, E, i, i2, nv8Var);
                        I.a(2131231842, null, rf6.M0(2131750168, null), wk.j(j, xk.b).o(2).d(), i, i2, e49Var);
                        s35 s35Var = d25Var.D2;
                        if (s35Var == null) {
                            d25Var.M();
                            s35Var = new s35(d25Var.a1, u3h.m(d25Var.K0), d25Var.K0, pm.M(6.0f));
                            d25Var.D2 = s35Var;
                        }
                        if (!s35Var.e(xg9Var, xg9Var.getContent(), d25Var.M(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        e49Var.run();
                        return;
                    } else {
                        nv8Var.run();
                        return;
                    }
                }
                return;
            case 2:
                ct1 ct1Var = (ct1) this.b;
                ct1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = rf6.M0(2131749220, null);
                alertDialog$Builder.a.X = pm.X2(rf6.M0(2131749221, null));
                alertDialog$Builder.j(rf6.M0(2131749222, null), new dz4(ct1Var, (byte) 3));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                no7 no7Var = (no7) this.c;
                wue wueVar2 = (wue) this.d;
                if (pm.g(((JSONObject) this.b).optString("text"))) {
                    new j41(no7Var.H, wueVar2).i(rf6.M0(2131742394, null)).j();
                    return;
                }
                return;
            case 4:
                ((qa8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((sy0) this.d).dismiss();
                return;
            case 5:
                oh8 oh8Var = (oh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (oh8Var.q1) {
                    cn2 cn2Var = new cn2(context2, oh8Var.v1);
                    cn2Var.z0(oh8Var.p1.a, 2);
                    cn2Var.q1 = new yy(oh8Var, bitmap, (byte) 7);
                    cn2Var.p1 = new m16(oh8Var, (byte) 1);
                    cn2Var.show();
                    return;
                }
                Runnable runnable = oh8Var.z1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                w86 w86Var = (w86) this.b;
                sy0 sy0Var2 = (sy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (w86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", w86Var.b));
                        if (sy0Var2 != null && (jy0Var = sy0Var2.c) != null) {
                            new j41(jy0Var, null).k(false).j();
                        } else {
                            j41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 7:
                hn6 hn6Var = (hn6) this.b;
                hn6Var.getClass();
                ((wx5) this.c).v();
                int i3 = ((mf7) this.d).a;
                if (hn6Var.c.getCurrentPosition() == hn6Var.w && (jl3Var = hn6Var.Q) != null) {
                    jl3Var.Y4(i3);
                    return;
                }
                if (hn6Var.Q == null) {
                    hn6Var.A0(null);
                }
                hn6Var.P = Integer.valueOf(i3);
                hn6Var.B0(hn6Var.w ? 1 : 0, true);
                hn6Var.c.C(hn6Var.w ? 1 : 0);
                return;
            case 8:
                s87 s87Var = (s87) this.b;
                x87 x87Var = (x87) this.c;
                x87 x87Var2 = (x87) this.d;
                y87 y87Var = s87Var.g0;
                d87 d87Var = y87Var.d;
                boolean z = d87Var.l;
                boolean z2 = !z;
                d87Var.l = z2;
                if (!z) {
                    if (!d87Var.k) {
                        d87Var.k = true;
                        y87Var.y = true;
                    }
                } else {
                    if (y87Var.y) {
                        d87Var.k = false;
                    }
                    y87Var.y = false;
                }
                x87Var.a(z2, true);
                x87Var2.a(d87Var.k, true);
                s87Var.i();
                s87Var.l(true);
                return;
            case 9:
                ga7 ga7Var = (ga7) this.b;
                sk.Q((Context) this.c, ga7Var.v1, new q56(ga7Var, (byte) 20), (wue) this.d, 0).u();
                return;
            case 10:
                sy0[] sy0VarArr = (sy0[]) this.b;
                yjf yjfVar = (yjf) this.c;
                String str = (String) this.d;
                sy0 sy0Var3 = sy0VarArr[0];
                if (sy0Var3 != null) {
                    sy0Var3.dismiss();
                    sy0VarArr[0] = null;
                    yjfVar.a(str);
                    return;
                }
                return;
            case 11:
                sy0[] sy0VarArr2 = (sy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((k61) this.b).U && (sy0Var = sy0VarArr2[0]) != null) {
                    sy0Var.dismiss();
                    sy0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                sdb sdbVar = (sdb) this.b;
                Context context3 = (Context) this.c;
                jc8 jc8Var = (jc8) this.d;
                if (sdbVar.h1) {
                    cn2 cn2Var2 = new cn2(context3, sdbVar.m1);
                    sdbVar.z1 = cn2Var2;
                    cn2Var2.z0(sdbVar.g1.a, 2);
                    cn2Var2.q1 = new yy(sdbVar, jc8Var, (byte) 8);
                    cn2Var2.p1 = new xd0(sdbVar, jc8Var, (byte) 3);
                    cn2Var2.show();
                    return;
                }
                Runnable runnable3 = sdbVar.q1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                xb8 xb8Var = ((sb8) this.b).x;
                xb8Var.r0((rcb) this.c, (e0d) this.d);
                sb8 sb8Var = xb8Var.X0;
                if (sb8Var != null) {
                    sb8Var.a();
                    return;
                }
                return;
            case 14:
                sb8 sb8Var2 = (sb8) this.b;
                efb efbVar = (efb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                j41 Y = j41.Y();
                if (Y != null) {
                    Y.Q(2131624072, 36, pm.S2(rf6.M0(2131745462, null), -1, 0, new y78(sb8Var2, efbVar, (byte) 7), null)).j();
                    return;
                }
                return;
            case 15:
                ((fc8) this.b).z0((lqb) this.c, (mg5) this.d);
                return;
            case 16:
                ri8 ri8Var = (ri8) this.b;
                Context context4 = (Context) this.c;
                wue wueVar3 = (wue) this.d;
                vw4 vw4Var = ri8Var.h;
                if (vw4Var == null) {
                    vw4 vw4Var2 = new vw4(context4, wueVar3, rf6.M0(2131743020, null), ri8Var.f);
                    ri8Var.h = vw4Var2;
                    vw4Var2.n(new ke8(ri8Var, (byte) 13));
                    vw4Var = ri8Var.h;
                    vw4Var.o1 = ri8Var.n;
                }
                vw4Var.show();
                return;
            case 17:
                cz8 cz8Var = (cz8) this.b;
                ((wx5) this.c).v();
                sja sjaVar = cz8Var.a;
                xy8 xy8Var = new xy8(cz8Var, (etc) this.d, (byte) 0);
                HashMap hashMap = fz8.d0;
                sjaVar.i(xy8Var, null);
                return;
            case 18:
                ((o4f) this.b).b();
                ((cq9) this.c).C((rj9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((hx9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                return;
            case 20:
                ((y6a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                xc9 xc9Var = (xc9) this.b;
                wv0 wv0Var = new wv0(xc9Var, (byte) 12);
                u7a u7aVar = (u7a) xc9Var.c;
                new l04(wv0Var, u7aVar.getContext(), u7aVar.s, (ArrayList) this.c).show();
                ((wx5) this.d).v();
                return;
            case 22:
                final sy0 sy0Var4 = (sy0) this.c;
                final k61 k61Var = (k61) this.d;
                sy0Var4.e0 = false;
                k61Var.setLoading(true);
                ((wza) this.b).a(new yjf() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final k61 k61Var2 = k61Var;
                        final sy0 sy0Var5 = sy0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    sy0Var5.dismiss();
                                    return;
                                } else {
                                    pm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            k61 k61Var3 = k61Var2;
                                            sy0 sy0Var6 = sy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    sy0Var5.dismiss();
                                    return;
                                } else {
                                    pm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            k61 k61Var3 = k61Var2;
                                            sy0 sy0Var6 = sy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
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
                final sy0 sy0Var5 = (sy0) this.c;
                final k61 k61Var2 = (k61) this.d;
                sy0Var5.e0 = false;
                k61Var2.setLoading(true);
                ((xza) this.b).a(new yjf() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final k61 k61Var22 = k61Var2;
                        final sy0 sy0Var52 = sy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    sy0Var52.dismiss();
                                    return;
                                } else {
                                    pm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            k61 k61Var3 = k61Var22;
                                            sy0 sy0Var6 = sy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    sy0Var52.dismiss();
                                    return;
                                } else {
                                    pm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            k61 k61Var3 = k61Var22;
                                            sy0 sy0Var6 = sy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    sy0Var6.e0 = false;
                                                    k61Var3.setLoading(false);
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
                hs1 hs1Var = (hs1) this.b;
                ecf ecfVar = (ecf) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = hs1Var.b;
                ecfVar.T(j2, true, false);
                iqb O0 = gg7.w1(hs1Var.a).O0(Long.valueOf(-j2));
                if (O0 != null) {
                    if (gd2.V(O0)) {
                        M0 = rf6.M0(2131743363, null);
                    } else {
                        M0 = rf6.M0(2131743361, null);
                    }
                } else {
                    M0 = rf6.M0(2131743362, null);
                }
                j41.b0(hs1Var.c).K(2131624122, pm.X2(M0), rf6.M0(2131743298, null), new mwe(hs1Var, ecfVar, (byte) 17)).j();
                o8Var.d(true);
                return;
            case 25:
                wx5 wx5Var = (wx5) this.d;
                b53 b53Var = ((c) this.b).h;
                String str2 = ((mub) this.c).currency;
                if (!TextUtils.equals(b53Var.f, str2)) {
                    b53Var.f = str2;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", b53Var.g()).apply();
                    } catch (Exception e2) {
                        qe4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    b53Var.b.Z();
                }
                wx5Var.v();
                return;
            case 26:
                ((wzf) this.b).F0((Context) this.c, (woa) this.d, view);
                return;
            default:
                ((bf[]) this.c)[0].dismiss();
                pm.g(((n2g) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
