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
public final class r75 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        zz0 zz0Var;
        gq3 gq3Var;
        i01 i01Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                h8c h8cVar = (h8c) this.d;
                if (((u75) this.b).z1.a == kl.a) {
                    new tib(context, h8cVar).show();
                    return;
                }
                return;
            case 1:
                c95 c95Var = (c95) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                du9 du9Var = (du9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g76 I = g76.I(frameLayout, c95Var.K0, du9Var);
                    k85 k85Var = new k85(R, (byte) 0);
                    long j = du9Var.r + du9Var.s;
                    h99 h99Var = new h99(k85Var, (byte) 24);
                    bh9 bh9Var = new bh9(du9Var, k85Var, (byte) 27);
                    if (du9Var.n > 0 && j > 0) {
                        String M02 = xo6.M0(2131750168, null);
                        String E = xo6.E(du9Var.n, ' ');
                        int i = l8c.z8;
                        int i2 = l8c.y8;
                        I.a(2131232750, null, M02, E, i, i2, h99Var);
                        I.a(2131231842, null, xo6.M0(2131750169, null), jl.j(j, kl.b).o(2).d(), i, i2, bh9Var);
                        ta5 ta5Var = c95Var.D2;
                        if (ta5Var == null) {
                            c95Var.N();
                            ta5Var = new ta5(c95Var.a1, fie.m(c95Var.K0), c95Var.K0, cn.M(6.0f));
                            c95Var.D2 = ta5Var;
                        }
                        if (!ta5Var.e(du9Var, du9Var.getContent(), c95Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        bh9Var.run();
                        return;
                    } else {
                        h99Var.run();
                        return;
                    }
                }
                return;
            case 2:
                g95 g95Var = (g95) this.b;
                g95Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = xo6.M0(2131749217, null);
                alertDialog$Builder.a.X = cn.W2(xo6.M0(2131749218, null));
                alertDialog$Builder.j(xo6.M0(2131749219, null), new g75(g95Var, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                xy7 xy7Var = (xy7) this.c;
                h8c h8cVar2 = (h8c) this.d;
                if (cn.g(((JSONObject) this.b).optString("text"))) {
                    new d61(xy7Var.H, h8cVar2).i(xo6.M0(2131742428, null)).j();
                    return;
                }
                return;
            case 4:
                ((xl8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((i01) this.d).dismiss();
                return;
            case 5:
                ft8 ft8Var = (ft8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (ft8Var.q1) {
                    mr2 mr2Var = new mr2(context2, ft8Var.v1);
                    mr2Var.A0(ft8Var.p1.a, 2);
                    mr2Var.q1 = new tz(ft8Var, bitmap, (byte) 6);
                    mr2Var.p1 = new bb6(ft8Var, (byte) 1);
                    mr2Var.show();
                    return;
                }
                Runnable runnable = ft8Var.z1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                pi6 pi6Var = (pi6) this.b;
                i01 i01Var2 = (i01) this.c;
                e eVar = (e) this.d;
                try {
                    if (pi6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", pi6Var.b));
                        if (i01Var2 != null && (zz0Var = i01Var2.c) != null) {
                            new d61(zz0Var, null).k(false).j();
                        } else {
                            d61.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 7:
                sw6 sw6Var = (sw6) this.b;
                sw6Var.getClass();
                ((g76) this.c).v();
                int i3 = ((vp7) this.d).a;
                if (sw6Var.c.getCurrentPosition() == sw6Var.w && (gq3Var = sw6Var.Q) != null) {
                    gq3Var.Y4(i3);
                    return;
                }
                if (sw6Var.Q == null) {
                    sw6Var.B0(null);
                }
                sw6Var.P = Integer.valueOf(i3);
                sw6Var.C0(sw6Var.w ? 1 : 0, true);
                sw6Var.c.E(sw6Var.w ? 1 : 0);
                return;
            case 8:
                aj7 aj7Var = (aj7) this.b;
                fj7 fj7Var = (fj7) this.c;
                fj7 fj7Var2 = (fj7) this.d;
                gj7 gj7Var = aj7Var.g0;
                ji7 ji7Var = gj7Var.d;
                boolean z = ji7Var.l;
                boolean z2 = !z;
                ji7Var.l = z2;
                if (!z) {
                    if (!ji7Var.k) {
                        ji7Var.k = true;
                        gj7Var.y = true;
                    }
                } else {
                    if (gj7Var.y) {
                        ji7Var.k = false;
                    }
                    gj7Var.y = false;
                }
                fj7Var.a(z2, true);
                fj7Var2.a(ji7Var.k, true);
                aj7Var.i();
                aj7Var.l(true);
                return;
            case 9:
                tk7 tk7Var = (tk7) this.b;
                el.Q((Context) this.c, tk7Var.v1, new xs6(tk7Var, (byte) 16), (h8c) this.d, 0).w1();
                return;
            case 10:
                i01[] i01VarArr = (i01[]) this.b;
                kyc kycVar = (kyc) this.c;
                String str = (String) this.d;
                i01 i01Var3 = i01VarArr[0];
                if (i01Var3 != null) {
                    i01Var3.dismiss();
                    i01VarArr[0] = null;
                    kycVar.a(str);
                    return;
                }
                return;
            case 11:
                i01[] i01VarArr2 = (i01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((f81) this.b).U && (i01Var = i01VarArr2[0]) != null) {
                    i01Var.dismiss();
                    i01VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                xub xubVar = (xub) this.b;
                Context context3 = (Context) this.c;
                vn8 vn8Var = (vn8) this.d;
                if (xubVar.h1) {
                    mr2 mr2Var2 = new mr2(context3, xubVar.m1);
                    xubVar.z1 = mr2Var2;
                    mr2Var2.A0(xubVar.g1.a, 2);
                    mr2Var2.q1 = new tz(xubVar, vn8Var, (byte) 7);
                    mr2Var2.p1 = new we0(xubVar, vn8Var, (byte) 3);
                    mr2Var2.show();
                    return;
                }
                Runnable runnable3 = xubVar.q1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                jn8 jn8Var = ((en8) this.b).x;
                jn8Var.r0((utb) this.c, (TL_stories.StoryItem) this.d);
                en8 en8Var = jn8Var.X0;
                if (en8Var != null) {
                    en8Var.a();
                    return;
                }
                return;
            case 14:
                en8 en8Var2 = (en8) this.b;
                lwb lwbVar = (lwb) this.d;
                ((c8) this.c).performHapticFeedback(3);
                d61 Y = d61.Y();
                if (Y != null) {
                    Y.Q(2131624072, 36, cn.R2(xo6.M0(2131745492, null), -1, 0, new bj8(en8Var2, lwbVar, (byte) 5), null)).j();
                    return;
                }
                return;
            case 15:
                ((rn8) this.b).A0((TLRPC.ChatFull) this.c, (ep5) this.d);
                return;
            case 16:
                ju8 ju8Var = (ju8) this.b;
                Context context4 = (Context) this.c;
                h8c h8cVar3 = (h8c) this.d;
                q35 q35Var = ju8Var.h;
                if (q35Var == null) {
                    q35 q35Var2 = new q35(context4, h8cVar3, xo6.M0(2131743053, null), ju8Var.f);
                    ju8Var.h = q35Var2;
                    q35Var2.m(new aq8(ju8Var, (byte) 12));
                    q35Var = ju8Var.h;
                    q35Var.o1 = ju8Var.n;
                }
                q35Var.show();
                return;
            case 17:
                ob9 ob9Var = (ob9) this.b;
                ((g76) this.c).v();
                dza dzaVar = ob9Var.a;
                jb9 jb9Var = new jb9(ob9Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = sb9.d0;
                dzaVar.i(jb9Var, null);
                return;
            case 18:
                ((oic) this.b).b();
                ((w3a) this.c).C((xw9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((o8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((kba) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                return;
            case 20:
                ((ola) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                yla ylaVar = (yla) this.b;
                mx0 mx0Var = new mx0(ylaVar, (byte) 12);
                mma mmaVar = ylaVar.b;
                new o54(mx0Var, mmaVar.getContext(), mmaVar.s, (ArrayList) this.c).show();
                ((g76) this.d).v();
                return;
            case 22:
                final i01 i01Var4 = (i01) this.c;
                final f81 f81Var = (f81) this.d;
                i01Var4.e0 = false;
                f81Var.setLoading(true);
                ((lgb) this.b).a(new kyc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final f81 f81Var2 = f81Var;
                        final i01 i01Var5 = i01Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    i01Var5.dismiss();
                                    return;
                                } else {
                                    cn.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            f81 f81Var3 = f81Var2;
                                            i01 i01Var6 = i01Var5;
                                            switch (b2) {
                                                case 0:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                                default:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    i01Var5.dismiss();
                                    return;
                                } else {
                                    cn.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            f81 f81Var3 = f81Var2;
                                            i01 i01Var6 = i01Var5;
                                            switch (b2) {
                                                case 0:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                                default:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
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
                final i01 i01Var5 = (i01) this.c;
                final f81 f81Var2 = (f81) this.d;
                i01Var5.e0 = false;
                f81Var2.setLoading(true);
                ((jgb) this.b).a(new kyc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final f81 f81Var22 = f81Var2;
                        final i01 i01Var52 = i01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    i01Var52.dismiss();
                                    return;
                                } else {
                                    cn.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            f81 f81Var3 = f81Var22;
                                            i01 i01Var6 = i01Var52;
                                            switch (b2) {
                                                case 0:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                                default:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    i01Var52.dismiss();
                                    return;
                                } else {
                                    cn.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            f81 f81Var3 = f81Var22;
                                            i01 i01Var6 = i01Var52;
                                            switch (b2) {
                                                case 0:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
                                                    return;
                                                default:
                                                    i01Var6.e0 = false;
                                                    f81Var3.setLoading(false);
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
                soc socVar = (soc) this.b;
                uo6 uo6Var = (uo6) this.d;
                voc vocVar = socVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = vocVar.t1;
                uoc uocVar = vocVar.G1;
                if (!TextUtils.equals(str2, uo6Var.f)) {
                    View view3 = uocVar.d;
                    if (view3 == vocVar.x1 || view3 == vocVar.r1) {
                        vocVar.u1 = vocVar.t1;
                    }
                    qoc qocVar = socVar.e;
                    String str3 = uo6Var.f;
                    vocVar.t1 = str3;
                    qocVar.setText(voc.B0(voc.G0(str3, null, null)));
                    if (vocVar.p1 != null) {
                        view2 = vocVar.q1;
                    } else {
                        view2 = vocVar.w1;
                    }
                    uocVar.D(view2);
                    voc.L0(vocVar.t1);
                    vocVar.P0();
                    return;
                }
                return;
            case 25:
                xu1 xu1Var = (xu1) this.b;
                hqc hqcVar = (hqc) this.c;
                o8 o8Var = (o8) this.d;
                long j2 = xu1Var.b;
                hqcVar.K(j2, true, false);
                TLRPC.Chat N0 = pq7.v1(xu1Var.a).N0(Long.valueOf(-j2));
                if (N0 != null) {
                    if (hh2.V(N0)) {
                        M0 = xo6.M0(2131743396, null);
                    } else {
                        M0 = xo6.M0(2131743394, null);
                    }
                } else {
                    M0 = xo6.M0(2131743395, null);
                }
                d61.b0(xu1Var.c).K(2131624122, cn.W2(M0), xo6.M0(2131743331, null), new y9c(xu1Var, hqcVar, (byte) 18)).j();
                o8Var.d(true);
                return;
            case 26:
                ((ied) this.b).G0((Context) this.c, (c5b) this.d, view);
                return;
            case 27:
                g76 g76Var = (g76) this.d;
                u93 u93Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(u93Var.f, str4)) {
                    u93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", u93Var.g()).apply();
                    } catch (Exception e2) {
                        tk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    u93Var.b.Z();
                }
                g76Var.v();
                return;
            default:
                ((ef[]) this.c)[0].dismiss();
                cn.g(((bhd) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
