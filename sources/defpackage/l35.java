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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class l35 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public l35(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        uy0 uy0Var;
        an3 an3Var;
        dz0 dz0Var;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                ule uleVar = (ule) this.d;
                if (((o35) this.b).z1.a == vk.a) {
                    new b9b(context, uleVar).show();
                    return;
                }
                return;
            case 1:
                x45 x45Var = (x45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jm9 jm9Var = (jm9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    h16 I = h16.I(frameLayout, x45Var.K0, jm9Var);
                    e45 e45Var = new e45(R, (byte) 0);
                    long j = jm9Var.r + jm9Var.s;
                    gz8 gz8Var = new gz8(e45Var, (byte) 29);
                    n99 n99Var = new n99(jm9Var, e45Var, (byte) 27);
                    if (jm9Var.n > 0 && j > 0) {
                        String M02 = fj6.M0(2131750167, null);
                        String E = fj6.E(jm9Var.n, ' ');
                        int i = yle.z8;
                        int i2 = yle.y8;
                        I.a(2131232750, null, M02, E, i, i2, gz8Var);
                        I.a(2131231842, null, fj6.M0(2131750168, null), uk.j(j, vk.b).o(2).d(), i, i2, n99Var);
                        m65 m65Var = x45Var.D2;
                        if (m65Var == null) {
                            x45Var.N();
                            m65Var = new m65(x45Var.a1, awg.m(x45Var.K0), x45Var.K0, nm.M(6.0f));
                            x45Var.D2 = m65Var;
                        }
                        if (!m65Var.e(jm9Var, jm9Var.getContent(), x45Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        n99Var.run();
                        return;
                    } else {
                        gz8Var.run();
                        return;
                    }
                }
                return;
            case 2:
                au1 au1Var = (au1) this.b;
                au1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = fj6.M0(2131749220, null);
                alertDialog$Builder.a.X = nm.X2(fj6.M0(2131749221, null));
                alertDialog$Builder.j(fj6.M0(2131749222, null), new t15(au1Var, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                ts7 ts7Var = (ts7) this.c;
                ule uleVar2 = (ule) this.d;
                if (nm.g(((JSONObject) this.b).optString("text"))) {
                    new v41(ts7Var.H, uleVar2).i(fj6.M0(2131742396, null)).j();
                    return;
                }
                return;
            case 4:
                ((hf8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((dz0) this.d).dismiss();
                return;
            case 5:
                jm8 jm8Var = (jm8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (jm8Var.q1) {
                    qo2 qo2Var = new qo2(context2, jm8Var.v1);
                    qo2Var.A0(jm8Var.p1.a, 2);
                    qo2Var.q1 = new cz(jm8Var, bitmap, (byte) 6);
                    qo2Var.p1 = new x46(jm8Var, (byte) 1);
                    qo2Var.show();
                    return;
                }
                Runnable runnable = jm8Var.z1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                jc6 jc6Var = (jc6) this.b;
                dz0 dz0Var2 = (dz0) this.c;
                e eVar = (e) this.d;
                try {
                    if (jc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jc6Var.b));
                        if (dz0Var2 != null && (uy0Var = dz0Var2.c) != null) {
                            new v41(uy0Var, null).k(false).j();
                        } else {
                            v41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 7:
                yq6 yq6Var = (yq6) this.b;
                yq6Var.getClass();
                ((h16) this.c).v();
                int i3 = ((sj7) this.d).a;
                if (yq6Var.c.getCurrentPosition() == yq6Var.w && (an3Var = yq6Var.Q) != null) {
                    an3Var.Y4(i3);
                    return;
                }
                if (yq6Var.Q == null) {
                    yq6Var.B0(null);
                }
                yq6Var.P = Integer.valueOf(i3);
                yq6Var.C0(yq6Var.w ? 1 : 0, true);
                yq6Var.c.E(yq6Var.w ? 1 : 0);
                return;
            case 8:
                wc7 wc7Var = (wc7) this.b;
                bd7 bd7Var = (bd7) this.c;
                bd7 bd7Var2 = (bd7) this.d;
                cd7 cd7Var = wc7Var.g0;
                hc7 hc7Var = cd7Var.d;
                boolean z = hc7Var.l;
                boolean z2 = !z;
                hc7Var.l = z2;
                if (!z) {
                    if (!hc7Var.k) {
                        hc7Var.k = true;
                        cd7Var.y = true;
                    }
                } else {
                    if (cd7Var.y) {
                        hc7Var.k = false;
                    }
                    cd7Var.y = false;
                }
                bd7Var.a(z2, true);
                bd7Var2.a(hc7Var.k, true);
                wc7Var.i();
                wc7Var.l(true);
                return;
            case 9:
                me7 me7Var = (me7) this.b;
                qk.Q((Context) this.c, me7Var.v1, new b96(me7Var, (byte) 19), (ule) this.d, 0).P();
                return;
            case 10:
                dz0[] dz0VarArr = (dz0[]) this.b;
                ubf ubfVar = (ubf) this.c;
                String str = (String) this.d;
                dz0 dz0Var3 = dz0VarArr[0];
                if (dz0Var3 != null) {
                    dz0Var3.dismiss();
                    dz0VarArr[0] = null;
                    ubfVar.a(str);
                    return;
                }
                return;
            case 11:
                dz0[] dz0VarArr2 = (dz0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((w61) this.b).U && (dz0Var = dz0VarArr2[0]) != null) {
                    dz0Var.dismiss();
                    dz0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                wkb wkbVar = (wkb) this.b;
                Context context3 = (Context) this.c;
                fh8 fh8Var = (fh8) this.d;
                if (wkbVar.h1) {
                    qo2 qo2Var2 = new qo2(context3, wkbVar.m1);
                    wkbVar.z1 = qo2Var2;
                    qo2Var2.A0(wkbVar.g1.a, 2);
                    qo2Var2.q1 = new cz(wkbVar, fh8Var, (byte) 7);
                    qo2Var2.p1 = new ce0(wkbVar, fh8Var, (byte) 3);
                    qo2Var2.show();
                    return;
                }
                Runnable runnable3 = wkbVar.q1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                tg8 tg8Var = ((og8) this.b).x;
                tg8Var.r0((vjb) this.c, (TL_stories.StoryItem) this.d);
                og8 og8Var = tg8Var.X0;
                if (og8Var != null) {
                    og8Var.a();
                    return;
                }
                return;
            case 14:
                og8 og8Var2 = (og8) this.b;
                lmb lmbVar = (lmb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                v41 Y = v41.Y();
                if (Y != null) {
                    Y.Q(2131624072, 36, nm.S2(fj6.M0(2131745462, null), -1, 0, new oc8(og8Var2, lmbVar, (byte) 7), null)).j();
                    return;
                }
                return;
            case 15:
                ((bh8) this.b).A0((dxb) this.c, (lj5) this.d);
                return;
            case 16:
                mn8 mn8Var = (mn8) this.b;
                Context context4 = (Context) this.c;
                ule uleVar3 = (ule) this.d;
                lz4 lz4Var = mn8Var.h;
                if (lz4Var == null) {
                    lz4 lz4Var2 = new lz4(context4, uleVar3, fj6.M0(2131743022, null), mn8Var.f);
                    mn8Var.h = lz4Var2;
                    lz4Var2.m(new zh8(mn8Var, (byte) 16));
                    lz4Var = mn8Var.h;
                    lz4Var.o1 = mn8Var.n;
                }
                lz4Var.show();
                return;
            case 17:
                i49 i49Var = (i49) this.b;
                ((h16) this.c).v();
                eqa eqaVar = i49Var.a;
                d49 d49Var = new d49(i49Var, (voc) this.d, (byte) 0);
                HashMap hashMap = l49.d0;
                eqaVar.i(d49Var, null);
                return;
            case 18:
                ((sve) this.b).b();
                ((bw9) this.c).C((ep9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((f3a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                return;
            case 20:
                ((yca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                ida idaVar = (ida) this.b;
                hw0 hw0Var = new hw0(idaVar, (byte) 12);
                wda wdaVar = idaVar.b;
                new f24(hw0Var, wdaVar.getContext(), wdaVar.s, (ArrayList) this.c).show();
                ((h16) this.d).v();
                return;
            case 22:
                final dz0 dz0Var4 = (dz0) this.c;
                final w61 w61Var = (w61) this.d;
                dz0Var4.e0 = false;
                w61Var.setLoading(true);
                ((t6b) this.b).a(new ubf() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final w61 w61Var2 = w61Var;
                        final dz0 dz0Var5 = dz0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    dz0Var5.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            w61 w61Var3 = w61Var2;
                                            dz0 dz0Var6 = dz0Var5;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    dz0Var5.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            w61 w61Var3 = w61Var2;
                                            dz0 dz0Var6 = dz0Var5;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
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
                final dz0 dz0Var5 = (dz0) this.c;
                final w61 w61Var2 = (w61) this.d;
                dz0Var5.e0 = false;
                w61Var2.setLoading(true);
                ((u6b) this.b).a(new ubf() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final w61 w61Var22 = w61Var2;
                        final dz0 dz0Var52 = dz0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    dz0Var52.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            w61 w61Var3 = w61Var22;
                                            dz0 dz0Var6 = dz0Var52;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    dz0Var52.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            w61 w61Var3 = w61Var22;
                                            dz0 dz0Var6 = dz0Var52;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    w61Var3.setLoading(false);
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
                et1 et1Var = (et1) this.b;
                x3f x3fVar = (x3f) this.c;
                m8 m8Var = (m8) this.d;
                long j2 = et1Var.b;
                x3fVar.T(j2, true, false);
                bxb O0 = mk7.w1(et1Var.a).O0(Long.valueOf(-j2));
                if (O0 != null) {
                    if (qe2.V(O0)) {
                        M0 = fj6.M0(2131743365, null);
                    } else {
                        M0 = fj6.M0(2131743363, null);
                    }
                } else {
                    M0 = fj6.M0(2131743364, null);
                }
                v41.b0(et1Var.c).K(2131624122, nm.X2(M0), fj6.M0(2131743300, null), new lne(et1Var, x3fVar, (byte) 17)).j();
                m8Var.d(true);
                return;
            case 25:
                h16 h16Var = (h16) this.d;
                q63 q63Var = ((c) this.b).h;
                String str2 = ((c0c) this.c).currency;
                if (!TextUtils.equals(q63Var.f, str2)) {
                    q63Var.f = str2;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", q63Var.g()).apply();
                    } catch (Exception e2) {
                        ug4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    q63Var.b.Z();
                }
                h16Var.v();
                return;
            case 26:
                ((wrf) this.b).G0((Context) this.c, (nva) this.d, view);
                return;
            default:
                ((ze[]) this.c)[0].dismiss();
                nm.g(((puf) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
