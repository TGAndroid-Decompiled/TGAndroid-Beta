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
public final class l75 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public l75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        uz0 uz0Var;
        zp3 zp3Var;
        d01 d01Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                krd krdVar = (krd) this.d;
                if (((o75) this.b).z1.a == il.a) {
                    new mib(context, krdVar).show();
                    return;
                }
                return;
            case 1:
                x85 x85Var = (x85) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                wt9 wt9Var = (wt9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    y66 I = y66.I(frameLayout, x85Var.K0, wt9Var);
                    f85 f85Var = new f85(R, (byte) 0);
                    long j = wt9Var.r + wt9Var.s;
                    d99 d99Var = new d99(f85Var, (byte) 24);
                    wg9 wg9Var = new wg9(wt9Var, f85Var, (byte) 25);
                    if (wt9Var.n > 0 && j > 0) {
                        String M02 = qo6.M0(2131750167, null);
                        String E = qo6.E(wt9Var.n, ' ');
                        int i = ord.z8;
                        int i2 = ord.y8;
                        I.a(2131232750, null, M02, E, i, i2, d99Var);
                        I.a(2131231842, null, qo6.M0(2131750168, null), hl.j(j, il.b).o(2).d(), i, i2, wg9Var);
                        na5 na5Var = x85Var.D2;
                        if (na5Var == null) {
                            x85Var.M();
                            na5Var = new na5(x85Var.a1, r1g.m(x85Var.K0), x85Var.K0, an.M(6.0f));
                            x85Var.D2 = na5Var;
                        }
                        if (!na5Var.e(wt9Var, wt9Var.getContent(), x85Var.M(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        wg9Var.run();
                        return;
                    } else {
                        d99Var.run();
                        return;
                    }
                }
                return;
            case 2:
                a95 a95Var = (a95) this.b;
                a95Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = qo6.M0(2131749220, null);
                alertDialog$Builder.a.X = an.X2(qo6.M0(2131749221, null));
                alertDialog$Builder.j(qo6.M0(2131749222, null), new t55(a95Var, (byte) 3));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                uy7 uy7Var = (uy7) this.c;
                krd krdVar2 = (krd) this.d;
                if (an.g(((JSONObject) this.b).optString("text"))) {
                    new x51(uy7Var.H, krdVar2).i(qo6.M0(2131742431, null)).j();
                    return;
                }
                return;
            case 4:
                ((sl8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((d01) this.d).dismiss();
                return;
            case 5:
                bt8 bt8Var = (bt8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (bt8Var.q1) {
                    er2 er2Var = new er2(context2, bt8Var.v1);
                    er2Var.A0(bt8Var.p1.a, 2);
                    er2Var.q1 = new rz(bt8Var, bitmap, (byte) 6);
                    er2Var.p1 = new ta6(bt8Var, (byte) 1);
                    er2Var.show();
                    return;
                }
                Runnable runnable = bt8Var.z1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                ji6 ji6Var = (ji6) this.b;
                d01 d01Var2 = (d01) this.c;
                e eVar = (e) this.d;
                try {
                    if (ji6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ji6Var.b));
                        if (d01Var2 != null && (uz0Var = d01Var2.c) != null) {
                            new x51(uz0Var, null).k(false).j();
                        } else {
                            x51.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 7:
                lw6 lw6Var = (lw6) this.b;
                lw6Var.getClass();
                ((y66) this.c).v();
                int i3 = ((qp7) this.d).a;
                if (lw6Var.c.getCurrentPosition() == lw6Var.w && (zp3Var = lw6Var.Q) != null) {
                    zp3Var.Y4(i3);
                    return;
                }
                if (lw6Var.Q == null) {
                    lw6Var.B0(null);
                }
                lw6Var.P = Integer.valueOf(i3);
                lw6Var.C0(lw6Var.w ? 1 : 0, true);
                lw6Var.c.E(lw6Var.w ? 1 : 0);
                return;
            case 8:
                ri7 ri7Var = (ri7) this.b;
                wi7 wi7Var = (wi7) this.c;
                wi7 wi7Var2 = (wi7) this.d;
                xi7 xi7Var = ri7Var.g0;
                zh7 zh7Var = xi7Var.d;
                boolean z = zh7Var.l;
                boolean z2 = !z;
                zh7Var.l = z2;
                if (!z) {
                    if (!zh7Var.k) {
                        zh7Var.k = true;
                        xi7Var.y = true;
                    }
                } else {
                    if (xi7Var.y) {
                        zh7Var.k = false;
                    }
                    xi7Var.y = false;
                }
                wi7Var.a(z2, true);
                wi7Var2.a(zh7Var.k, true);
                ri7Var.i();
                ri7Var.l(true);
                return;
            case 9:
                jk7 jk7Var = (jk7) this.b;
                dl.Q((Context) this.c, jk7Var.v1, new cs6(jk7Var, (byte) 17), (krd) this.d, 0).c1();
                return;
            case 10:
                d01[] d01VarArr = (d01[]) this.b;
                qhe qheVar = (qhe) this.c;
                String str = (String) this.d;
                d01 d01Var3 = d01VarArr[0];
                if (d01Var3 != null) {
                    d01Var3.dismiss();
                    d01VarArr[0] = null;
                    qheVar.a(str);
                    return;
                }
                return;
            case 11:
                d01[] d01VarArr2 = (d01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((z71) this.b).U && (d01Var = d01VarArr2[0]) != null) {
                    d01Var.dismiss();
                    d01VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                qub qubVar = (qub) this.b;
                Context context3 = (Context) this.c;
                rn8 rn8Var = (rn8) this.d;
                if (qubVar.h1) {
                    er2 er2Var2 = new er2(context3, qubVar.m1);
                    qubVar.z1 = er2Var2;
                    er2Var2.A0(qubVar.g1.a, 2);
                    er2Var2.q1 = new rz(qubVar, rn8Var, (byte) 7);
                    er2Var2.p1 = new ue0(qubVar, rn8Var, (byte) 3);
                    er2Var2.show();
                    return;
                }
                Runnable runnable3 = qubVar.q1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                fn8 fn8Var = ((an8) this.b).x;
                fn8Var.r0((ntb) this.c, (TL_stories.StoryItem) this.d);
                an8 an8Var = fn8Var.X0;
                if (an8Var != null) {
                    an8Var.a();
                    return;
                }
                return;
            case 14:
                an8 an8Var2 = (an8) this.b;
                ewb ewbVar = (ewb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                x51 Y = x51.Y();
                if (Y != null) {
                    Y.Q(2131624072, 36, an.S2(qo6.M0(2131745495, null), -1, 0, new wi8(an8Var2, ewbVar, (byte) 5), null)).j();
                    return;
                }
                return;
            case 15:
                ((nn8) this.b).A0((TLRPC.ChatFull) this.c, (vo5) this.d);
                return;
            case 16:
                fu8 fu8Var = (fu8) this.b;
                Context context4 = (Context) this.c;
                krd krdVar3 = (krd) this.d;
                l35 l35Var = fu8Var.h;
                if (l35Var == null) {
                    l35 l35Var2 = new l35(context4, krdVar3, qo6.M0(2131743056, null), fu8Var.f);
                    fu8Var.h = l35Var2;
                    l35Var2.m(new vp8(fu8Var, (byte) 12));
                    l35Var = fu8Var.h;
                    l35Var.o1 = fu8Var.n;
                }
                l35Var.show();
                return;
            case 17:
                kb9 kb9Var = (kb9) this.b;
                ((y66) this.c).v();
                uya uyaVar = kb9Var.a;
                fb9 fb9Var = new fb9(kb9Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = ob9.d0;
                uyaVar.i(fb9Var, null);
                return;
            case 18:
                ((r1e) this.b).b();
                ((p3a) this.c).C((qw9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((cba) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                return;
            case 20:
                ((gla) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                qla qlaVar = (qla) this.b;
                hx0 hx0Var = new hx0(qlaVar, (byte) 12);
                ema emaVar = qlaVar.b;
                new i54(hx0Var, emaVar.getContext(), emaVar.s, (ArrayList) this.c).show();
                ((y66) this.d).v();
                return;
            case 22:
                final d01 d01Var4 = (d01) this.c;
                final z71 z71Var = (z71) this.d;
                d01Var4.e0 = false;
                z71Var.setLoading(true);
                ((fgb) this.b).a(new qhe() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final z71 z71Var2 = z71Var;
                        final d01 d01Var5 = d01Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    d01Var5.dismiss();
                                    return;
                                } else {
                                    an.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            z71 z71Var3 = z71Var2;
                                            d01 d01Var6 = d01Var5;
                                            switch (b2) {
                                                case 0:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                                default:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    d01Var5.dismiss();
                                    return;
                                } else {
                                    an.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            z71 z71Var3 = z71Var2;
                                            d01 d01Var6 = d01Var5;
                                            switch (b2) {
                                                case 0:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                                default:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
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
                final d01 d01Var5 = (d01) this.c;
                final z71 z71Var2 = (z71) this.d;
                d01Var5.e0 = false;
                z71Var2.setLoading(true);
                ((dgb) this.b).a(new qhe() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final z71 z71Var22 = z71Var2;
                        final d01 d01Var52 = d01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    d01Var52.dismiss();
                                    return;
                                } else {
                                    an.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            z71 z71Var3 = z71Var22;
                                            d01 d01Var6 = d01Var52;
                                            switch (b2) {
                                                case 0:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                                default:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    d01Var52.dismiss();
                                    return;
                                } else {
                                    an.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            z71 z71Var3 = z71Var22;
                                            d01 d01Var6 = d01Var52;
                                            switch (b2) {
                                                case 0:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
                                                    return;
                                                default:
                                                    d01Var6.e0 = false;
                                                    z71Var3.setLoading(false);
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
                x7e x7eVar = (x7e) this.b;
                no6 no6Var = (no6) this.d;
                a8e a8eVar = x7eVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = a8eVar.t1;
                z7e z7eVar = a8eVar.G1;
                if (!TextUtils.equals(str2, no6Var.f)) {
                    View view3 = z7eVar.d;
                    if (view3 == a8eVar.x1 || view3 == a8eVar.r1) {
                        a8eVar.u1 = a8eVar.t1;
                    }
                    v7e v7eVar = x7eVar.e;
                    String str3 = no6Var.f;
                    a8eVar.t1 = str3;
                    v7eVar.setText(a8e.B0(a8e.G0(str3, null, null)));
                    if (a8eVar.p1 != null) {
                        view2 = a8eVar.q1;
                    } else {
                        view2 = a8eVar.w1;
                    }
                    z7eVar.D(view2);
                    a8e.L0(a8eVar.t1);
                    a8eVar.P0();
                    return;
                }
                return;
            case 25:
                qu1 qu1Var = (qu1) this.b;
                l9e l9eVar = (l9e) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = qu1Var.b;
                l9eVar.L(j2, true, false);
                TLRPC.Chat O0 = kq7.w1(qu1Var.a).O0(Long.valueOf(-j2));
                if (O0 != null) {
                    if (yg2.V(O0)) {
                        M0 = qo6.M0(2131743399, null);
                    } else {
                        M0 = qo6.M0(2131743397, null);
                    }
                } else {
                    M0 = qo6.M0(2131743398, null);
                }
                x51.b0(qu1Var.c).K(2131624122, an.X2(M0), qo6.M0(2131743334, null), new rud(qu1Var, l9eVar, (byte) 16)).j();
                o8Var.d(true);
                return;
            case 26:
                ((pxe) this.b).G0((Context) this.c, (u4b) this.d, view);
                return;
            case 27:
                y66 y66Var = (y66) this.d;
                l93 l93Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(l93Var.f, str4)) {
                    l93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", l93Var.g()).apply();
                    } catch (Exception e2) {
                        mk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    l93Var.b.Z();
                }
                y66Var.v();
                return;
            default:
                ((df[]) this.c)[0].dismiss();
                an.g(((j0f) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
