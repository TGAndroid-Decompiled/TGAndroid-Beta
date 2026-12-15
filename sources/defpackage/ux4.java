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
public final class ux4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ux4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        my0 my0Var;
        om3 om3Var;
        vy0 vy0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                uu6 uu6Var = (uu6) this.c;
                xx4 xx4Var = (xx4) this.d;
                by4 by4Var = ((vx4) this.b).c;
                ArrayList arrayList = by4Var.k0;
                if (arrayList.contains(uu6Var)) {
                    arrayList.remove(uu6Var);
                } else if (arrayList.size() + 1 > by4Var.S) {
                    int i = -by4Var.O;
                    by4Var.O = i;
                    bm.D3(i, xx4Var, null);
                    gy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList.add(uu6Var);
                }
                bm.Y3(by4Var.d);
                by4Var.k();
                return;
            case 1:
                Context context = (Context) this.c;
                ayb aybVar = (ayb) this.d;
                if (((h25) this.b).w1.a == jk.a) {
                    new a9b(context, aybVar).show();
                    return;
                }
                return;
            case 2:
                q35 q35Var = (q35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                nl9 nl9Var = (nl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    t06 I = t06.I(frameLayout, q35Var.H0, nl9Var);
                    y25 y25Var = new y25(Q, (byte) 0);
                    long j = nl9Var.r + nl9Var.s;
                    j49 j49Var = new j49(y25Var, (byte) 17);
                    ek9 ek9Var = new ek9(nl9Var, y25Var, (byte) 10);
                    if (nl9Var.n > 0 && j > 0) {
                        String M02 = ii6.M0(2131750238, null);
                        String E = ii6.E(nl9Var.n, ' ');
                        int i2 = eyb.z8;
                        int i3 = eyb.y8;
                        I.a(2131232745, null, M02, E, i2, i3, j49Var);
                        I.a(2131231837, null, ii6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, ek9Var);
                        v45 v45Var = q35Var.A2;
                        if (v45Var == null) {
                            q35Var.N();
                            v45Var = new v45(q35Var.X0, s4e.l(q35Var.H0), q35Var.H0, bm.M(6.0f));
                            q35Var.A2 = v45Var;
                        }
                        if (!v45Var.d(nl9Var, nl9Var.getContent(), q35Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        ek9Var.run();
                        return;
                    } else {
                        j49Var.run();
                        return;
                    }
                }
                return;
            case 3:
                t35 t35Var = (t35) this.b;
                t35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ii6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(ii6.M0(2131749300, null));
                alertDialog$Builder.j(ii6.M0(2131749301, null), new hx3(t35Var, (byte) 29));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 4:
                hr7 hr7Var = (hr7) this.c;
                ayb aybVar2 = (ayb) this.d;
                if (bm.g(((JSONObject) this.b).optString("text"))) {
                    new m41(hr7Var.E, aybVar2).i(ii6.M0(2131742542, null)).j();
                    return;
                }
                return;
            case 5:
                ((sd8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((vy0) this.d).dismiss();
                return;
            case 6:
                zk8 zk8Var = (zk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (zk8Var.m1) {
                    fp2 fp2Var = new fp2(context2, zk8Var.r1);
                    fp2Var.z0(zk8Var.l1.a, 2);
                    fp2Var.n1 = new oy(zk8Var, bitmap, (byte) 6);
                    fp2Var.m1 = new n46(zk8Var, (byte) 1);
                    fp2Var.show();
                    return;
                }
                Runnable runnable = zk8Var.v1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                ac6 ac6Var = (ac6) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (ac6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ac6Var.b));
                        if (vy0Var2 != null && (my0Var = vy0Var2.c) != null) {
                            new m41(my0Var, null).k(false).j();
                        } else {
                            m41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 8:
                zp6 zp6Var = (zp6) this.b;
                zp6Var.getClass();
                ((t06) this.c).v();
                int i4 = ((ri7) this.d).a;
                if (zp6Var.c.getCurrentPosition() == zp6Var.w && (om3Var = zp6Var.N) != null) {
                    om3Var.R4(i4);
                    return;
                }
                if (zp6Var.N == null) {
                    zp6Var.u0(null);
                }
                zp6Var.M = Integer.valueOf(i4);
                zp6Var.v0(zp6Var.w ? 1 : 0, true);
                zp6Var.c.E(zp6Var.w ? 1 : 0);
                return;
            case 9:
                xb7 xb7Var = (xb7) this.b;
                cc7 cc7Var = (cc7) this.c;
                cc7 cc7Var2 = (cc7) this.d;
                dc7 dc7Var = xb7Var.d0;
                fb7 fb7Var = dc7Var.d;
                boolean z = fb7Var.l;
                boolean z2 = !z;
                fb7Var.l = z2;
                if (!z) {
                    if (!fb7Var.k) {
                        fb7Var.k = true;
                        dc7Var.y = true;
                    }
                } else {
                    if (dc7Var.y) {
                        fb7Var.k = false;
                    }
                    dc7Var.y = false;
                }
                cc7Var.a(z2, true);
                cc7Var2.a(fb7Var.k, true);
                xb7Var.i();
                xb7Var.l(true);
                return;
            case 10:
                pd7 pd7Var = (pd7) this.b;
                dk.Q((Context) this.c, pd7Var.s1, new us6(pd7Var, (byte) 12), (ayb) this.d, 0).O2();
                return;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                zmc zmcVar = (zmc) this.c;
                String str = (String) this.d;
                vy0 vy0Var3 = vy0VarArr[0];
                if (vy0Var3 != null) {
                    vy0Var3.dismiss();
                    vy0VarArr[0] = null;
                    zmcVar.a(str);
                    return;
                }
                return;
            case 12:
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((o61) this.b).R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                blb blbVar = (blb) this.b;
                Context context3 = (Context) this.c;
                rf8 rf8Var = (rf8) this.d;
                if (blbVar.c1) {
                    fp2 fp2Var2 = new fp2(context3, blbVar.h1);
                    blbVar.u1 = fp2Var2;
                    fp2Var2.z0(blbVar.b1.a, 2);
                    fp2Var2.n1 = new oy(blbVar, rf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(blbVar, rf8Var, (byte) 3);
                    fp2Var2.show();
                    return;
                }
                Runnable runnable3 = blbVar.l1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 14:
                ff8 ff8Var = ((af8) this.b).x;
                ff8Var.r0((zjb) this.c, (TL_stories.StoryItem) this.d);
                af8 af8Var = ff8Var.U0;
                if (af8Var != null) {
                    af8Var.a();
                    return;
                }
                return;
            case 15:
                af8 af8Var2 = (af8) this.b;
                qmb qmbVar = (qmb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(2131624057, 36, bm.Q2(ii6.M0(2131745573, null), -1, 0, new h28(af8Var2, qmbVar, (byte) 20), null)).j();
                    return;
                }
                return;
            case 16:
                ((nf8) this.b).z0((TLRPC.ChatFull) this.c, (cj5) this.d);
                return;
            case 17:
                fm8 fm8Var = (fm8) this.b;
                Context context4 = (Context) this.c;
                ayb aybVar3 = (ayb) this.d;
                jy4 jy4Var = fm8Var.h;
                if (jy4Var == null) {
                    jy4 jy4Var2 = new jy4(context4, aybVar3, ii6.M0(2131743165, null), fm8Var.f);
                    fm8Var.h = jy4Var2;
                    jy4Var2.n(new hl8(fm8Var, (byte) 4));
                    jy4Var = fm8Var.h;
                    jy4Var.l1 = fm8Var.n;
                }
                jy4Var.show();
                return;
            case 18:
                g39 g39Var = (g39) this.b;
                ((t06) this.c).v();
                mpa mpaVar = g39Var.a;
                b39 b39Var = new b39(g39Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = k39.a0;
                mpaVar.i(b39Var, null);
                return;
            case 19:
                ((z7c) this.b).a();
                ((gv9) this.c).C((go9) this.d);
                return;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((g2a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                return;
            case 21:
                ((aca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 22:
                kca kcaVar = (kca) this.b;
                zv0 zv0Var = new zv0(kcaVar, (byte) 12);
                yca ycaVar = kcaVar.b;
                new m14(zv0Var, ycaVar.getContext(), ycaVar.s, (ArrayList) this.c).show();
                ((t06) this.d).v();
                return;
            case 23:
                final vy0 vy0Var4 = (vy0) this.c;
                final o61 o61Var = (o61) this.d;
                vy0Var4.b0 = false;
                o61Var.setLoading(true);
                ((r6b) this.b).a(new zmc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o61 o61Var2 = o61Var;
                        final vy0 vy0Var5 = vy0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var5.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var2;
                                            vy0 vy0Var6 = vy0Var5;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                ((p6b) this.b).a(new zmc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o61 o61Var22 = o61Var2;
                        final vy0 vy0Var52 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    vy0Var52.dismiss();
                                    return;
                                } else {
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
                                    bm.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o61 o61Var3 = o61Var22;
                                            vy0 vy0Var6 = vy0Var52;
                                            switch (b2) {
                                                case 0:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    vy0Var6.b0 = false;
                                                    o61Var3.setLoading(false);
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
            case 25:
                wdc wdcVar = (wdc) this.b;
                fi6 fi6Var = (fi6) this.d;
                zdc zdcVar = wdcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = zdcVar.q1;
                ydc ydcVar = zdcVar.D1;
                if (!TextUtils.equals(str2, fi6Var.f)) {
                    View view3 = ydcVar.d;
                    if (view3 == zdcVar.u1 || view3 == zdcVar.o1) {
                        zdcVar.r1 = zdcVar.q1;
                    }
                    udc udcVar = wdcVar.e;
                    String str3 = fi6Var.f;
                    zdcVar.q1 = str3;
                    udcVar.setText(zdc.A0(zdc.F0(str3, null, null, false)));
                    if (zdcVar.m1 != null) {
                        view2 = zdcVar.n1;
                    } else {
                        view2 = zdcVar.t1;
                    }
                    ydcVar.D(view2);
                    zdc.K0(zdcVar.q1);
                    zdcVar.O0();
                    return;
                }
                return;
            case 26:
                it1 it1Var = (it1) this.b;
                jfc jfcVar = (jfc) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = it1Var.b;
                jfcVar.K(j2, true, false);
                TLRPC.Chat M03 = mj7.s1(it1Var.a).M0(Long.valueOf(-j2));
                if (M03 != null) {
                    if (bf2.V(M03)) {
                        M0 = ii6.M0(2131743508, null);
                    } else {
                        M0 = ii6.M0(2131743506, null);
                    }
                } else {
                    M0 = ii6.M0(2131743507, null);
                }
                m41.b0(it1Var.c).K(2131624105, bm.V2(M0), ii6.M0(2131743443, null), new apb(it1Var, jfcVar, (byte) 22)).j();
                o8Var.d(true);
                return;
            case 27:
                ((k1d) this.b).z0((Context) this.c, (jva) this.d, view);
                return;
            case 28:
                t06 t06Var = (t06) this.d;
                n73 n73Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        cg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                t06Var.v();
                return;
            default:
                ((de[]) this.c)[0].dismiss();
                bm.g(((d4d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
