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
public final class rx4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rx4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        my0 my0Var;
        nm3 nm3Var;
        vy0 vy0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                qu6 qu6Var = (qu6) this.c;
                ux4 ux4Var = (ux4) this.d;
                yx4 yx4Var = ((sx4) this.b).c;
                ArrayList arrayList = yx4Var.k0;
                if (arrayList.contains(qu6Var)) {
                    arrayList.remove(qu6Var);
                } else if (arrayList.size() + 1 > yx4Var.S) {
                    int i = -yx4Var.O;
                    yx4Var.O = i;
                    bm.D3(i, ux4Var, null);
                    gy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList.add(qu6Var);
                }
                bm.Y3(yx4Var.d);
                yx4Var.k();
                return;
            case 1:
                Context context = (Context) this.c;
                rxb rxbVar = (rxb) this.d;
                if (((e25) this.b).w1.a == jk.a) {
                    new w8b(context, rxbVar).show();
                    return;
                }
                return;
            case 2:
                n35 n35Var = (n35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jl9 jl9Var = (jl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    q06 I = q06.I(frameLayout, n35Var.H0, jl9Var);
                    v25 v25Var = new v25(Q, (byte) 0);
                    long j = jl9Var.r + jl9Var.s;
                    f49 f49Var = new f49(v25Var, (byte) 17);
                    ak9 ak9Var = new ak9(jl9Var, v25Var, (byte) 9);
                    if (jl9Var.n > 0 && j > 0) {
                        String M02 = fi6.M0(2131750238, null);
                        String E = fi6.E(jl9Var.n, ' ');
                        int i2 = vxb.z8;
                        int i3 = vxb.y8;
                        I.a(2131232745, null, M02, E, i2, i3, f49Var);
                        I.a(2131231837, null, fi6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, ak9Var);
                        s45 s45Var = n35Var.A2;
                        if (s45Var == null) {
                            n35Var.N();
                            s45Var = new s45(n35Var.X0, g4e.l(n35Var.H0), n35Var.H0, bm.M(6.0f));
                            n35Var.A2 = s45Var;
                        }
                        if (!s45Var.d(jl9Var, jl9Var.getContent(), n35Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        ak9Var.run();
                        return;
                    } else {
                        f49Var.run();
                        return;
                    }
                }
                return;
            case 3:
                q35 q35Var = (q35) this.b;
                q35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = fi6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(fi6.M0(2131749300, null));
                alertDialog$Builder.j(fi6.M0(2131749301, null), new ex3(q35Var, (byte) 29));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 4:
                dr7 dr7Var = (dr7) this.c;
                rxb rxbVar2 = (rxb) this.d;
                if (bm.g(((JSONObject) this.b).optString("text"))) {
                    new m41(dr7Var.E, rxbVar2).i(fi6.M0(2131742542, null)).j();
                    return;
                }
                return;
            case 5:
                ((od8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((vy0) this.d).dismiss();
                return;
            case 6:
                vk8 vk8Var = (vk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (vk8Var.m1) {
                    fp2 fp2Var = new fp2(context2, vk8Var.r1);
                    fp2Var.z0(vk8Var.l1.a, 2);
                    fp2Var.n1 = new oy(vk8Var, bitmap, (byte) 6);
                    fp2Var.m1 = new k46(vk8Var, (byte) 1);
                    fp2Var.show();
                    return;
                }
                Runnable runnable = vk8Var.v1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                xb6 xb6Var = (xb6) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                e eVar = (e) this.d;
                try {
                    if (xb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xb6Var.b));
                        if (vy0Var2 != null && (my0Var = vy0Var2.c) != null) {
                            new m41(my0Var, null).k(false).j();
                        } else {
                            m41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                wp6 wp6Var = (wp6) this.b;
                wp6Var.getClass();
                ((q06) this.c).v();
                int i4 = ((ni7) this.d).a;
                if (wp6Var.c.getCurrentPosition() == wp6Var.w && (nm3Var = wp6Var.N) != null) {
                    nm3Var.R4(i4);
                    return;
                }
                if (wp6Var.N == null) {
                    wp6Var.u0(null);
                }
                wp6Var.M = Integer.valueOf(i4);
                wp6Var.v0(wp6Var.w ? 1 : 0, true);
                wp6Var.c.E(wp6Var.w ? 1 : 0);
                return;
            case 9:
                sb7 sb7Var = (sb7) this.b;
                xb7 xb7Var = (xb7) this.c;
                xb7 xb7Var2 = (xb7) this.d;
                yb7 yb7Var = sb7Var.d0;
                bb7 bb7Var = yb7Var.d;
                boolean z = bb7Var.l;
                boolean z2 = !z;
                bb7Var.l = z2;
                if (!z) {
                    if (!bb7Var.k) {
                        bb7Var.k = true;
                        yb7Var.y = true;
                    }
                } else {
                    if (yb7Var.y) {
                        bb7Var.k = false;
                    }
                    yb7Var.y = false;
                }
                xb7Var.a(z2, true);
                xb7Var2.a(bb7Var.k, true);
                sb7Var.i();
                sb7Var.l(true);
                return;
            case 10:
                ld7 ld7Var = (ld7) this.b;
                dk.Q((Context) this.c, ld7Var.s1, new rs6(ld7Var, (byte) 12), (rxb) this.d, 0).O2();
                return;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                qmc qmcVar = (qmc) this.c;
                String str = (String) this.d;
                vy0 vy0Var3 = vy0VarArr[0];
                if (vy0Var3 != null) {
                    vy0Var3.dismiss();
                    vy0VarArr[0] = null;
                    qmcVar.a(str);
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
                rkb rkbVar = (rkb) this.b;
                Context context3 = (Context) this.c;
                nf8 nf8Var = (nf8) this.d;
                if (rkbVar.c1) {
                    fp2 fp2Var2 = new fp2(context3, rkbVar.h1);
                    rkbVar.u1 = fp2Var2;
                    fp2Var2.z0(rkbVar.b1.a, 2);
                    fp2Var2.n1 = new oy(rkbVar, nf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(rkbVar, nf8Var, (byte) 3);
                    fp2Var2.show();
                    return;
                }
                Runnable runnable3 = rkbVar.l1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 14:
                bf8 bf8Var = ((we8) this.b).x;
                bf8Var.r0((pjb) this.c, (TL_stories.StoryItem) this.d);
                we8 we8Var = bf8Var.U0;
                if (we8Var != null) {
                    we8Var.a();
                    return;
                }
                return;
            case 15:
                we8 we8Var2 = (we8) this.b;
                gmb gmbVar = (gmb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(2131624057, 36, bm.Q2(fi6.M0(2131745573, null), -1, 0, new p48(we8Var2, gmbVar, (byte) 19), null)).j();
                    return;
                }
                return;
            case 16:
                ((jf8) this.b).z0((TLRPC.ChatFull) this.c, (zi5) this.d);
                return;
            case 17:
                bm8 bm8Var = (bm8) this.b;
                Context context4 = (Context) this.c;
                rxb rxbVar3 = (rxb) this.d;
                gy4 gy4Var = bm8Var.h;
                if (gy4Var == null) {
                    gy4 gy4Var2 = new gy4(context4, rxbVar3, fi6.M0(2131743165, null), bm8Var.f);
                    bm8Var.h = gy4Var2;
                    gy4Var2.n(new dl8(bm8Var, (byte) 4));
                    gy4Var = bm8Var.h;
                    gy4Var.l1 = bm8Var.n;
                }
                gy4Var.show();
                return;
            case 18:
                c39 c39Var = (c39) this.b;
                ((q06) this.c).v();
                ipa ipaVar = c39Var.a;
                x29 x29Var = new x29(c39Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = g39.a0;
                ipaVar.i(x29Var, null);
                return;
            case 19:
                ((q7c) this.b).a();
                ((cv9) this.c).C((co9) this.d);
                return;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((c2a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                return;
            case 21:
                ((wba) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 22:
                gca gcaVar = (gca) this.b;
                zv0 zv0Var = new zv0(gcaVar, (byte) 12);
                uca ucaVar = gcaVar.b;
                new j14(zv0Var, ucaVar.getContext(), ucaVar.s, (ArrayList) this.c).show();
                ((q06) this.d).v();
                return;
            case 23:
                final vy0 vy0Var4 = (vy0) this.c;
                final o61 o61Var = (o61) this.d;
                vy0Var4.b0 = false;
                o61Var.setLoading(true);
                ((n6b) this.b).a(new qmc() {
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
                ((l6b) this.b).a(new qmc() {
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
                ndc ndcVar = (ndc) this.b;
                ci6 ci6Var = (ci6) this.d;
                qdc qdcVar = ndcVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = qdcVar.q1;
                pdc pdcVar = qdcVar.D1;
                if (!TextUtils.equals(str2, ci6Var.f)) {
                    View view3 = pdcVar.d;
                    if (view3 == qdcVar.u1 || view3 == qdcVar.o1) {
                        qdcVar.r1 = qdcVar.q1;
                    }
                    ldc ldcVar = ndcVar.e;
                    String str3 = ci6Var.f;
                    qdcVar.q1 = str3;
                    ldcVar.setText(qdc.A0(qdc.F0(str3, null, null, false)));
                    if (qdcVar.m1 != null) {
                        view2 = qdcVar.n1;
                    } else {
                        view2 = qdcVar.t1;
                    }
                    pdcVar.D(view2);
                    qdc.K0(qdcVar.q1);
                    qdcVar.O0();
                    return;
                }
                return;
            case 26:
                it1 it1Var = (it1) this.b;
                afc afcVar = (afc) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = it1Var.b;
                afcVar.K(j2, true, false);
                TLRPC.Chat M03 = ij7.s1(it1Var.a).M0(Long.valueOf(-j2));
                if (M03 != null) {
                    if (bf2.V(M03)) {
                        M0 = fi6.M0(2131743508, null);
                    } else {
                        M0 = fi6.M0(2131743506, null);
                    }
                } else {
                    M0 = fi6.M0(2131743507, null);
                }
                m41.b0(it1Var.c).K(2131624105, bm.V2(M0), fi6.M0(2131743443, null), new zrb(it1Var, afcVar, (byte) 21)).j();
                o8Var.d(true);
                return;
            case 27:
                ((z0d) this.b).z0((Context) this.c, (fva) this.d, view);
                return;
            case 28:
                q06 q06Var = (q06) this.d;
                n73 n73Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        zf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                q06Var.v();
                return;
            default:
                ((de[]) this.c)[0].dismiss();
                bm.g(((r3d) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
